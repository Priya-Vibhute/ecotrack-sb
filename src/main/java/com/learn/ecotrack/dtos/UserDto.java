package com.learn.ecotrack.dtos;

import java.util.List;

import com.learn.ecotrack.entities.RecycleRequest;
import com.learn.ecotrack.entities.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	

	private String id;
	private String name;
	private String email;
	private String password;
	private String phoneNo;
	private int age;
	private List<RecycleRequest> recycleRequests;
	private Role role;

}
