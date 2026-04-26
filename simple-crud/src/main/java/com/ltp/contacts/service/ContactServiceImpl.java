package com.ltp.contacts.service;

import com.ltp.contacts.exception.ContactNotFoundException;
import com.ltp.contacts.pojo.Contact;
import java.util.stream.IntStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ltp.contacts.repository.ContactRepository;

// @Service marks this class as a service component — it contains the business logic.
// Spring will create one instance of it and inject it wherever ContactService is needed.
// This class implements the ContactService interface, providing the actual logic for each operation.
@Service
public class ContactServiceImpl implements ContactService {

    // @Autowired tells Spring to automatically inject the ContactRepository bean here.
    // We don't create it with "new" — Spring finds the existing instance and provides it for us.
    @Autowired
    private ContactRepository contactRepository;

    // Finds the index (position) of the contact in the list by its ID,
    // then uses that index to retrieve and return the contact from the repository.
    @Override
    public Contact getContactById(String id) {
        return contactRepository.getContact(findIndexById(id));
    }

    @Override
    public void saveContact(Contact contact) {
        System.out.println("Saving contact ID: " + contact.getId());
        contactRepository.saveContact(contact);
    }

    // Finds the correct position in the list by ID, then replaces the contact at that position.
    @Override
    public void updateContact(String id, Contact contact) {
        contactRepository.updateContact(findIndexById(id), contact);
    }

    // Finds the correct position in the list by ID, then removes the contact at that position.
    @Override
    public void deleteContact(String id) {
        contactRepository.deleteContact(findIndexById(id));
    }

    @Override
    public List<Contact> getContacts() {
        return contactRepository.getContacts();
    }

    // Helper method: searches the contact list for the position (index) of the contact with the given ID.
    //
    // IntStream.range(0, size) generates a sequence of numbers: 0, 1, 2, ... (one per contact).
    // .filter() keeps only the number where the contact at that position has the matching ID.
    // .findFirst() returns the first (and only) match, wrapped in an Optional.
    // .orElseThrow() throws ContactNotFoundException if no contact with that ID was found.
    private int findIndexById(String id) {
        return IntStream.range(0, contactRepository.getContacts().size())
            .filter(index -> contactRepository.getContacts().get(index).getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new ContactNotFoundException(id));
    }
}
