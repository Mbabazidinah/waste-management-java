package com.wastemanagement.controller;

import com.wastemanagement.model.WasteCollection;
import com.wastemanagement.repository.WasteCollectionRepository;
import com.wastemanagement.repository.WasteBinRepository;
import com.wastemanagement.repository.TruckRouteRepository;
import com.wastemanagement.repository.RecyclingCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/collections")
public class WasteCollectionController {

    @Autowired
    private WasteCollectionRepository repository;

    @Autowired
    private WasteBinRepository binRepository;

    @Autowired
    private TruckRouteRepository truckRouteRepository;

    @Autowired
    private RecyclingCenterRepository centerRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("collections", repository.findAll());
        return "crud/collection_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new WasteCollection());
        model.addAttribute("bins", binRepository.findAll());
        model.addAttribute("truckRoutes", truckRouteRepository.findAll());
        model.addAttribute("centers", centerRepository.findAll());
        model.addAttribute("title", "Record New Collection");
        return "crud/wastecollection_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute WasteCollection entity) {
        repository.save(entity);
        return "redirect:/collections";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new WasteCollection()));
        model.addAttribute("bins", binRepository.findAll());
        model.addAttribute("truckRoutes", truckRouteRepository.findAll());
        model.addAttribute("centers", centerRepository.findAll());
        model.addAttribute("title", "Edit Collection");
        return "crud/wastecollection_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute WasteCollection entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/collections";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new WasteCollection()));
        model.addAttribute("type", "Waste Collection");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/collections";
    }
}
