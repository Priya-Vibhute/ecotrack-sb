package com.learn.ecotrack.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.ecotrack.dtos.RecycleRequestDto;
import com.learn.ecotrack.entities.RecycleRequest;
import com.learn.ecotrack.entities.User;
import com.learn.ecotrack.enums.RequestStatus;
import com.learn.ecotrack.exceptions.NotFoundException;
import com.learn.ecotrack.repositories.RecycleRequestRepository;
import com.learn.ecotrack.repositories.UserRepository;
import com.learn.ecotrack.services.RecycleRequestService;

@Service
public class RecycleRequestServiceImpl implements RecycleRequestService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private RecycleRequestRepository recycleRequestRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public RecycleRequestDto addRequest(RecycleRequestDto recycleRequestDto,String userId) {
		
		User user = 
				userRepository.findById(userId).orElseThrow(()->new NotFoundException("user not found"));
		
		RecycleRequest request = modelMapper.map(recycleRequestDto, RecycleRequest.class);
		
		request.setUser(user);
		request.setRequestStatus(RequestStatus.PENDING);
		
		RecycleRequest savedRequest = recycleRequestRepository.save(request);
		
		return modelMapper.map(savedRequest, RecycleRequestDto.class);
	}

	@Override
	public RecycleRequestDto rejectRequest(int requestId, String reason) {
		
		RecycleRequest request = recycleRequestRepository.findById(requestId)
				.orElseThrow(()->
		new NotFoundException("Request Not found"));
		
		request.setRequestStatus(RequestStatus.REJECTED);
		request.setReason(reason);
		
		RecycleRequest savedRequest = recycleRequestRepository.save(request);
		
		return modelMapper.map(savedRequest, RecycleRequestDto.class);
	}

	@Override
	public RecycleRequestDto approveRequest(int requestId) {
		RecycleRequest request = recycleRequestRepository.findById(requestId)
				.orElseThrow(()->
		new NotFoundException("Request Not found"));
		
		request.setRequestStatus(RequestStatus.APPROVED);
		request.setReason(null);
		RecycleRequest savedRequest = recycleRequestRepository.save(request);
		return modelMapper.map(savedRequest, RecycleRequestDto.class);
	}

	@Override
	public String setRequestImage(String image, int id) {
		
		RecycleRequest request = recycleRequestRepository.findById(id)
				.orElseThrow(()->
		new NotFoundException("Request Not found"));
		
		request.setItemImage(image);
		RecycleRequest savedRequest = recycleRequestRepository.save(request);
		return savedRequest.getItemImage();
		
	}

}
