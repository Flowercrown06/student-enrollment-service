package az.nexus.enrollmentservice.service.impl;

import az.nexus.enrollmentservice.dto.request.ExamResultRequest;
import az.nexus.enrollmentservice.dto.request.LoginRequest;
import az.nexus.enrollmentservice.dto.request.StudentRequest;
import az.nexus.enrollmentservice.dto.response.LoginResponse;
import az.nexus.enrollmentservice.dto.response.StudentResponse;
import az.nexus.enrollmentservice.dto.response.StudentResultsResponse;
import az.nexus.enrollmentservice.entity.FirstExam;
import az.nexus.enrollmentservice.entity.SecondExam;
import az.nexus.enrollmentservice.entity.Student;
import az.nexus.enrollmentservice.exception.EmailAlreadyExistsException;
import az.nexus.enrollmentservice.exception.InvalidCredentialsException;
import az.nexus.enrollmentservice.exception.RegistrationException;
import az.nexus.enrollmentservice.exception.ResourceNotFoundException;
import az.nexus.enrollmentservice.mapper.StudentMapper;
import az.nexus.enrollmentservice.repository.StudentRepository;
import az.nexus.enrollmentservice.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final PasswordEncoder passwordEncoder;
    private final JavaMailSender mailSender;

    @Override
    @Transactional
    public StudentResponse register(StudentRequest request) {
        studentRepository.findByEmail(request.getEmail())
                .ifPresent(s -> {
                    throw new EmailAlreadyExistsException("This email is already registered: " + request.getEmail());
                });

        Student student = studentMapper.toEntity(request);
        student.setPassword(passwordEncoder.encode(request.getPassword()));

        return studentMapper.toResponse(studentRepository.save(student));
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Student student = studentRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found."));

        if (!passwordEncoder.matches(request.getPassword(), student.getPassword())) {
            throw new InvalidCredentialsException("Incorrect password.");
        }

        return LoginResponse.builder()
                .email(student.getEmail())
                .message("Logged in successfully.")
                .build();
    }

    @Override
    @Transactional
    public String addFirstExamResult(Long studentId, ExamResultRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException ("Student not found"));

         boolean isPassed;
        isPassed= request.getResult() >= 50;

        FirstExam exam = FirstExam.builder()
                .result(request.getResult())
                .pass(isPassed)
                .student(student)
                .build();

        student.setFirstExam(exam);
        studentRepository.save(student);

        return isPassed ? "The student has passed and is now eligible to register for the second exam." : "The student did not pass the exam.";
    }

    @Override
    @Transactional
    public ResponseEntity<?> registerForSecondExam(LoginRequest request) {
         Optional<Student> studentOpt = studentRepository.findByEmail(request.getEmail());
        if (studentOpt.isEmpty() || !passwordEncoder.matches(request.getPassword(), studentOpt.get().getPassword())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        Student student = studentOpt.get();

         if (student.getFirstExam() == null || !student.getFirstExam().getPass()) {
            return ResponseEntity.status(403).body("Exam not passed");
        }

         if (student.getFirstExam().getSecondExamQrUrl() != null) {
            return ResponseEntity.status(409).body("QR already exists");
        }

         String qrCodeUrl = "https://api.qrserver.com/v1/create-qr-code/?size=200x200&data=Student-" + student.getId();

         student.getFirstExam().setSecondExamQrUrl(qrCodeUrl);

         SecondExam secondExam = SecondExam.builder()
                .student(student)
                .result(0)
                .pass(false)
                .build();
        student.setSecondExam(secondExam);

        studentRepository.save(student);

         sendQrEmail(student.getEmail(), qrCodeUrl);

        return ResponseEntity.status(200).body("Registration successful. QR code sent to email.");
    }

    private void sendQrEmail(String toEmail, String qrUrl) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Registration for Second Exam");
        message.setText("Congratulations! You're all set for the second exam. Your entry QR code is right here: " + qrUrl);
        mailSender.send(message);
    }

    @Override
    @Transactional
    public String addSecondExamResult(Long studentId, ExamResultRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (student.getSecondExam() == null) {
            throw new RegistrationException("Student is not registered for the second exam yet");
        }

        boolean isPassed = request.getResult() >= 50;

        SecondExam secondExam = student.getSecondExam();
        secondExam.setResult(request.getResult());
        secondExam.setPass(isPassed);

        studentRepository.save(student);

        return isPassed ? "Second exam result recorded. Student passed!" : "Second exam result recorded. Student failed.";
    }

    @Override
    public StudentResultsResponse getStudentResults(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        return StudentResultsResponse.builder()
                .fullName(student.getName() + " " + student.getSurname())
                .firstExamResult(student.getFirstExam() != null ? student.getFirstExam().getResult() : 0)
                .secondExamResult(student.getSecondExam() != null ? student.getSecondExam().getResult() : 0)
                .isPassed(student.getSecondExam() != null && student.getSecondExam().getPass())
                .build();
    }
}