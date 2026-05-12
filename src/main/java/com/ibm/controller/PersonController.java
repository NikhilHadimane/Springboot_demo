package com.ibm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.entity.Person;
import com.ibm.service.PersonService;

@RestController
@RequestMapping("/persons")
public class PersonController {

    @Autowired
    private PersonService service;

    // Save Person
    @PostMapping
    public Person savePerson(@RequestBody Person person) {

        return service.savePerson(person);
    }

    // Get All Persons
    @GetMapping
    public List<Person> getAllPersons() {

        return service.getAllPersons();
    }

    // Get Person By ID
    @GetMapping("/{id}")
    public Person getPersonById(@PathVariable Long id) {

        return service.getPersonById(id);
    }

    // Delete Person
    @DeleteMapping("/{id}")
    public String deletePerson(@PathVariable Long id) {

        return service.deletePerson(id);
    }

    // Update Person
    @PutMapping("/{id}")
    public Person updatePerson(@PathVariable Long id,
                               @RequestBody Person person) {

        return service.updatePerson(id, person);
    }
}