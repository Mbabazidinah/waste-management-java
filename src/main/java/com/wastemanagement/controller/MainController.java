package com.wastemanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

@Controller
public class MainController {

    @GetMapping("/")
    public String landing() {
        return "landing";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam("username") String username, HttpSession session) {
        Map<String, String> user = new HashMap<>();
        user.put("username", username);
        session.setAttribute("user", user);
        session.setAttribute("role", "Admin");
        return "redirect:/dashboard/admin";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout=true";
    }

    private void injectDummyStats(Model model) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total_weight", 12500);
        stats.put("collections", 432);
        stats.put("trucks", 15);
        stats.put("households", 8940);
        stats.put("routes", 24);
        stats.put("truck_routes", 36);
        stats.put("collections_today", 45);
        stats.put("bins", 9100);
        stats.put("total_collected", 12500);
        stats.put("districts", 3);
        stats.put("centers", 5);
        model.addAttribute("stats", stats);
        model.addAttribute("recent_collections", new ArrayList<>());
        
        // Dummy JSON arrays for analyst charts to avoid JS crash
        model.addAttribute("waste_by_district", "[]");
        model.addAttribute("type_data", "[]");
        model.addAttribute("monthly_data", "[]");
        
        // Form dummies for officer.html
        model.addAttribute("collection_form", new HashMap<>());
        model.addAttribute("household_form", new HashMap<>());
    }

    @GetMapping("/dashboard/admin")
    public String adminDashboard(Model model) {
        injectDummyStats(model);
        return "dashboards/admin";
    }

    @GetMapping("/dashboard/manager")
    public String managerDashboard(Model model) {
        injectDummyStats(model);
        return "dashboards/manager";
    }

    @GetMapping("/dashboard/officer")
    public String officerDashboard(Model model) {
        injectDummyStats(model);
        return "dashboards/officer";
    }

    @GetMapping("/dashboard/analyst")
    public String analystDashboard(Model model) {
        injectDummyStats(model);
        return "dashboards/analyst";
    }
}
