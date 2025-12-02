package com.adda.leaveapi.exception.globalException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.adda.leaveapi.dto.responseDTO.ApiResponse;
import com.adda.leaveapi.exception.customException.AlreadyExistException;
import com.adda.leaveapi.exception.customException.BadRequestException;
import com.adda.leaveapi.exception.customException.EmployeeNotFoundException;
import com.adda.leaveapi.exception.customException.LeaveApplicationNotFoundException;
import com.adda.leaveapi.exception.customException.LeaveTypeNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ApiResponse> studentNotFoundException(EmployeeNotFoundException exception) {
		ApiResponse apiResponse = new ApiResponse();
		apiResponse.setMassage(exception.getMessage());
		apiResponse.setDateTime(LocalDateTime.now());
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(AlreadyExistException.class)
	public ResponseEntity<ApiResponse> alreadyExistException(AlreadyExistException exception) {
		ApiResponse apiResponse = new ApiResponse();
		apiResponse.setMassage(exception.getMessage());
		apiResponse.setDateTime(LocalDateTime.now());
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(LeaveApplicationNotFoundException.class)
	public ResponseEntity<ApiResponse> courseNotFoundException(LeaveApplicationNotFoundException exception) {
		ApiResponse apiResponse = new ApiResponse();
		apiResponse.setMassage(exception.getMessage());
		apiResponse.setDateTime(LocalDateTime.now());
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(LeaveTypeNotFoundException.class)
	public ResponseEntity<ApiResponse> enrollmentNotFoundException(LeaveTypeNotFoundException exception) {
		ApiResponse apiResponse = new ApiResponse();
		apiResponse.setMassage(exception.getMessage());
		apiResponse.setDateTime(LocalDateTime.now());
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ApiResponse> badRequestException(BadRequestException exception) {
		ApiResponse apiResponse = new ApiResponse();
		apiResponse.setMassage(exception.getMessage());
		apiResponse.setDateTime(LocalDateTime.now());
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiResponse> badRequestException(HttpMessageNotReadableException exception) {
		ApiResponse apiResponse = new ApiResponse();
		apiResponse.setMassage(exception.getMessage());
		apiResponse.setDateTime(LocalDateTime.now());
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ApiResponse> badRequestException(HttpRequestMethodNotSupportedException exception) {
		ApiResponse apiResponse = new ApiResponse();
		apiResponse.setMassage(exception.getMessage());
		apiResponse.setDateTime(LocalDateTime.now());
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.METHOD_NOT_ALLOWED);
	}

//	@ExceptionHandler(MethodArgumentNotValidException.class)
//	public ResponseEntity<ApiResponse> methodArgumentNotValidException(MethodArgumentNotValidException exception) {
//		System.err.println("dcfgvhbj");
//		ApiResponse apiResponse = new ApiResponse();
//		apiResponse.setMassage(exception.getMessage());
//		apiResponse.setDateTime(LocalDateTime.now());
//		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.BAD_REQUEST);
//	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			errors.put(error.getField(), error.getDefaultMessage());
		});
		return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	}

}
