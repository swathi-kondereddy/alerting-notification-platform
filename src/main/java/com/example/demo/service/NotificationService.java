package com.example.demo.service;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Alert;
import com.example.demo.model.NotificationDelivery;
import com.example.demo.model.UserAlertPreference;
import com.example.demo.repository.AlertRepository;
import com.example.demo.repository.NotificationDeliveryRepository;
import com.example.demo.repository.UserAlertPreferenceRepository;
@Service
public class NotificationService {

	    @Autowired
	    private NotificationDeliveryRepository deliveryRepo;

	    @Autowired
	    private AlertRepository alertRepo;

	    @Autowired
	    private UserAlertPreferenceRepository userPrefRepo;

	    public void triggerAlerts() {
	        List<Alert> activeAlerts = alertRepo.findAll().stream()
	                .filter(Alert::isEnabled)
	                .toList();

	        for(Alert alert : activeAlerts){
	            List<UserAlertPreference> prefs = userPrefRepo.findAll();
	            for(UserAlertPreference pref : prefs){
	                if(pref.getSnoozed() && pref.getSnoozedUntil().isAfter(LocalDateTime.now())){
	                    continue; // skip snoozed
	                }

	                NotificationDelivery delivery = new NotificationDelivery();
	                delivery.setAlert(alert);
	                delivery.setUser(pref.getUser());
	                delivery.setDeliveredAt(LocalDateTime.now());
	                deliveryRepo.save(delivery);
	            }
	        }
	    }
	}
