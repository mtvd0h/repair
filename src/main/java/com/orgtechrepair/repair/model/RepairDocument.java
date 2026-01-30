package com.orgtechrepair.repair.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "repair_document")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RepairDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;

    @Column(nullable = false)
    private String name;

    private String shortName;

    private LocalDate issueDate;

    @ManyToOne
    @JoinColumn(name = "equipment_id", nullable = false)
    private OfficeEquipment equipment;

    @ManyToOne
    @JoinColumn(name = "repair_type_id", nullable = false)
    private RepairType repairType;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
}