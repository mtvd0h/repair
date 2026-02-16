package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.OfficeEquipment;
import com.orgtechrepair.repair.service.ModelService;
import com.orgtechrepair.repair.service.OfficeEquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/equipment")
public class OfficeEquipmentController {

    private final OfficeEquipmentService equipmentService;
    private final ModelService modelService;

    @GetMapping
    public String list(Model model) {
        List<OfficeEquipment> list = equipmentService.findAll();
        System.out.println(">>> equipmentList from controller = " + list);
        model.addAttribute("equipmentList", list);
        return "equipment/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("equipment", new OfficeEquipment());
        model.addAttribute("models", modelService.findAll());
        return "equipment/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute OfficeEquipment equipment) {
        equipmentService.save(equipment);
        return "redirect:/equipment";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("equipment", equipmentService.findById(id));
        model.addAttribute("models", modelService.findAll());
        return "equipment/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        equipmentService.delete(id);
        return "redirect:/equipment";
    }
}