package com.learn.ecotrack.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.ecotrack.dtos.EnrollmentsDto;
import com.learn.ecotrack.services.EnrollmentService;
import com.learn.ecotrack.services.RazorpayService;
import com.razorpay.RazorpayException;

@RestController
@RequestMapping("/enroll")
@CrossOrigin
public class EnrollmentController {
	
	@Autowired
	private EnrollmentService enrollmentService;
	
	@Autowired
	private RazorpayService razorpayService;
	
	@PostMapping("/{userId}/{workshopId}")
	public ResponseEntity<EnrollmentsDto> enroll
	(@PathVariable String userId,@PathVariable int workshopId,@RequestBody EnrollmentsDto enrollmentsDto)
	{
		
		return ResponseEntity.
				ok(enrollmentService.enroll(userId, workshopId));
	}
	
	@PostMapping("/confirm")
	public ResponseEntity<String> confirmEnrollment(@RequestBody Map<String, String> payload)
	        throws RazorpayException {

	    System.out.println("===== PAYMENT CONFIRM API HIT =====");
	    System.out.println("Payload received: " + payload);

	    String orderId = payload.get("razorpayOrderId");
	    String paymentId = payload.get("razorpayPaymentId");
	    String signature = payload.get("razorpaySignature");

	    System.out.println("OrderId: " + orderId);
	    System.out.println("PaymentId: " + paymentId);
	    System.out.println("Signature: " + signature);

	    boolean verified = razorpayService.verifyPayment(orderId, paymentId, signature);

	    System.out.println("Verified: " + verified);

	    if (!verified) {
	        return ResponseEntity.badRequest().body("Payment verification failed");
	    }

	    enrollmentService.confirmPayment(orderId, paymentId);

	    return ResponseEntity.ok("Enrollment successful");
	}


}
