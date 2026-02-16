package com.orgtechrepair.repair.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "office_equipment")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OfficeEquipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String shortName;

    private String inventoryNumber;

    private String factoryNumber;

    private LocalDate releaseDate;

    @ManyToOne
    @JoinColumn(name = "model_id")
    private Model model;
}