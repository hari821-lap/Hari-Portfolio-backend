package com.portfolio.backend.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.portfolio.backend.Entity.Contact;
import com.portfolio.backend.Repository.ContactRepository;

@RestController
@CrossOrigin("*")
public class ContactController {

    @Autowired
    private ContactRepository repository;

    @GetMapping("/")
    public String home() {
        return "Portfolio Backend Running";
    }

    @PostMapping("/contact")
    public String saveMessage(@RequestBody Contact contact) {

        repository.save(contact);

        return "Message Sent Successfully";
    }
}