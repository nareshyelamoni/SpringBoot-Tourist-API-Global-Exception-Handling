package com.naresh.TouristManagementAPIGlobalException.advice;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.naresh.TouristManagementAPIGlobalException.exception.TouristNotFoundException;

@RestControllerAdvice
public class TouristControllerAdvice {
	@ExceptionHandler(TouristNotFoundException.class)
	public ResponseEntity<ErrorDetails> handlerTouristException(TouristNotFoundException tnf){
		ErrorDetails errorDetails=new ErrorDetails("404 not found", tnf.getMessage(), LocalDateTime.now());
		
		return new ResponseEntity<ErrorDetails>(errorDetails,HttpStatus.BAD_REQUEST);
		
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails> handlerException(Exception e){
		ErrorDetails errorDetails=new ErrorDetails("500 Internal Server Error", "An unexpected error occurred", LocalDateTime.now());
		
		return new ResponseEntity<ErrorDetails>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
		
	}

}
