package az.nexus.enrollmentservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "second_exam")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SecondExam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer result;
    private Boolean pass;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;
}