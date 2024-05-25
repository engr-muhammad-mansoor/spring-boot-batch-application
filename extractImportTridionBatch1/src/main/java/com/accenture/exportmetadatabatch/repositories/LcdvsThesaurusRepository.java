package com.accenture.exportmetadatabatch.repositories;


import com.accenture.exportmetadatabatch.entities.LcdvsThesaurus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LcdvsThesaurusRepository extends JpaRepository<LcdvsThesaurus, Long> {}