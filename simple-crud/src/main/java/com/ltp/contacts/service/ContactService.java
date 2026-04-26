package com.ltp.contacts.service;

import com.ltp.contacts.pojo.Contact;
import java.util.List;

// This is an interface — it defines WHAT the service can do, but not HOW.
// The controller depends on this contract, not on a specific class.
// This is good practice because:
//   - it makes the code easier to test (we can swap in a fake implementation)
//   - it separates the "what" from the "how", keeping code organized
// The actual logic lives in ContactServiceImpl, which implements this interface.
public interface ContactService {
    Contact getContactById(String id);
    void saveContact(Contact contact);
    void updateContact(String id, Contact contact);
    void deleteContact(String id);
    List<Contact> getContacts();
}
