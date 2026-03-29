package com.wastemanagement.controller;

import com.wastemanagement.model.CollectionTruck;
import com.wastemanagement.repository.CollectionTruckRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/trucks")
public class CollectionTruckController {

    @Autowired
    private CollectionTruckRepository repository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("trucks", repository.findAll());
        return "crud/truck_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new CollectionTruck());
        model.addAttribute("title", "Register Truck");
        return "crud/collectiontruck_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute CollectionTruck entity) {
        repository.save(entity);
        return "redirect:/trucks";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new CollectionTruck()));
        model.addAttribute("title", "Edit Truck");
        return "crud/collectiontruck_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute CollectionTruck entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/trucks";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new CollectionTruck()));
        model.addAttribute("type", "Truck");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/trucks";
    }
}
