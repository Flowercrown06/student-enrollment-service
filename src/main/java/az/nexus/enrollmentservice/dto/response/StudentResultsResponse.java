package az.nexus.enrollmentservice.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentResultsResponse {
    private String fullName;
    private Integer firstExamResult;
    private Integer secondExamResult;
    private boolean isPassed;
}