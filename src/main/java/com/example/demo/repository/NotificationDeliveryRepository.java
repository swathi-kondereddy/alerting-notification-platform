package com.example.demo.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Alert;
import com.example.demo.model.NotificationDelivery;
import com.example.demo.model.User;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Repository
public interface NotificationDeliveryRepository extends JpaRepository<NotificationDelivery, Long> {}
