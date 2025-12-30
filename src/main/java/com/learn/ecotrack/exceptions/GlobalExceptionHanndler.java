package com.learn.ecotrack.exceptions;



import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHanndler {

	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ApiError>  notFoundExceptionHandler(NotFoundException ex,
			HttpServletRequest request)
	{
		ApiError apiError = new ApiError();
		apiError.setError(ex.getClass().getSimpleName());
		apiError.setErrorMessage(ex.getMessage());
		apiError.setPath(request.getRequestURI());
		
		return new ResponseEntity<ApiError>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiError>  notFoundExceptionHandler(RuntimeException ex,
			HttpServletRequest request)
	{
		ApiError apiError = new ApiError();
		apiError.setError(ex.getClass().getSimpleName());
		apiError.setErrorMessage(ex.getMessage());
		apiError.setPath(request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.contentType(MediaType.APPLICATION_JSON)
				.body(apiError);
	}

}
