package com.learn.ecotrack.services;

import com.learn.ecotrack.dtos.EnrollmentsDto;
import com.learn.ecotrack.entities.Enrollments;

public interface EnrollmentService {
	
  EnrollmentsDto enroll(String userId,int workshopId);

  void confirmPayment(String orderId, String paymentId);

}
