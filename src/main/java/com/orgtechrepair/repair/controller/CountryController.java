package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.Country;
import com.orgtechrepair.repair.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequiredArgsConstructor
@RequestMapping("/countries")
public class CountryController {

    private final CountryService countryService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("title", "Страны");
        model.addAttribute("countries", countryService.findAll());
        model.addAttribute("content", "country/list :: content");
        return "layout";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("title", "Добавить страну");
        model.addAttribute("country", new Country());
        model.addAttribute("content", "country/form :: content");
        return "layout";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Country country) {
        countryService.save(country);
        return "redirect:/countries";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("title", "Редактировать страну");
        model.addAttribute("country", countryService.findById(id));
        model.addAttribute("content", "country/form :: content");
        return "layout";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        countryService.delete(id);
        return "redirect:/countries";
    }
}