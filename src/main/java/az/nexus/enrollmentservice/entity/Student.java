package az.nexus.enrollmentservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String surname;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    private FirstExam firstExam;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    private SecondExam secondExam;
}