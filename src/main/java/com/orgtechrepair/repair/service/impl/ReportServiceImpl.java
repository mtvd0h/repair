package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.RepairDocument;
import com.orgtechrepair.repair.repository.RepairDocumentRepository;
import com.orgtechrepair.repair.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final RepairDocumentRepository repository;

    @Override
    public List<RepairDocument> getAllRepairs() {
        return repository.findAllByOrderByIssueDateDesc();
    }

    @Override
    public List<RepairDocument> getRepairsByCountry(Long countryId) {
        return repository.findByEquipment_Model_Country_Id(countryId);
    }

    @Override
    public List<RepairDocument> getRepairsByModelAndReleaseDate(Long modelId, LocalDate start, LocalDate end) {
        return repository.findByEquipment_Model_IdAndEquipment_ReleaseDateBetween(modelId, start, end);
    }

    @Override
    public List<RepairDocument> getRepairsByEmployee(Long employeeId) {
        return repository.findByEmployee_Id(employeeId);
    }
}