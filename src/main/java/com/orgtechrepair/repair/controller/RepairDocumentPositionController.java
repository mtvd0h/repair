package com.orgtechrepair.repair.controller;

import com.orgtechrepair.repair.model.RepairDocumentPosition;
import com.orgtechrepair.repair.service.RepairDocumentPositionService;
import com.orgtechrepair.repair.service.RepairDocumentService;
import com.orgtechrepair.repair.service.SparePartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/repair-documents/positions")
public class RepairDocumentPositionController {

    private final RepairDocumentPositionService positionService;
    private final RepairDocumentService documentService;
    private final SparePartService sparePartService;

    @GetMapping("/document/{documentId}")
    public String list(@PathVariable Long documentId, Model model) {

        model.addAttribute("document", documentService.findById(documentId));
        model.addAttribute("positions", positionService.findByDocumentId(documentId));

        return "document-positions/list";
    }

    @GetMapping("/create/{documentId}")
    public String createForm(@PathVariable Long documentId, Model model) {

        RepairDocumentPosition position = new RepairDocumentPosition();
        position.setDocument(documentService.findById(documentId));

        model.addAttribute("position", position);
        model.addAttribute("spareParts", sparePartService.findAll());

        return "document-positions/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute RepairDocumentPosition position) {

        Long documentId = position.getDocument().getId();
        positionService.save(position);

        return "redirect:/repair-documents/positions/document/" + documentId;
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {

        RepairDocumentPosition position = positionService.findById(id);

        model.addAttribute("position", position);
        model.addAttribute("spareParts", sparePartService.findAll());

        return "document-positions/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        Long documentId = positionService.findById(id).getDocument().getId();
        positionService.delete(id);

        return "redirect:/repair-documents/positions/document/" + documentId;
    }
}