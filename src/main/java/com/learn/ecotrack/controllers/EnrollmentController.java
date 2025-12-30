package com.learn.ecotrack.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.ecotrack.dtos.EnrollmentsDto;
import com.learn.ecotrack.services.EnrollmentService;

@RestController
@RequestMapping("/enroll")
public class EnrollmentController {
	
	@Autowired
	private EnrollmentService enrollmentService;
	
	@PostMapping("/{userId}/{workshopId}")
	public ResponseEntity<EnrollmentsDto> enroll
	(@PathVariable String userId,@PathVariable int workshopId,@RequestBody EnrollmentsDto enrollmentsDto)
	{
		return ResponseEntity.
				ok(enrollmentService.enroll(userId, workshopId));
	}

}
