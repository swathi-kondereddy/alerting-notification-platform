package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Alert;
import com.example.demo.model.NotificationDelivery;
import com.example.demo.model.UserAlertPreference;
import com.example.demo.repository.UserAlertPreferenceRepository;
@Service
public class UserPreferenceService {
	 @Autowired
	    private UserAlertPreferenceRepository userPrefRepo;

	    public void snoozeAlert(Long alertId, Long userId) {
	        UserAlertPreference pref = userPrefRepo.findByUserIdAndSnoozedFalse(userId).stream()
	                .filter(p -> p.getAlert().getId().equals(alertId))
	                .findFirst()
	                .orElse(null);

	        if(pref != null){
	            pref.setSnoozed(true);
	            pref.setSnoozedUntil(LocalDateTime.now().plusDays(1));
	            userPrefRepo.save(pref);
	        }
	    }
}

