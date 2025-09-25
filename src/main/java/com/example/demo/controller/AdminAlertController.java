package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Alert;
import com.example.demo.service.AlertService;

@RestController
@RequestMapping("/admin/alerts")
public class AdminAlertController {

    @Autowired
    private AlertService alertService;

    // ✅ Health check
    @GetMapping("/ping")
    public String ping() {
        return "Admin Alerts API is working!";
    }

    // ✅ CREATE
    @PostMapping("/create")
    public Alert createAlert(@RequestBody Alert alert) {
        return alertService.createAlert(alert);
    }

    // ✅ READ ALL
    @GetMapping("/all")
    public List<Alert> getAllAlerts() {
        return alertService.listAlerts();
    }

    // ✅ READ ONE (by ID)
    @GetMapping("/{id}")
    public Alert getAlertById(@PathVariable Long id) {
        return alertService.getAlertById(id);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Alert updateAlert(@PathVariable Long id, @RequestBody Alert updatedAlert) {
        return alertService.updateAlert(id, updatedAlert);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAlert(@PathVariable Long id) {
        alertService.deleteAlert(id);
        return ResponseEntity.ok("Alert with ID " + id + " deleted successfully!");
    }

}
