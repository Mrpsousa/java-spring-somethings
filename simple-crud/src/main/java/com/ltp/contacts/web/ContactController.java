package com.ltp.contacts.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;

import javax.validation.Valid;

import com.ltp.contacts.pojo.Contact;
import com.ltp.contacts.service.ContactService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


// @RestController combines two annotations:
//   - @Controller: marks this class as a Spring MVC controller that handles HTTP requests
//   - @ResponseBody: tells Spring that return values should be written as JSON in the response body
// Every public method here maps to an HTTP endpoint (a URL the client can call).
@RestController
public class ContactController {

    // Spring automatically injects the ContactService implementation (ContactServiceImpl) here.
    // The controller doesn't know or care about the details — it just calls the interface methods.
    @Autowired
    private ContactService contactService;

    // GET /contact/{id}
    // @GetMapping maps HTTP GET requests to this method.
    // @PathVariable extracts the {id} value from the URL and passes it as a method parameter.
    //   Example: GET /contact/abc-123 → id = "abc-123"
    // ResponseEntity lets us control both the response body and the HTTP status code.
    // @Tag(name = "get contact", description = "Get a contact by its unique ID")
    @Operation(summary = "Get a contact", description = "Retrieves a contact by its unique ID")
    @GetMapping("contact/{id}")
    public ResponseEntity<Contact> getContact(@PathVariable String id) {
        Contact contact = contactService.getContactById(id);
        return new ResponseEntity<>(contact, HttpStatus.OK); // 200 OK
    }

    // POST /contact
    // @PostMapping maps HTTP POST requests to this method.
    // @RequestBody tells Spring to read the JSON from the request body and convert it to a Contact object.
    // @Valid triggers the validation rules defined on the Contact class (like @NotBlank).
    //   If validation fails, Spring throws MethodArgumentNotValidException before this method body runs,
    //   and ApplicationExceptionHandler returns a 400 error response to the client.
    // @Tag(name = "create contact", description = "Create a new contact")
    @Operation(summary = "Create a contact", description = "Creates a new contact with the provided name and phone number") 
    @PostMapping("contact")
    public ResponseEntity<HttpStatus> createContact(@Valid @RequestBody Contact contact) {
        contactService.saveContact(contact);
        return new ResponseEntity<>(HttpStatus.CREATED); // 201 Created — resource was successfully created
    }

    // PUT /contact/{id}
    // @PutMapping maps HTTP PUT requests — used to fully replace/update an existing resource.
    // @Valid ensures the incoming contact data also passes validation before processing.
    // @Tag(name = "update contact", description = "Update an existing contact")
    @Operation(summary = "Update a contact", description = "Updates an existing contact by its unique ID")
    @PutMapping("contact/{id}")
    public ResponseEntity<Contact> putContact(@PathVariable String id, @Valid @RequestBody Contact contact) {
        contactService.updateContact(id, contact);
        // We fetch the updated contact to return its current state in the response.
        return new ResponseEntity<>(contactService.getContactById(id), HttpStatus.OK); // 200 OK
    }

    // DELETE /contact/{id}
    // @DeleteMapping maps HTTP DELETE requests — used to remove a resource.
    // A try-catch is used here so the controller itself handles the "not found" case
    // and returns 404 directly, without going through the global exception handler.
    // @Tag(name = "delete contact", description = "Delete an existing contact")
    @Operation(summary = "Delete a contact", description = "Deletes a contact by its unique ID")
    @DeleteMapping("contact/{id}")
    public ResponseEntity<HttpStatus> deleteContact(@PathVariable String id) {
        try {
            contactService.deleteContact(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content — deleted successfully, no body needed
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404 Not Found — no contact with that ID
        }
    }

    // GET /contact/all
    // Returns the complete list of contacts as a JSON array.
    // Spring MVC resolves /contact/all before /contact/{id} because a literal path is more specific.
    // @Tag(name = "get contacts", description = "Get all contacts")
    @Operation(summary = "Get all contacts", description = "Returns a list of all contacts in the system")
    @GetMapping("contact/all")
    public ResponseEntity<List<Contact>> getContacts() {
        List<Contact> contacts = contactService.getContacts();
        return new ResponseEntity<>(contacts, HttpStatus.OK); // 200 OK
    }

}
