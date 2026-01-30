package com.orgtechrepair.repair.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "office_equipment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OfficeEquipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String shortName;

    @Column(nullable = false)
    private String inventoryNumber;

    private String factoryNumber;

    private LocalDate releaseDate;

    @ManyToOne
    @JoinColumn(name = "model_id", nullable = false)
    private Model model;
}