package com.RESTAPI.USER.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.RESTAPI.USER.Exceptionn.IDNotFoundException;
import com.RESTAPI.USER.Exceptionn.MandatoryFeildMissingException;
@RestControllerAdvice
public class GlobalExceptionHandler {

	
	//handler methods get method
	@ExceptionHandler(IDNotFoundException.class)
	@ResponseStatus(code =HttpStatus.NOT_FOUND)
	public String runtimeExceptionHandler(IDNotFoundException ex) {
		return ex.getErrmsg();
	}

// handler method for post mapping
	@ExceptionHandler(MandatoryFeildMissingException.class)
	@ResponseStatus(code =HttpStatus.BAD_REQUEST)

	public String mandatoryFeildMissingException(MandatoryFeildMissingException ex) {
		 return ex.getErrmsg();
	}
}
