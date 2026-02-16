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
        model.addAttribute("countries", countryService.findAll());
        return "country/list"; // ← возвращаем конкретный шаблон
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("country", new Country());
        return "country/form"; // ← форма создания
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Country country) {
        countryService.save(country);
        return "redirect:/countries";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("country", countryService.findById(id));
        return "country/form"; // ← форма редактирования
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        countryService.delete(id);
        return "redirect:/countries";
    }
}