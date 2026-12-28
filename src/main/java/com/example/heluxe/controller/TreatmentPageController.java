
package com.example.heluxe.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TreatmentPageController {

    @GetMapping("/behandlinger")
    public String showTreatments() {
        return "treatments";
    }
    @GetMapping("/behandlinger/{id}")
    public String showTreatmentDetails() {
        return "treatment-details";
    }
}

