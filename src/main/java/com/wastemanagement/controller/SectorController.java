package com.wastemanagement.controller;

import com.wastemanagement.model.Sector;
import com.wastemanagement.repository.SectorRepository;
import com.wastemanagement.repository.DistrictRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sectors")
public class SectorController {

    @Autowired
    private SectorRepository repository;
    
    @Autowired
    private DistrictRepository districtRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("sectors", repository.findAll());
        return "crud/sector_list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("obj", new Sector());
        model.addAttribute("districts", districtRepository.findAll());
        model.addAttribute("title", "Add Sector");
        return "crud/sector_form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute Sector entity) {
        repository.save(entity);
        return "redirect:/sectors";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new Sector()));
        model.addAttribute("districts", districtRepository.findAll());
        model.addAttribute("title", "Edit Sector");
        return "crud/sector_form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute Sector entity) {
        entity.setId(id);
        repository.save(entity);
        return "redirect:/sectors";
    }

    @GetMapping("/{id}/delete")
    public String deleteForm(@PathVariable Long id, Model model) {
        model.addAttribute("obj", repository.findById(id).orElse(new Sector()));
        model.addAttribute("type", "Sector");
        return "crud/confirm_delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/sectors";
    }
}
