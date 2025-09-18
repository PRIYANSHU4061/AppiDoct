package com.priyanshu4061.BookyourAppointment.AppiDoct.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class GuardianAlreadyExistException extends RuntimeException {
    public GuardianAlreadyExistException(String message) {
        super(message);
    }
}
