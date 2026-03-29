package com.wastemanagement.controller;

import com.wastemanagement.model.RecyclingCenter;
import com.wastemanagement.repository.RecyclingCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/centers")
public class RecyclingCenterController {

    @Autowired
    private RecyclingCenterRepository repository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("centers", repository.findAll());
        return "crud/center_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new RecyclingCenter());
        model.addAttribute("title", "Add Recycling Center");
        return "crud/center_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute RecyclingCenter entity) {
        repository.save(entity);
        return "redirect:/centers";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new RecyclingCenter()));
        model.addAttribute("title", "Edit Recycling Center");
        return "crud/center_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute RecyclingCenter entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/centers";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new RecyclingCenter()));
        model.addAttribute("type", "Recycling Center");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/centers";
    }
}
