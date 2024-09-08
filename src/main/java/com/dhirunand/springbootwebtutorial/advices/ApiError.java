package com.dhirunand.springbootwebtutorial.advices;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.util.List;

@Data // sets getter & setters
@Builder // create builder pattern as well so we can create easily
public class ApiError {
    private HttpStatus status;
    private String message;
    private List<String> subErrors;
}
