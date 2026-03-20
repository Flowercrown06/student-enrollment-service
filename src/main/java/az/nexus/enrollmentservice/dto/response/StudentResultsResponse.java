package az.nexus.enrollmentservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResultsResponse {
    private String fullName;
    private Integer firstExamResult;
    private Integer secondExamResult;
    private boolean isPassed;
}