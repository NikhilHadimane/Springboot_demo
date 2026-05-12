package com.ibm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibm.entity.Person;
import com.ibm.repository.PersonRepository;

@Service
public class PersonService {

    @Autowired
    private PersonRepository repo;

    // Save Person
    public Person savePerson(Person person) {
        return repo.save(person);
    }

    // Get All Persons
    public List<Person> getAllPersons() {
        return repo.findAll();
    }

    // Get Person By ID
    public Person getPersonById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Delete Person
    public String deletePerson(Long id) {

        repo.deleteById(id);

        return "Person Deleted Successfully";
    }

    // Update Person
    public Person updatePerson(Long id, Person person) {

        Person oldPerson = repo.findById(id).orElse(null);

        if (oldPerson != null) {

            oldPerson.setName(person.getName());
            oldPerson.setAge(person.getAge());
            oldPerson.setPassport(person.getPassport());

            return repo.save(oldPerson);
        }

        return null;
    }
}