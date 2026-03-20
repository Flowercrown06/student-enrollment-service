package az.nexus.enrollmentservice.controller;

import az.nexus.enrollmentservice.dto.request.ExamResultRequest;
import az.nexus.enrollmentservice.dto.request.LoginRequest;
import az.nexus.enrollmentservice.dto.request.RegisterRequest;
import az.nexus.enrollmentservice.dto.response.ApiResponse;
import az.nexus.enrollmentservice.dto.response.LoginResponse;
import az.nexus.enrollmentservice.dto.response.StudentResponse;
import az.nexus.enrollmentservice.dto.response.StudentResultsResponse;
import az.nexus.enrollmentservice.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<StudentResponse>> register(@Valid @RequestBody RegisterRequest request) {
        StudentResponse data = studentService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<StudentResponse>builder()
                        .status("SUCCESS")
                        .message("Student registered successfully")
                        .data(data)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest request) {
        LoginResponse data = studentService.login(request);
        return ResponseEntity.ok(
                ApiResponse.<LoginResponse>builder()
                        .status("SUCCESS")
                        .message("Login successful")
                        .data(data)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @PostMapping("/{id}/first-exam")
    public ResponseEntity<ApiResponse<String>> addFirstExam(@PathVariable Long id, @RequestBody ExamResultRequest request) {
        String message = studentService.addFirstExamResult(id, request);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .status("SUCCESS")
                        .message(message)
                        .data(null)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @PostMapping("/secondExam/register")
    public ResponseEntity<ApiResponse<String>> registerForSecondExam(@RequestBody LoginRequest request) {
        String message = studentService.registerForSecondExam(request);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .status("SUCCESS")
                        .message(message)
                        .data(null)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @PostMapping("/{id}/second-exam")
    public ResponseEntity<ApiResponse<String>> addSecondExam(@PathVariable Long id, @Valid @RequestBody ExamResultRequest request) {
        String message = studentService.addSecondExamResult(id, request);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .status("SUCCESS")
                        .message(message)
                        .data(null)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping("/{id}/results")
    public ResponseEntity<ApiResponse<StudentResultsResponse>> getStudentResults(@PathVariable Long id) {
        StudentResultsResponse data = studentService.getStudentResults(id);
        return ResponseEntity.ok(
                ApiResponse.<StudentResultsResponse>builder()
                        .status("SUCCESS")
                        .message("Results fetched successfully")
                        .data(data)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

}