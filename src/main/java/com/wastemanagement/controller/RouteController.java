package com.wastemanagement.controller;

import com.wastemanagement.model.Route;
import com.wastemanagement.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/routes")
public class RouteController {

    @Autowired
    private RouteRepository repository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("routes", repository.findAll());
        return "crud/route_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new Route());
        model.addAttribute("title", "Create Route");
        return "crud/route_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute Route entity) {
        repository.save(entity);
        return "redirect:/routes";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new Route()));
        model.addAttribute("title", "Edit Route");
        return "crud/route_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute Route entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/routes";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new Route()));
        model.addAttribute("type", "Route");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/routes";
    }
}
