package com.orgtechrepair.repair.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "spare_part")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SparePart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String shortName;
}