package com.ltp.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ltp.contacts.exception.ContactNotFoundException;
import com.ltp.contacts.pojo.Contact;
import com.ltp.contacts.service.ContactService;
import com.ltp.contacts.web.ContactController;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContactController.class)
class oldContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ContactService contactService;

    private Contact buildContact(String name, String phone) {
        Contact contact = new Contact();
        contact.setName(name);
        contact.setPhoneNumber(phone);
        return contact;
    }

    // --- GET /contact/{id} ---

    @Test
    void getContact_returns200WithContact_whenFound() throws Exception {
        Contact contact = buildContact("John", "123456789");
        when(contactService.getContactById(contact.getId())).thenReturn(contact);

        mockMvc.perform(get("/contact/" + contact.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"))
                .andExpect(jsonPath("$.phoneNumber").value("123456789"));
    }

    @Test
    void getContact_returns404_whenNotFound() throws Exception {
        String id = "nonexistent-id";
        when(contactService.getContactById(id)).thenThrow(new ContactNotFoundException(id));

        mockMvc.perform(get("/contact/" + id))
                .andExpect(status().isNotFound());
    }

    // --- POST /contact ---

    @Test
    void createContact_returns201_whenValid() throws Exception {
        Contact contact = buildContact("John", "123456789");

        mockMvc.perform(post("/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contact)))
                .andExpect(status().isCreated());

        verify(contactService, times(1)).saveContact(any(Contact.class));
    }

    @Test
    void createContact_returns400_whenNameIsBlank() throws Exception {
        Contact contact = buildContact("", "123456789");

        mockMvc.perform(post("/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contact)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0]").value("Name cannot be blank"));

        verify(contactService, never()).saveContact(any());
    }

    @Test
    void createContact_returns400_whenPhoneIsBlank() throws Exception {
        Contact contact = buildContact("John", "");

        mockMvc.perform(post("/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contact)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0]").value("Phone number cannot be blank"));

        verify(contactService, never()).saveContact(any());
    }

    // --- PUT /contact/{id} ---

    @Test
    void updateContact_returns200WithUpdatedContact_whenValid() throws Exception {
        Contact contact = buildContact("Jane", "987654321");
        when(contactService.getContactById(contact.getId())).thenReturn(contact);

        mockMvc.perform(put("/contact/" + contact.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contact)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jane"))
                .andExpect(jsonPath("$.phoneNumber").value("987654321"));

        verify(contactService, times(1)).updateContact(eq(contact.getId()), any(Contact.class));
    }

    @Test
    void updateContact_returns400_whenNameIsBlank() throws Exception {
        Contact contact = buildContact("", "123456789");

        mockMvc.perform(put("/contact/some-id")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contact)))
                .andExpect(status().isBadRequest());

        verify(contactService, never()).updateContact(any(), any());
    }

    @Test
    void updateContact_returns404_whenNotFound() throws Exception {
        String id = "nonexistent-id";
        Contact contact = buildContact("John", "123456789");
        doThrow(new ContactNotFoundException(id)).when(contactService).updateContact(eq(id), any());

        mockMvc.perform(put("/contact/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contact)))
                .andExpect(status().isNotFound());
    }

    // --- DELETE /contact/{id} ---

    @Test
    void deleteContact_returns204_whenExists() throws Exception {
        String id = "some-id";
        doNothing().when(contactService).deleteContact(id);

        mockMvc.perform(delete("/contact/" + id))
                .andExpect(status().isNoContent());

        verify(contactService, times(1)).deleteContact(id);
    }

    @Test
    void deleteContact_returns404_whenNotFound() throws Exception {
        String id = "nonexistent-id";
        doThrow(new ContactNotFoundException(id)).when(contactService).deleteContact(id);

        mockMvc.perform(delete("/contact/" + id))
                .andExpect(status().isNotFound());
    }

    // --- GET /contact/all ---

    @Test
    void getContacts_returns200WithList() throws Exception {
        List<Contact> contacts = Arrays.asList(
                buildContact("John", "111"),
                buildContact("Jane", "222")
        );
        when(contactService.getContacts()).thenReturn(contacts);

        mockMvc.perform(get("/contact/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("John"))
                .andExpect(jsonPath("$[1].name").value("Jane"));
    }

    @Test
    void getContacts_returns200WithEmptyList_whenNoContacts() throws Exception {
        when(contactService.getContacts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/contact/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}
