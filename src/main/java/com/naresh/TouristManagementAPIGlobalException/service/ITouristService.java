package com.naresh.TouristManagementAPIGlobalException.service;

import java.util.List;

import com.naresh.TouristManagementAPIGlobalException.exception.TouristNotFoundException;
import com.naresh.TouristManagementAPIGlobalException.model.Tourist;

public interface ITouristService {
	
	String registerTourist(Tourist tourist);
	Tourist fetchTouristById(Integer id)throws TouristNotFoundException;
	List<Tourist> fetchAllTouristInfo();
	String updateTouristInfo(Tourist tourist)throws TouristNotFoundException;
	String updateTouristInfoById(Integer id,Double budget)throws TouristNotFoundException;
	String deleteTouristInfoById(Integer id)throws TouristNotFoundException;
}

