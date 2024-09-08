package com.dhirunand.springbootwebtutorial.advices;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiResponse<T> {

    @JsonFormat(pattern = "hh:mm:ss DD-MM-YYYY")
    private LocalDateTime timestamp;

    // One time this will have either data field or error filed, if data is present then error will be null and similarly
    private T data;
    private ApiError error;


    public ApiResponse() {
        timestamp = LocalDateTime.now();
    }

    public ApiResponse(ApiError error) {
        this(); // calling default constructor from here
        this.error = error;
    }

    public ApiResponse(T data) {
        this(); // calling default constructor from here
        this.data = data;
    }
}
