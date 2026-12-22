package com.learning.spring.controller;

import com.learning.spring.model.PersonDto;
import com.learning.spring.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/person")
public class PersonController {


    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping
    public ResponseEntity<String> createPerson(@RequestBody PersonDto personDto){
        return ResponseEntity.ok(personService.createPerson(personDto));
    }

    @GetMapping
    public ResponseEntity<List<PersonDto>> getAllPerson(){
        return ResponseEntity.ok(personService.getAllPerson());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonDto> getPersonById(@PathVariable Long id){
        return ResponseEntity.ok(personService.getPersonById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonDto> updatePerson(@PathVariable Long id,
                                                  @RequestBody PersonDto personDto){

        return ResponseEntity.ok(personService.updatePerson(id,personDto));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePerson(@PathVariable Long id){
        return ResponseEntity.ok(personService.deletePerson(id));
    }

}