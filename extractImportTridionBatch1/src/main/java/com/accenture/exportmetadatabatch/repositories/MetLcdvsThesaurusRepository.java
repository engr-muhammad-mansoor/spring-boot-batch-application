package com.accenture.exportmetadatabatch.repositories;

import com.accenture.exportmetadatabatch.entities.MetLcdvsThesaurus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MetLcdvsThesaurusRepository extends JpaRepository<MetLcdvsThesaurus, Integer> {

    List<MetLcdvsThesaurus> findByLanguagesId(Long languagesId);

    List<MetLcdvsThesaurus> findByLcdvsId(Long lcdvsId);

    List<MetLcdvsThesaurus> findByDescription(String description);
}
