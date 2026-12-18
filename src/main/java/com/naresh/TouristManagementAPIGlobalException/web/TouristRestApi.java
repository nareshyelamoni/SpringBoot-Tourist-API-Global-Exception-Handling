package com.naresh.TouristManagementAPIGlobalException.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.naresh.TouristManagementAPIGlobalException.exception.TouristNotFoundException;
import com.naresh.TouristManagementAPIGlobalException.model.Tourist;
import com.naresh.TouristManagementAPIGlobalException.service.ITouristService;

@RestController
public class TouristRestApi {
	@Autowired
	private ITouristService service;
	
	@PostMapping("/regTourist")
	public ResponseEntity<String> registerTourist(@RequestBody Tourist tourist) {
		String res=service.registerTourist(tourist);
		return new ResponseEntity<String>(res,HttpStatus.CREATED);
	}
	
	@GetMapping("/getTourist/{id}")
	public ResponseEntity<Tourist> getTourist(@PathVariable("id") Integer id) throws TouristNotFoundException {
		Tourist tourist=service.fetchTouristById(id);
		return new ResponseEntity<Tourist>(tourist,HttpStatus.OK);
		
	}
	@GetMapping("/getAllTourist")
	public ResponseEntity<List<Tourist>> getAllTouristsInfo() {
		List<Tourist> tourist = service.fetchAllTouristInfo();
		return new ResponseEntity<List<Tourist>>(tourist,HttpStatus.OK);
		
	}
	@PutMapping("/updateTourist")
	public ResponseEntity<String> updateTouristMaxInfo(@RequestBody Tourist tourist) throws TouristNotFoundException {
		String res = service.updateTouristInfo(tourist);
		return new ResponseEntity<String>(res,HttpStatus.OK);
		
	}
	@PatchMapping("/updateTourists/{id}/{budget}")
	public ResponseEntity<String> updateTouristSomeInfoById(@PathVariable("id") Integer id,@PathVariable("budget") Double budget) throws TouristNotFoundException {
		String res = service.updateTouristInfoById(id, budget);
		return new ResponseEntity<String>(res,HttpStatus.OK);
		
	}
	@DeleteMapping("/deleteTourists/{id}")
	public ResponseEntity<String> deleteTouristsInfoById(@PathVariable("id") Integer id) throws TouristNotFoundException {
		String res = service.deleteTouristInfoById(id);
		return new ResponseEntity<String>(res,HttpStatus.OK);
		
	}
}
