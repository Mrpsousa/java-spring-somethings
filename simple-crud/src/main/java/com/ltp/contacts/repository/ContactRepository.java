package com.ltp.contacts.repository;

import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Repository;

import com.ltp.contacts.pojo.Contact;

// @Repository marks this class as a data access component.
// Spring will manage it as a bean (a shared object) and inject it wherever it's needed.
// In a real application this layer would talk to a database.
// Here we use a simple in-memory List as our "database" to keep things simple.
@Repository
public class ContactRepository {

    // This list acts as our in-memory "database".
    // It lives as long as the application is running — when the app restarts, all data is lost.
    private List<Contact> contacts = new ArrayList<>();

    // Returns the full list of all contacts.
    public List<Contact> getContacts() {
        return contacts;
    }

    // Returns a single contact at the given position (index) in the list.
    // Index 0 = first contact, index 1 = second contact, and so on.
    public Contact getContact(int index) {
        return contacts.get(index);
    }

    // Adds a new contact to the end of the list.
    public void saveContact(Contact contact) {
        contacts.add(contact);
    }

    // Replaces the contact at the given position with a new/updated contact.
    public void updateContact(int index, Contact contact) {
        contacts.set(index, contact);
    }

    // Removes the contact at the given position from the list.
    public void deleteContact(int index) {
        contacts.remove(index);
    }

    // Returns the full list — same as getContacts().
    public List<Contact> getAllContacts() {
        return contacts;
    }

}
