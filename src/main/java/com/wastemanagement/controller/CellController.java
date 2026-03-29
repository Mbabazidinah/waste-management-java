package com.wastemanagement.controller;

import com.wastemanagement.model.Cell;
import com.wastemanagement.repository.CellRepository;
import com.wastemanagement.repository.SectorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cells")
public class CellController {

    @Autowired
    private CellRepository repository;
    
    @Autowired
    private SectorRepository sectorRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("cells", repository.findAll());
        return "crud/cell_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new Cell());
        model.addAttribute("sectors", sectorRepository.findAll());
        model.addAttribute("title", "Add Cell");
        return "crud/cell_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute Cell entity) {
        repository.save(entity);
        return "redirect:/cells";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new Cell()));
        model.addAttribute("sectors", sectorRepository.findAll());
        model.addAttribute("title", "Edit Cell");
        return "crud/cell_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute Cell entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/cells";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new Cell()));
        model.addAttribute("type", "Cell");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/cells";
    }
}
