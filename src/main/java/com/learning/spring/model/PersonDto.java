package com.learning.spring.model;

import com.learning.spring.entity.Person;
import com.learning.spring.entity.PersonDocument;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonDto {

    private Long id;
    private String name;
    private Integer age;
    private String address;
    private List<PersonDocument> personDocumentList;

    public static PersonDto toDto(Person person){
       return PersonDto.builder()
                .id(person.getId())
                .name(person.getName())
                .age(person.getAge())
                .address(person.getPersonDetail().getAddress())
                .build();
    }
}
