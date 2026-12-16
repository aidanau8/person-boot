package com.pluralsight.personboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PersonController {

    PersonRepository repository;

    @Autowired
    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/persons")
    public List<Person> getAllPeople() {
        return this.repository.findAll();
    }

    @GetMapping("/api/persons/{id}")
    public Person getPersonById(@PathVariable Long id) {
        return this.repository.findById(id).orElse(null);
    }

    @PostMapping("/api/persons")
    public Person createPerson(@RequestBody Person person) {
        return this.repository.save(person);
    }

    @DeleteMapping("/api/persons/{id}")
    public ResponseEntity<Void> deletePersonById(@PathVariable Long id) {
        this.repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/api/persons/{id}")
    public ResponseEntity<Person> updatePersonById(
            @RequestBody Person updatedPerson,
            @PathVariable Long id) {

        Person originalPerson = this.repository.findById(id).orElse(null);

        if (originalPerson == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        if (updatedPerson.getName() == null || updatedPerson.getAge() == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        originalPerson.setName(updatedPerson.getName());
        originalPerson.setAge(updatedPerson.getAge());

        this.repository.save(originalPerson);
        return ResponseEntity.status(HttpStatus.OK).body(originalPerson);
    }
}