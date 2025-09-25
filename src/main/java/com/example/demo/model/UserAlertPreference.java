package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "user_alert_preferences")
public class UserAlertPreference {
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private boolean snoozed;
	    private LocalDateTime snoozedUntil;

	    @ManyToOne
	    @JoinColumn(name = "user_id")
	    private User user;

	    @ManyToOne
	    @JoinColumn(name = "alert_id")
	    private Alert alert;

	    // Getters and Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public boolean getSnoozed() { return snoozed; }
	    public void setSnoozed(boolean snoozed) { this.snoozed = snoozed; }
	    public LocalDateTime getSnoozedUntil() { return snoozedUntil; }
	    public void setSnoozedUntil(LocalDateTime snoozedUntil) { this.snoozedUntil = snoozedUntil; }
	    public User getUser() { return user; }
	    public void setUser(User user) { this.user = user; }
	    public Alert getAlert() { return alert; }
	    public void setAlert(Alert alert) { this.alert = alert; }
	}
