package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.Position;
import com.orgtechrepair.repair.service.PositionService;
import com.orgtechrepair.repair.service.StructuralUnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/positions")
public class PositionController {

    private final PositionService positionService;
    private final StructuralUnitService structuralUnitService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("positions", positionService.findAll());
        return "position/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("position", new Position());
        model.addAttribute("units", structuralUnitService.findAll());
        return "position/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Position position) {
        positionService.save(position);
        return "redirect:/positions";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("position", positionService.findById(id));
        model.addAttribute("units", structuralUnitService.findAll());
        return "position/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        positionService.delete(id);
        return "redirect:/positions";
    }
}