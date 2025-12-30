package com.learn.ecotrack.services;

import com.learn.ecotrack.dtos.WorkShopDto;
import java.util.List;
public interface WorkShopService {
	
      WorkShopDto	addWorkShop(WorkShopDto workShopDto);
      WorkShopDto	updateWorkShop(int id,WorkShopDto workShopDto);
      WorkShopDto	getWorkShopById(int id);
      List<WorkShopDto> getAllWorkshops();
      void deleteWorkShop(int id);

}
