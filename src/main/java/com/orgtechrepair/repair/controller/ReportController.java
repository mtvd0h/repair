package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;
    private final CountryService countryService;
    private final ModelService modelService;
    private final EmployeeService employeeService;

    // 1. Все ремонты
    @GetMapping("/all")
    public String allRepairs(Model model) {
        model.addAttribute("documents", reportService.getAllRepairs());
        return "reports/all_repairs";
    }

    // 2. Ремонт по стране
    @GetMapping("/country")
    public String countryForm(Model model) {
        model.addAttribute("countries", countryService.findAll());
        return "reports/by_country_form";
    }

    @PostMapping("/country")
    public String countryReport(@RequestParam Long countryId, Model model) {
        model.addAttribute("documents", reportService.getRepairsByCountry(countryId));
        return "reports/by_country";
    }

    // 3. Ремонт по модели и дате выпуска
    @GetMapping("/model")
    public String modelForm(Model model) {
        model.addAttribute("models", modelService.findAll());
        return "reports/by_model_form";
    }

    @PostMapping("/model")
    public String modelReport(
            @RequestParam Long modelId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate start,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end,
            Model model
    ) {
        model.addAttribute("documents",
                reportService.getRepairsByModelAndReleaseDate(modelId, start, end));
        return "reports/by_model";
    }

    // 4. Ремонт по сотруднику
    @GetMapping("/employee")
    public String employeeForm(Model model) {
        model.addAttribute("employees", employeeService.findAll());
        return "reports/by_employee_form";
    }

    @PostMapping("/employee")
    public String employeeReport(@RequestParam Long employeeId, Model model) {
        model.addAttribute("documents", reportService.getRepairsByEmployee(employeeId));
        return "reports/by_employee";
    }
}