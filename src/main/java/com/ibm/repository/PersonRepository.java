package com.ibm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ibm.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {

}
