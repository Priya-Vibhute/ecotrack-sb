package com.learn.ecotrack.dtos;


import com.learn.ecotrack.entities.User;
import com.learn.ecotrack.enums.RequestStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecycleRequestDto {
	
	private Integer id;
	private String itemType;
	private String itemImage;
	private int quantity;
	private String reason;
	private RequestStatus requestStatus;
	private User user;

}
