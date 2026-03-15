package com.nagesh.storyhub.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import com.nagesh.storyhub.model.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiResponse<?>> handleRuntime(RuntimeException ex) {
		return ResponseEntity.badRequest().body(ApiResponse.error(ex.getMessage()));
	}

	/*
	 * @ExceptionHandler(Exception.class) public ResponseEntity<ApiResponse<?>>
	 * handleGeneral(Exception ex) { return
	 * ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.
	 * error("Something went wrong")); }
	 */

	
	  @ExceptionHandler(Exception.class) public ResponseEntity<ApiResponse<?>>
	  handle(Exception ex) {
	  
	  ex.printStackTrace(); // VERY IMPORTANT
	  
	  return
	  ResponseEntity.internalServerError().body(ApiResponse.error(ex.getMessage()))
	  ; }
	  @ExceptionHandler(MaxUploadSizeExceededException.class)
	    public ResponseEntity<?> handleMaxSizeException() {
	        return ResponseEntity.badRequest().body("File size exceeds limit!");
	    }
}