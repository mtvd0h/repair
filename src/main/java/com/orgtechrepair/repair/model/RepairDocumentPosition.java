package com.orgtechrepair.repair.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "repair_document_position")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RepairDocumentPosition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String positionCode;

    private String number;

    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "document_id", nullable = false)
    private RepairDocument document;

    @ManyToOne
    @JoinColumn(name = "spare_part_id", nullable = false)
    private SparePart sparePart;
}