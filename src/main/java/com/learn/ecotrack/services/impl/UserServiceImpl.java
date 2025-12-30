package com.learn.ecotrack.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.ecotrack.dtos.UserDto;
import com.learn.ecotrack.entities.Role;
import com.learn.ecotrack.entities.User;
import com.learn.ecotrack.enums.AppRole;
import com.learn.ecotrack.exceptions.NotFoundException;
import com.learn.ecotrack.repositories.RoleRepository;
import com.learn.ecotrack.repositories.UserRepository;
import com.learn.ecotrack.services.UserService;

@Service
public class UserServiceImpl  implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public UserDto createUser(UserDto userDto) {
		
		User user = modelMapper.map(userDto, User.class);
		
		Role role = roleRepository.findByAppRole(AppRole.ROLE_USER)
		.orElseThrow(()->new NotFoundException("Role not found"));
		
		user.setRole(role);
		
		User savedUser = userRepository.save(user);
		
		UserDto savedDto = modelMapper.map(savedUser, UserDto.class);
		
		return savedDto;
	}

}
