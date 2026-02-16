package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.RepairDocument;
import com.orgtechrepair.repair.service.EmployeeService;
import com.orgtechrepair.repair.service.OfficeEquipmentService;
import com.orgtechrepair.repair.service.RepairDocumentService;
import com.orgtechrepair.repair.service.RepairTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/documents")
public class RepairDocumentController {

    private final EmployeeService employeeService;
    private final RepairDocumentService documentService;
    private final OfficeEquipmentService equipmentService;
    private final RepairTypeService repairTypeService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("documents", documentService.findAll());
        return "document/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("document", new RepairDocument());
        model.addAttribute("equipmentList", equipmentService.findAll());
        model.addAttribute("repairTypes", repairTypeService.findAll());
        model.addAttribute("employees", employeeService.findAll());
        return "document/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute RepairDocument document) {
        documentService.save(document);
        return "redirect:/documents";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("document", documentService.findById(id));
        model.addAttribute("equipmentList", equipmentService.findAll());
        model.addAttribute("repairTypes", repairTypeService.findAll());
        model.addAttribute("employees", employeeService.findAll());
        return "document/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        documentService.delete(id);
        return "redirect:/documents";
    }
}