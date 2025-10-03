package com.example.complaintapp.controller;

import com.example.complaintapp.model.Complaint;
import com.example.complaintapp.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ComplaintController {

    private final ComplaintService complaintService;

    @Autowired // This is the key part that shows Dependency Injection!
    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // Handles the request for the home page (the form)
    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "form";
    }

    // Handles the form submission
    @PostMapping("/submit")
    public String submitComplaint(@ModelAttribute Complaint complaint) {
        complaintService.addComplaint(complaint);
        return "redirect:/complaints"; // Redirect to the complaints list page
    }

    // Displays the list of all complaints
    @GetMapping("/complaints")
    public String showComplaints(Model model) {
        model.addAttribute("complaints", complaintService.getAllComplaints());
        return "complaints";
    }
}