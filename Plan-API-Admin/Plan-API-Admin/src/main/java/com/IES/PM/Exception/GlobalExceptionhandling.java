package com.IES.PM.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionhandling {

	@ExceptionHandler(value = PlanDoesNotExist.class)
	public ResponseEntity<?> handlePlanDoesNotExist() {
		log.warn("Plan Does Not Exist whith this ID");
		return new ResponseEntity("Plan Id Invalid", HttpStatus.OK);
	}
}
