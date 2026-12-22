package com.learning.spring.entity;

import jakarta.persistence.*;

import java.util.List;

//ORM
@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column
    private Integer age;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "person_detail_id")
    private PersonDetail personDetail;

    @OneToMany(mappedBy = "person",cascade = CascadeType.ALL)
    private List<PersonDocument> personDocumentList;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public PersonDetail getPersonDetail() {
        return personDetail;
    }

    public void setPersonDetail(PersonDetail personDetail) {
        this.personDetail = personDetail;
    }

    public List<PersonDocument> getPersonDocumentList() {
        return personDocumentList;
    }

    public void setPersonDocumentList(List<PersonDocument> personDocumentList) {
        this.personDocumentList = personDocumentList;
    }
}
