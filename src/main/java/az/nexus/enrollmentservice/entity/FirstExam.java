package az.nexus.enrollmentservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "first_exam")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FirstExam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer result;
    private Boolean pass;

    @Column(name = "second_exam_qr_url")
    private String secondExamQrUrl;

    @OneToOne
    @JoinColumn(name = "student_id", unique = true)
    private Student student;
}