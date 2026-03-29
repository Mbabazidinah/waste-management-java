package com.wastemanagement.controller;

import com.wastemanagement.model.WasteBin;
import com.wastemanagement.repository.WasteBinRepository;
import com.wastemanagement.repository.HouseholdRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bins")
public class WasteBinController {

    @Autowired
    private WasteBinRepository repository;

    @Autowired
    private HouseholdRepository householdRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("bins", repository.findAll());
        return "crud/wastebin_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new WasteBin());
        model.addAttribute("households", householdRepository.findAll());
        model.addAttribute("title", "Add Waste Bin");
        return "crud/wastebin_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute WasteBin entity) {
        repository.save(entity);
        return "redirect:/bins";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new WasteBin()));
        model.addAttribute("households", householdRepository.findAll());
        model.addAttribute("title", "Edit Waste Bin");
        return "crud/wastebin_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute WasteBin entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/bins";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new WasteBin()));
        model.addAttribute("type", "Waste Bin");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/bins";
    }
}
