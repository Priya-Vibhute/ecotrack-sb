package com.learn.ecotrack.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.ecotrack.dtos.WorkShopDto;
import com.learn.ecotrack.repositories.WorkShopRepository;
import com.learn.ecotrack.services.WorkShopService;



@RestController
@RequestMapping("/workshops")
public class WorkShopController {
	
	@Autowired
	private WorkShopService workShopService;
	
	@PostMapping
	public ResponseEntity<WorkShopDto> createWorkShop
	                                   ( @RequestBody WorkShopDto workShopDto )
	{
		return new ResponseEntity<WorkShopDto>
		        (workShopService.addWorkShop(workShopDto),HttpStatus.CREATED);
	}
	
	@GetMapping
	private ResponseEntity<List<WorkShopDto>> getAllWorkshops()
	{
		return ResponseEntity.ok(workShopService.getAllWorkshops());
	}

	
	@GetMapping("/{id}")
	private ResponseEntity<WorkShopDto> getAllWorkshopById(@PathVariable int id)
	{
		return ResponseEntity.ok(workShopService.getWorkShopById(id));
	}
	
	@DeleteMapping("/{id}")
	private ResponseEntity<Map<String, String>> deleteWorkShopById(@PathVariable Integer id)
	{
		workShopService.deleteWorkShop(id);
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("message", id+ " - workshop deleted");
		
		return ResponseEntity.ok(map);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<WorkShopDto> createWorkShop
	                                   ( @RequestBody WorkShopDto workShopDto ,@PathVariable int id  )
	{
		return ResponseEntity.ok(workShopService.updateWorkShop(id, workShopDto));
	}
	
	
	
}
