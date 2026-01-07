package com.learn.ecotrack.dtos;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedBy;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.learn.ecotrack.entities.User;
import com.learn.ecotrack.entities.WorkShop;
import com.learn.ecotrack.enums.PaymentStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EnrollmentsDto {

	
	private User user;

	private WorkShop workShop;
	
	private LocalDateTime enrolledAt;
	
	private Double amount;
	private String razorpayOrderId;
	private String razorpayPaymentId;
	private PaymentStatus paymentStatus;
	


}
