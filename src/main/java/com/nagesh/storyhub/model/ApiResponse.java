package com.nagesh.storyhub.model;

public class ApiResponse<T> {

	private boolean success;
	private String message;
	private T data;

	// Default constructor
	public ApiResponse() {
	}

	// Constructor with all fields
	public ApiResponse(boolean success, String message, T data) {
		this.success = success;
		this.message = message;
		this.data = data;
	}

	// Constructor without data
	public ApiResponse(boolean success, String message) {
		this.success = success;
		this.message = message;
	}

	// Getters & Setters

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	// Static Success Method
	public static <T> ApiResponse<T> success(T data) {
		return new ApiResponse<>(true, "Success", data);
	}

	// Static Error Method
	public static <T> ApiResponse<T> error(String message) {
		return new ApiResponse<>(false, message, null);
	}
}
