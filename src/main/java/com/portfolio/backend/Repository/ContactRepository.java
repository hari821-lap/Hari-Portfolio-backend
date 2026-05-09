package com.portfolio.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.portfolio.backend.Entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Integer> {

}