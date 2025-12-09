package com.cwa.crud_springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/persons")
public class PersonController {
    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping
    public ResponseEntity<List<Person>> getAlL(){
        return new ResponseEntity<>(personRepository.findAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Person> createPersson(@RequestBody Person person){
        Person personcreated = personRepository.save(person);
        return new ResponseEntity<>(personcreated, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
        public ResponseEntity<Person> getByID(@PathVariable Long id){
        Optional<Person> person = personRepository.findById(id);
        return person.map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> PersonById(@PathVariable Long id,@RequestBody Person personInfo){
        Optional<Person> person = personRepository.findById(id);
        if(person.isPresent()){
            Person existe = person.get();
            existe.setName(personInfo.getName());
            existe.setCity(personInfo.getCity());
            Person personCreated = personRepository.save(existe);
            return new ResponseEntity<>(personCreated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
@DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        Optional<Person> person = personRepository.findById(id);
        if(person.isPresent()){
            personRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }




}