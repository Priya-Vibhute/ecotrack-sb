package com.learn.ecotrack.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.ecotrack.dtos.WorkShopDto;
import com.learn.ecotrack.entities.WorkShop;
import com.learn.ecotrack.exceptions.NotFoundException;
import com.learn.ecotrack.repositories.WorkShopRepository;
import com.learn.ecotrack.services.WorkShopService;

@Service
public class WorkShopServiceImpl  implements WorkShopService{
	
	@Autowired
	private WorkShopRepository workShopRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	

	@Override
	public WorkShopDto addWorkShop(WorkShopDto workShopDto) {
		
		WorkShop savedWorkshop 
		= workShopRepository.save(modelMapper.map(workShopDto, WorkShop.class));
		
		return modelMapper.map(savedWorkshop, WorkShopDto.class);
	}

	@Override
	public WorkShopDto updateWorkShop(int id, WorkShopDto workShopDto) {
		
		 workShopRepository.findById(id)
		.orElseThrow(()->new NotFoundException("Workshop not found"));
		
		WorkShop workShop  = modelMapper.map(workShopDto, WorkShop.class);
		workShop.setId(id);
		
		WorkShop savedWorkShop = workShopRepository.save(workShop);
		
		return modelMapper.map(savedWorkShop, WorkShopDto.class);
	}

	@Override
	public WorkShopDto getWorkShopById(int id) {
		WorkShop workshop = workShopRepository.findById(id)
				.orElseThrow(()->new NotFoundException("Workshop not found"));
				
		return modelMapper.map(workshop, WorkShopDto.class);
	}

	@Override
	public List<WorkShopDto> getAllWorkshops() {
		
		return workShopRepository.findAllBy().stream()
		 .map(w->modelMapper.map(w, WorkShopDto.class)).toList();	
		
	}

	@Override
	public void deleteWorkShop(int id) {
		WorkShop workshop = workShopRepository.findById(id)
				.orElseThrow(()->new NotFoundException("Workshop not found"));
		
		workShopRepository.delete(workshop);
				
		
	}

}
