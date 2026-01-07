package com.learn.ecotrack.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.ecotrack.dtos.EnrollmentsDto;
import com.learn.ecotrack.entities.Enrollments;
import com.learn.ecotrack.entities.User;
import com.learn.ecotrack.entities.WorkShop;
import com.learn.ecotrack.enums.PaymentStatus;
import com.learn.ecotrack.exceptions.NotFoundException;
import com.learn.ecotrack.repositories.EnrollmentRepository;
import com.learn.ecotrack.repositories.UserRepository;
import com.learn.ecotrack.repositories.WorkShopRepository;
import com.learn.ecotrack.services.EnrollmentService;
import com.learn.ecotrack.services.RazorpayService;
import com.razorpay.Order;
import com.razorpay.RazorpayException;

@Service
public class EnrollmentServiceImpl implements EnrollmentService{
	
	@Autowired
	private EnrollmentRepository enrollmentRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private WorkShopRepository workShopRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private RazorpayService razorpayService;


	@Override
	public EnrollmentsDto enroll(String userId, int workshopId) {
		
		
		if(enrollmentRepository.existsByUserIdAndWorkShopId(userId, workshopId))
		        throw new NotFoundException("user has already enrolled");
			
		
		User user = userRepository.findById(userId)
		.orElseThrow(()->new NotFoundException("user not found"));
		
		WorkShop workshop = workShopRepository.findById(workshopId)
		.orElseThrow(()->new NotFoundException("workshop not found"));
		
		
		Order order;
		try {
		    order = razorpayService.createOrder(workshop.getPrice());
		} catch (RazorpayException e) {
		    throw new RuntimeException("Unable to create Razorpay order");
		}
		
		Enrollments enrollments = new Enrollments();
		enrollments.setUser(user);
		enrollments.setWorkShop(workshop);
		enrollments.setAmount(workshop.getPrice());
		enrollments.setPaymentStatus(PaymentStatus.CREATED);
		enrollments.setRazorpayOrderId(order.get("id"));
		
		Enrollments savedEnrollment = enrollmentRepository.save(enrollments);
			
		return modelMapper.map(savedEnrollment, EnrollmentsDto.class);
	}
	
	
	@Override
    public void confirmPayment(String orderId, String paymentId) {
        Enrollments enrollment = enrollmentRepository
                .findByRazorpayOrderId(orderId)
                .orElseThrow(() -> new NotFoundException("Enrollment not found"));

        enrollment.setRazorpayPaymentId(paymentId);
        enrollment.setPaymentStatus(PaymentStatus.SUCCESS);

        enrollmentRepository.save(enrollment);
    }

}
