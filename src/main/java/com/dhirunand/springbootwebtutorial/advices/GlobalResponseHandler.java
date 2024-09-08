package com.dhirunand.springbootwebtutorial.advices;

import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {
    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true; //convert each n every response body, i don't want to check it for diff-2 returnType so simply return true from here
                    // so it supports conversion on each n every api response
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        // we need to transform this (Object body) to another body( return type / object) so return type is always uniform throughout
        if (body instanceof ApiResponse<?>) return body; // true when returned error/exception since in GlobalExceptionHandler we are returning this responce
        else return new ApiResponse<>(body); // ApiResponse(T data) this constructor will be called i.e our response(body) will become data in ApiResponse object
    }
}
