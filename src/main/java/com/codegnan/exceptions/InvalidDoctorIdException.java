package com.codegnan.exceptions;

import com.codegnan.entity.Patient;

public class InvalidDoctorIdException  extends RuntimeException{
public InvalidDoctorIdException(String msg) {
	super(msg);
}
}
