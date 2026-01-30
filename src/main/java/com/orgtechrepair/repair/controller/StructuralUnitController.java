package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.StructuralUnit;
import com.orgtechrepair.repair.service.StructuralUnitService;
import com.orgtechrepair.repair.service.StructuralUnitTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/units")
public class StructuralUnitController {

    private final StructuralUnitService unitService;
    private final StructuralUnitTypeService typeService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("units", unitService.findAll());
        return "unit/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("unit", new StructuralUnit());
        model.addAttribute("types", typeService.findAll());
        return "unit/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute StructuralUnit unit) {
        unitService.save(unit);
        return "redirect:/units";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("unit", unitService.findById(id));
        model.addAttribute("types", typeService.findAll());
        return "unit/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        unitService.delete(id);
        return "redirect:/units";
    }
}