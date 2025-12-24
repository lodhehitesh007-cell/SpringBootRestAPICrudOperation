package com.example.demo.controler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.exception.IDNotfoundexception;
import com.example.demo.fieldmissing.MandatoryfieldmissingException;

@RestControllerAdvice
public class GlobalExceptionHnadler {
	
	
	@ExceptionHandler(IDNotfoundexception.class)
	@ResponseStatus(code =HttpStatus.NOT_FOUND)
	public String RuntimeExceptionHandler(IDNotfoundexception ex) {
		return ex.getErrmsg();
	}
	
	@ExceptionHandler(MandatoryfieldmissingException.class)
	public ResponseEntity<String> Mandatoryfieldmissingexception(MandatoryfieldmissingException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getErrmsg());
	}

}
