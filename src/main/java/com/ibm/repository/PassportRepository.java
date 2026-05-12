package com.ibm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ibm.entity.Passport;

public interface PassportRepository extends JpaRepository<Passport, Long> {

}
