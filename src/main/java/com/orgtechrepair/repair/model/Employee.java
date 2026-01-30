package com.orgtechrepair.repair.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "employee")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String patronymic;

    private LocalDate birthDate;

    private String passportSeries;
    private String passportNumber;
    private String issuedBy;
    private LocalDate issueDate;

    @ManyToOne
    @JoinColumn(name = "position_id", nullable = false)
    private Position position;
}