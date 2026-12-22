package com.learning.spring.service;


import com.learning.spring.entity.Person;
import com.learning.spring.entity.PersonDetail;
import com.learning.spring.model.PersonDto;
import com.learning.spring.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PersonService {


    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public String createPerson(PersonDto personDto) {
        Person person = new Person();
        person.setName(personDto.getName());
        person.setAge(personDto.getAge());
        person.setPersonDetail(new PersonDetail(personDto.getAddress()));

        personRepository.save(person);

        return "person created successfull";

    }

    public List<PersonDto> getAllPerson() {
       return personRepository.findAll()
                .stream()
                .map(p-> new PersonDto(p.getId(),p.getName(),
                        p.getAge(),
                        p.getPersonDetail().getAddress(),
                        p.getPersonDocumentList()))
                .collect(Collectors.toList());
    }

    public PersonDto getPersonById(Long id) {
      Optional<Person> person = personRepository.findById(id);
      if(person.isEmpty()){
          throw new RuntimeException("Perosn not found ");
      }

      return PersonDto.toDto(person.get());

    }

    public PersonDto updatePerson(Long id, PersonDto personDto) {
         Optional<Person> person = personRepository.findById(id);
         if(person.isEmpty()){
             throw new RuntimeException("Person not found");
         }

         Person person1 = person.get();
         person1.setName(personDto.getName());
         person1.setAge(personDto.getAge());
         person1.getPersonDetail().setAddress(personDto.getAddress());

         Person savedPerson = personRepository.save(person1);

         return PersonDto.toDto(savedPerson);
    }

    public String deletePerson(Long id) {
       Optional<Person> person = personRepository.findById(id);
       if(person.isEmpty()){
           throw new RuntimeException("Person not Found");
       }
       personRepository.delete(person.get());
       return "Person Deleted successfully";
    }
}
