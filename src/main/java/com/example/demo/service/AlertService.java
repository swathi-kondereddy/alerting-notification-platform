package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Alert;
import com.example.demo.repository.AlertRepository;

@Service
public class AlertService {

    @Autowired
    private AlertRepository alertRepository;

    // ✅ CREATE
    public Alert createAlert(Alert alert) {
        return alertRepository.save(alert);
    }

    // ✅ READ ALL
    public List<Alert> listAlerts() {
        return alertRepository.findAll();
    }

    // ✅ READ ONE
    public Alert getAlertById(Long id) {
        return alertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found with id " + id));
    }

    // ✅ UPDATE
    public Alert updateAlert(Long id, Alert updatedAlert) {
        Alert existingAlert = alertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found with id " + id));

        existingAlert.setTitle(updatedAlert.getTitle());
        existingAlert.setMessage(updatedAlert.getMessage());
        existingAlert.setSeverity(updatedAlert.getSeverity());
        existingAlert.setEnabled(updatedAlert.isEnabled());
        existingAlert.setStartTime(updatedAlert.getStartTime());
        existingAlert.setExpiryTime(updatedAlert.getExpiryTime());
        existingAlert.setTargetUsers(updatedAlert.getTargetUsers());

        return alertRepository.save(existingAlert);
    }

    // ✅ DELETE
    public void deleteAlert(Long id) {
        if (!alertRepository.existsById(id)) {
            throw new RuntimeException("Alert not found with id " + id);
        }
        alertRepository.deleteById(id);
    }
}
