package com.codegnan.exceptions;

public class InvalidDateFormatException extends RuntimeException {
	public InvalidDateFormatException(Throwable cause) {
	super("Invalid date Format, Expected format:dd-MM-yyyy",cause);

}
}
