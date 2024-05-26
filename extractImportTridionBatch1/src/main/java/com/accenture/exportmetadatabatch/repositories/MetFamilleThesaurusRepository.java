package com.accenture.exportmetadatabatch.repositories;

import com.accenture.exportmetadatabatch.entities.MetFamilleThesaurus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MetFamilleThesaurusRepository extends JpaRepository<MetFamilleThesaurus, Long> {

    List<MetFamilleThesaurus> findByFamilleId(Long familleId);

    List<MetFamilleThesaurus> findByLanguageId(Long languageId);

    List<MetFamilleThesaurus> findByDescription(String description);
}
