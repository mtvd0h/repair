package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.SparePart;
import com.orgtechrepair.repair.service.SparePartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/spare-parts")
public class SparePartController {

    private final SparePartService sparePartService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("parts", sparePartService.findAll());
        return "spare_part/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("part", new SparePart());
        return "spare_part/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute SparePart part) {
        sparePartService.save(part);
        return "redirect:/spare-parts";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("part", sparePartService.findById(id));
        return "spare_part/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        sparePartService.delete(id);
        return "redirect:/spare-parts";
    }
}