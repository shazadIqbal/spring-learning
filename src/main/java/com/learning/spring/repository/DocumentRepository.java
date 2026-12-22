package com.learning.spring.repository;

import com.learning.spring.entity.PersonDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<PersonDocument,Long> {
}
