package com.orgtechrepair.repair.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "structural_unit")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StructuralUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String shortName;

    @ManyToOne
    @JoinColumn(name = "unit_type_id", nullable = false)
    private StructuralUnitType unitType;
}