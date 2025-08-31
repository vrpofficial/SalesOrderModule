package com.vrp.official.api_microservice.exception;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.validation.ConstraintViolationException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.vrp.official.api_microservice.payload.ExceptionDto;

@ControllerAdvice
public class GlobalExceptionHandler /* extends ResponseEntityExceptionHandler */{
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ExceptionDto> handleResourceNotFoundException(ResourceNotFoundException exception,
																		WebRequest webRequest){
		ExceptionDto errorResponse = new ExceptionDto(new Date(), exception.getMessage(), webRequest.getDescription(false));
		return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ExceptionDto> handleGeneralException(Exception exception,
																		WebRequest webRequest){
		ExceptionDto errorResponse = new ExceptionDto(new Date(), exception.getMessage(), webRequest.getDescription(false));
		return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(DataMisMatchException.class)
	public ResponseEntity<ExceptionDto> handleDataMisMatchException(DataMisMatchException exception,
																		WebRequest webRequest){
		ExceptionDto errorResponse = new ExceptionDto(new Date(), exception.getMessage(), webRequest.getDescription(false));
		return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
	}
	
//	@Override
//	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
//			HttpHeaders headers, HttpStatus status, WebRequest request) {
//
//		Map<String, String> errors = new HashMap<>();
//		ex.getBindingResult().getAllErrors().forEach((error) -> {
//			String eField = ((FieldError)error).getField();
//			errors.put(eField, error.getDefaultMessage());
//		});
//		
//		return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
//	}
	
	@ExceptionHandler({MethodArgumentNotValidException.class, ConstraintViolationException.class})
	public ResponseEntity<Object> handleMethodArgumentNotValid(Exception ex, 
			WebRequest request) {

		Map<String, String> errors = new HashMap<>();
		if(ex instanceof MethodArgumentNotValidException) {
			MethodArgumentNotValidException exception = (MethodArgumentNotValidException) ex;
			exception.getBindingResult().getAllErrors().forEach((error) -> {
				String eField = ((FieldError)error).getField();
				errors.put(eField, error.getDefaultMessage());
			});
		}else {
			ConstraintViolationException exception = (ConstraintViolationException) ex;
			exception.getConstraintViolations().forEach((error) -> {
				String eField = ((FieldError)error).getField();
				errors.put(eField, error.getMessage());
			});
		}
		
		
		return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
	}
}
