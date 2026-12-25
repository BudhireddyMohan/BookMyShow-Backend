package com.bookMyShow.Exceptions.GlobalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.Exceptions.IncorrectCredintiels;
import com.bookMyShow.Exceptions.IncorrectId;

@RestControllerAdvice
public class GlobalHandler {

	@ExceptionHandler(IncorrectCredintiels.class)
	public ResponseEntity<SucessResponse> incorrectcreadintal(IncorrectCredintiels e){
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new SucessResponse("false",e.getMessage()));
	}



	@ExceptionHandler(IncorrectId.class)
	public ResponseEntity<SucessResponse> IncorrectId(IncorrectId e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new SucessResponse("false",e.getMessage()));
	}

}
