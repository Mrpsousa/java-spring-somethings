package com.ltp.contacts;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.HttpHeaders;
import org.springframework.web.context.request.WebRequest;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import org.springframework.http.HttpStatus;
import com.ltp.contacts.exception.ContactNotFoundException;
import com.ltp.contacts.exception.ErrorResponse;


// @ControllerAdvice makes this class a global exception handler.
// Instead of catching errors inside each controller method, we centralize them here.
// Spring automatically routes exceptions thrown anywhere in the app to the matching method below.
//
// We extend ResponseEntityExceptionHandler to inherit Spring's built-in handling for
// common exceptions. We can then override specific methods to customize the response format.
@ControllerAdvice
public class ApplicationExceptionHandler extends ResponseEntityExceptionHandler {

    // @ExceptionHandler tells Spring: "when a ContactNotFoundException is thrown anywhere in the app,
    // call this method to handle it instead of returning Spring's default error page."
    @ExceptionHandler(ContactNotFoundException.class)
    public ResponseEntity<Object> handleContactNotFoundException(ContactNotFoundException ex) {
        // We wrap the error message in an ErrorResponse object and return HTTP 404 Not Found.
        ErrorResponse errorResponse = new ErrorResponse(Arrays.asList(ex.getMessage()));
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    // This method overrides the default behavior for validation errors (@Valid failures).
    // It is automatically called when a @Valid check fails in any controller.
    // MethodArgumentNotValidException holds all the field-level errors from the failed validation.
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {

        // We loop through all validation errors and collect their messages into a list.
        // For example: ["Name cannot be blank", "Phone number cannot be blank"]
        List<String> errors = new ArrayList<>();
        for (ObjectError error : ex.getBindingResult().getAllErrors()) {
            errors.add(error.getDefaultMessage());
        }

        // We return the list of error messages inside an ErrorResponse body with HTTP 400 Bad Request.
        return new ResponseEntity<>(new ErrorResponse(errors), HttpStatus.BAD_REQUEST);
    }
}
