package com.polytech.polytech.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.io.Serial;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "not found")
public class TreeNotFoundException extends RuntimeException
{
    @Serial
    private static final long serialVersionUID = 1L;

    public TreeNotFoundException(String message) {
        super(message);
    }
}
