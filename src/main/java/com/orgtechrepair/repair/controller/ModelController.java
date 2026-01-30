package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.Model;
import com.orgtechrepair.repair.service.CountryService;
import com.orgtechrepair.repair.service.ModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/models")
public class ModelController {

    private final ModelService modelService;
    private final CountryService countryService;

    @GetMapping
    public String list(ModelMap model) {
        model.addAttribute("models", modelService.findAll());
        return "model/list";
    }

    @GetMapping("/create")
    public String createForm(ModelMap model) {
        model.addAttribute("modelObj", new Model());
        model.addAttribute("countries", countryService.findAll());
        return "model/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("modelObj") Model modelObj) {
        modelService.save(modelObj);
        return "redirect:/models";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, ModelMap model) {
        model.addAttribute("modelObj", modelService.findById(id));
        model.addAttribute("countries", countryService.findAll());
        return "model/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        modelService.delete(id);
        return "redirect:/models";
    }
}