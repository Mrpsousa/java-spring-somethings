package com.ltp.contacts.pojo;

import java.util.UUID;

import javax.validation.constraints.NotBlank;

// This class represents a Contact.
// It is a simple data object (POJO - Plain Old Java Object) that holds a contact's information.
// Spring uses this class to automatically convert incoming JSON into a Java object (deserialization)
// and to convert a Java object back into JSON to send as a response (serialization).
public class Contact {

    // A unique identifier for each contact.
    private String id;

    // @NotBlank means this field cannot be null, empty (""), or just whitespace (" ").
    // The "message" is what gets returned to the client if the validation fails.
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Phone number cannot be blank")
    private String phoneNumber;

    public Contact(String id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public Contact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Default constructor — Spring/Jackson calls this when converting JSON into a Contact object.
    // We use it to automatically assign a random unique ID to every new contact.
    // UUID.randomUUID() generates a globally unique string like "3f8b2c1a-...".
    public Contact() {
        this.id = UUID.randomUUID().toString();
    }

    // Getters and setters allow Spring and Jackson to read and write each field.
    // Jackson needs a getter to serialize a field to JSON, and a setter to deserialize JSON into the field.

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

}
