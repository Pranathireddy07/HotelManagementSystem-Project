package com.codegnan.exceptions;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;

/**
* Standard API error response model for HMS
*/

@AllArgsConstructor
public class ApiError {
	private final int status = 0;
	private final String error = "";
	private final String message = "";
	private final String path = "";     
	// API path
	public int getStatus() {
		return status;
	}
	public String getError() {
		return error;
	}
	public String getMessage() {
		return message;
	}
	public String getPath() {
		return path;
	}
	
}

