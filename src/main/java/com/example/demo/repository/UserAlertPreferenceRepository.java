package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Alert;
import com.example.demo.model.User;
import com.example.demo.model.UserAlertPreference;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Repository
public interface UserAlertPreferenceRepository extends JpaRepository<UserAlertPreference, Long> {
    List<UserAlertPreference> findByUserIdAndSnoozedFalse(Long userId);
}