package com.priyanshu4061.BookyourAppointment.AppiDoct.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class GuardianNotFoundException extends RuntimeException{
    public GuardianNotFoundException(String message) {
        super(message);
    }
}
