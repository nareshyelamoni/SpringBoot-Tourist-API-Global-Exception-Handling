package com.naresh.TouristManagementAPIGlobalException.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.naresh.TouristManagementAPIGlobalException.dao.ITouristRepo;
import com.naresh.TouristManagementAPIGlobalException.exception.TouristNotFoundException;
import com.naresh.TouristManagementAPIGlobalException.model.Tourist;
import com.naresh.TouristManagementAPIGlobalException.service.ITouristService;

@Service
public class TouristService implements ITouristService {
	
	@Autowired
	private ITouristRepo repo;

	@Override
	public String registerTourist(Tourist tourist) {
		Tourist candiate=repo.save(tourist);
		return "Tourist info register with id "+candiate.getId();
	}

	@Override
	public Tourist fetchTouristById(Integer id) throws TouristNotFoundException {
		
		return repo.findById(id).orElseThrow(()->new TouristNotFoundException("Tourist with given id not found"));
	}

	@Override
	public List<Tourist> fetchAllTouristInfo() {
		return repo.findAll();
	}

	@Override
	public String updateTouristInfo(Tourist tourist) throws TouristNotFoundException{
		Optional<Tourist> optional = repo.findById(tourist.getId());
		if(optional.isPresent()) {
			repo.save(tourist);
			return "Tourist info is update succesfully";
		}else {
			throw new TouristNotFoundException("Tourist with given id not found");
		}
		
	}

	@Override
	public String updateTouristInfoById(Integer id,Double budget) throws TouristNotFoundException {
		Optional<Tourist> optional = repo.findById(id);
		if(optional.isPresent()) {
			Tourist tour = optional.get();
			tour.setBudget(budget);
			repo.save(tour);
			return "Tourist info is update succesfully";
		}else {
			throw new TouristNotFoundException("Tourist with given id not found");
		}
	}

	@Override
	public String deleteTouristInfoById(Integer id) throws TouristNotFoundException {
		Optional<Tourist> optional = repo.findById(id);
		if(optional.isPresent()) {
			repo.deleteById(id);
			return "Tourist info is deleted succesfully";
		}else {
			throw new TouristNotFoundException("Tourist with given id not found");
		}
	}

}

