package com.wastemanagement.controller;

import com.wastemanagement.model.Household;
import com.wastemanagement.repository.HouseholdRepository;
import com.wastemanagement.repository.CellRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/households")
public class HouseholdController {

    @Autowired
    private HouseholdRepository repository;

    @Autowired
    private CellRepository cellRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("households", repository.findAll());
        return "crud/household_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new Household());
        model.addAttribute("cells", cellRepository.findAll());
        model.addAttribute("title", "Add Household");
        return "crud/household_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute Household entity) {
        repository.save(entity);
        return "redirect:/households";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new Household()));
        model.addAttribute("cells", cellRepository.findAll());
        model.addAttribute("title", "Edit Household");
        return "crud/household_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute Household entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/households";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new Household()));
        model.addAttribute("type", "Household");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/households";
    }
}
