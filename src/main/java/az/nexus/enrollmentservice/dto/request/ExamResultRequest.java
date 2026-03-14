package az.nexus.enrollmentservice.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ExamResultRequest {

    @NotNull(message = "Score can not be missing")
    @Min(value = 0, message = "Exam score must be at least 0")
    @Max(value = 100, message = "Exam score can not exceed 100")
    private Integer result;
}