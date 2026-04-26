package com.ltp.contacts.exception;

// This is a custom exception class we created to represent the specific error
// of "a contact with that ID does not exist."
//
// We extend RuntimeException so we don't need to declare it with "throws" in every method.
// Spring can catch it and send a proper error response via ApplicationExceptionHandler.
public class ContactNotFoundException extends RuntimeException {

    // When this exception is created, we pass the ID that was not found.
    // We call super() to set the message in the parent RuntimeException class.
    // That message can then be retrieved with ex.getMessage() in the exception handler.
    public ContactNotFoundException(String id) {
        super("Contact not found with ID: " + id);
    }

}
