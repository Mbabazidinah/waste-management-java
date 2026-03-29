package com.wastemanagement.controller;

import com.wastemanagement.model.TruckRoute;
import com.wastemanagement.repository.TruckRouteRepository;
import com.wastemanagement.repository.CollectionTruckRepository;
import com.wastemanagement.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/truckroutes")
public class TruckRouteController {

    @Autowired
    private TruckRouteRepository repository;

    @Autowired
    private CollectionTruckRepository truckRepository;

    @Autowired
    private RouteRepository routeRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("truckroutes", repository.findAll());
        return "crud/truckroute_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new TruckRoute());
        model.addAttribute("trucks", truckRepository.findAll());
        model.addAttribute("routes", routeRepository.findAll());
        model.addAttribute("title", "Create Truck Route");
        return "crud/truckroute_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute TruckRoute entity) {
        repository.save(entity);
        return "redirect:/truckroutes";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new TruckRoute()));
        model.addAttribute("trucks", truckRepository.findAll());
        model.addAttribute("routes", routeRepository.findAll());
        model.addAttribute("title", "Edit Truck Route");
        return "crud/truckroute_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute TruckRoute entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/truckroutes";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new TruckRoute()));
        model.addAttribute("type", "Truck Route");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/truckroutes";
    }
}
