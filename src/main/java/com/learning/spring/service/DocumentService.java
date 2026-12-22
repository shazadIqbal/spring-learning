package com.learning.spring.service;

import com.learning.spring.entity.Person;
import com.learning.spring.entity.PersonDocument;
import com.learning.spring.repository.DocumentRepository;
import com.learning.spring.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {


    private final DocumentRepository documentRepository;
    private final PersonRepository personRepository;

    public DocumentService(DocumentRepository documentRepository, PersonRepository personRepository) {
        this.documentRepository = documentRepository;
        this.personRepository = personRepository;
    }

    public String createDocumentsByPersonId(Long personId,
                                            List<PersonDocument> personDocumentList) {

        Optional<Person> person = personRepository.findById(personId);
        if(person.isEmpty()){
            throw  new RuntimeException("Person not found");
        }

        Person person1 = person.get();
        for(PersonDocument personDocument :personDocumentList){
            personDocument.setPerson(person1);
        }
        person1.setPersonDocumentList(personDocumentList);
        personRepository.save(person1);
        return "Documents Added!!";



    }
}
