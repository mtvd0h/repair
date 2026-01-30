package com.orgtechrepair.repair.repository;

import com.orgtechrepair.repair.model.RepairDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface RepairDocumentRepository extends JpaRepository<RepairDocument, Long> {

    // 1. Все ремонты
    List<RepairDocument> findAllByOrderByIssueDateDesc();

    // 2. Ремонт по стране производителя
    List<RepairDocument> findByEquipment_Model_Country_Id(Long countryId);

    // 3. Ремонт по модели и дате выпуска в периоде
    List<RepairDocument> findByEquipment_Model_IdAndEquipment_ReleaseDateBetween(
            Long modelId,
            LocalDate start,
            LocalDate end
    );

    // 4. Ремонт, выполненный сотрудником
    List<RepairDocument> findByEmployee_Id(Long employeeId);
}