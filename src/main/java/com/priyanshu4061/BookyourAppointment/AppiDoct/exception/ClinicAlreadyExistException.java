package com.priyanshu4061.BookyourAppointment.AppiDoct.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class ClinicAlreadyExistException extends RuntimeException {
    public ClinicAlreadyExistException(String message) {
        super(message);
    }
}
