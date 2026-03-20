package az.nexus.enrollmentservice.service;

import az.nexus.enrollmentservice.dto.request.ExamResultRequest;
import az.nexus.enrollmentservice.dto.request.LoginRequest;
import az.nexus.enrollmentservice.dto.request.RegisterRequest;
import az.nexus.enrollmentservice.dto.response.LoginResponse;
import az.nexus.enrollmentservice.dto.response.StudentResponse;
import az.nexus.enrollmentservice.dto.response.StudentResultsResponse;


public interface StudentService {
    StudentResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    StudentResultsResponse getStudentResults(Long id);

    String addFirstExamResult(Long studentId, ExamResultRequest request);

    String registerForSecondExam(LoginRequest request);

    String addSecondExamResult(Long studentId, ExamResultRequest request);
}