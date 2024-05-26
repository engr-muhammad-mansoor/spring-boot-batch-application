package com.accenture.exportmetadatabatch.repositories;

import com.accenture.exportmetadatabatch.entities.MetLanguages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MetLanguagesRepository extends JpaRepository<MetLanguages, Integer> {

    List<MetLanguages> findByCode(String code);

    List<MetLanguages> findByDescription(String description);

    List<MetLanguages> findByLangue(String langue);
}
