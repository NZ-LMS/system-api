package com.nozomi.system_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class InvalidLoginAccessException extends RuntimeException {
    public InvalidLoginAccessException(String message) {
        super(message);
    }
}
