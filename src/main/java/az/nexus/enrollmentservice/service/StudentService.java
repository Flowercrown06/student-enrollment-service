package az.nexus.enrollmentservice.service;

import az.nexus.enrollmentservice.dto.request.ExamResultRequest;
import az.nexus.enrollmentservice.dto.request.LoginRequest;
import az.nexus.enrollmentservice.dto.request.StudentRequest;
import az.nexus.enrollmentservice.dto.response.LoginResponse;
import az.nexus.enrollmentservice.dto.response.StudentResponse;
import az.nexus.enrollmentservice.dto.response.StudentResultsResponse;
import org.springframework.http.ResponseEntity;

public interface StudentService {
    StudentResponse register(StudentRequest request);

    LoginResponse login(LoginRequest request);

    StudentResultsResponse getStudentResults(Long id);

    String addFirstExamResult(Long studentId, ExamResultRequest request);

    ResponseEntity<?> registerForSecondExam(LoginRequest request);

    String addSecondExamResult(Long studentId, ExamResultRequest request);
}