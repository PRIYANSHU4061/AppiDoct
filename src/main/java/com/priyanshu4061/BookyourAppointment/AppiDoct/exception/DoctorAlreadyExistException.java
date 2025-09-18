package com.priyanshu4061.BookyourAppointment.AppiDoct.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class DoctorAlreadyExistException extends RuntimeException{
    public DoctorAlreadyExistException(String message) {
        super(message);
    }
}
