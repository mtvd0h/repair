package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.RepairDocument;

import java.time.LocalDate;
import java.util.List;

public interface ReportService {

    List<RepairDocument> getAllRepairs();

    List<RepairDocument> getRepairsByCountry(Long countryId);

    List<RepairDocument> getRepairsByModelAndReleaseDate(Long modelId, LocalDate start, LocalDate end);

    List<RepairDocument> getRepairsByEmployee(Long employeeId);
}