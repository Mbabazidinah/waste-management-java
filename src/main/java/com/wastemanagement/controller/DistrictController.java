package com.wastemanagement.controller;

import com.wastemanagement.model.District;
import com.wastemanagement.repository.DistrictRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/districts")
public class DistrictController {

    @Autowired
    private DistrictRepository repository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("districts", repository.findAll());
        return "crud/district_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new District());
        model.addAttribute("title", "Add District");
        return "crud/district_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute District entity) {
        repository.save(entity);
        return "redirect:/districts";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new District()));
        model.addAttribute("title", "Edit District");
        return "crud/district_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute District entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/districts";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new District()));
        model.addAttribute("type", "District");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/districts";
    }
}
