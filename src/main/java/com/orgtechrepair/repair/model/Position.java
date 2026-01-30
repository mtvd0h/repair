package com.orgtechrepair.repair.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "position")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "structural_unit_id", nullable = false)
    private StructuralUnit structuralUnit;
}