package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.SparePartPrice;
import com.orgtechrepair.repair.service.SparePartPriceService;
import com.orgtechrepair.repair.service.SparePartService;
import com.orgtechrepair.repair.service.UnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/prices")
public class SparePartPriceController {

    private final SparePartPriceService priceService;
    private final SparePartService sparePartService;
    private final UnitService unitService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("prices", priceService.findAll());
        return "price/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("price", new SparePartPrice());
        model.addAttribute("parts", sparePartService.findAll());
        model.addAttribute("units", unitService.findAll());
        return "price/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute SparePartPrice price) {
        priceService.save(price);
        return "redirect:/prices";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("price", priceService.findById(id));
        model.addAttribute("parts", sparePartService.findAll());
        model.addAttribute("units", unitService.findAll());
        return "price/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        priceService.delete(id);
        return "redirect:/prices";
    }
}