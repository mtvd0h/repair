package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.RepairType;
import com.orgtechrepair.repair.service.RepairTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/repair-types")
public class RepairTypeController {

    private final RepairTypeService repairTypeService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("types", repairTypeService.findAll());
        return "repair_type/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("type", new RepairType());
        return "repair_type/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute RepairType type) {
        repairTypeService.save(type);
        return "redirect:/repair-types";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("type", repairTypeService.findById(id));
        return "repair_type/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repairTypeService.delete(id);
        return "redirect:/repair-types";
    }
}