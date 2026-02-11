package com.codegnan.exceptions;

public class InvalidPatientIdException  extends RuntimeException{
	public InvalidPatientIdException(String msg) {
		super(msg);
	}

}
