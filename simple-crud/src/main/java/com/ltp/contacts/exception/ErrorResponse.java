package com.ltp.contacts.exception;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

// This class defines the structure of the JSON body we send back to the client when an error occurs.
// Instead of Spring's default cryptic error format, we return something clean and readable like:
// {
//   "timestamp": "2024-04-25 10:30:00",
//   "message": ["Contact not found with ID: abc-123"]
// }
public class ErrorResponse {

    // @JsonFormat controls how LocalDateTime is serialized to JSON.
    // Without this, Jackson would output a number array like [2024, 4, 25, 10, 30, 0].
    // With this, it becomes a human-readable string: "2024-04-25 10:30:00".
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    // A list of error messages — useful when multiple validation errors happen at the same time.
    // For example, if both "name" and "phoneNumber" are blank, both messages appear in this list.
    private List<String> message;

    // Constructor automatically records the current date and time when an error response is created.
    public ErrorResponse(List<String> message) {
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public List<String> getMessage() {
        return message;
    }

    public void setMessage(List<String> message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
