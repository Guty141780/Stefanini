package com.gutierrez.backend_gutierrez.repository;

import com.gutierrez.backend_gutierrez.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer> {
}
