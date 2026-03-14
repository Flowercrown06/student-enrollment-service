package az.nexus.enrollmentservice.controller;

import az.nexus.enrollmentservice.dto.request.ExamResultRequest;
import az.nexus.enrollmentservice.dto.request.LoginRequest;
import az.nexus.enrollmentservice.dto.request.StudentRequest;
import az.nexus.enrollmentservice.dto.response.LoginResponse;
import az.nexus.enrollmentservice.dto.response.StudentResponse;
import az.nexus.enrollmentservice.dto.response.StudentResultsResponse;
import az.nexus.enrollmentservice.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse register(@Valid @RequestBody StudentRequest request) {
        return studentService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return studentService.login(request);
    }

    @PostMapping("/{id}/first-exam")
    public String addFirstExam(@PathVariable Long id, @RequestBody ExamResultRequest request) {
        return studentService.addFirstExamResult(id, request);
    }

    @PostMapping("/secondExam/register")
    public ResponseEntity<?> registerForSecondExam(@RequestBody LoginRequest request) {
        return studentService.registerForSecondExam(request);
    }

    @PostMapping("/{id}/second-exam")
    public String addSecondExam(@PathVariable Long id, @Valid @RequestBody ExamResultRequest request) {
        return studentService.addSecondExamResult(id, request);
    }

    @GetMapping("/{id}/results")
    public ResponseEntity<StudentResultsResponse> getStudentResults(@PathVariable Long id) {
        StudentResultsResponse response = studentService.getStudentResults(id);
        return ResponseEntity.ok(response);
    }
}