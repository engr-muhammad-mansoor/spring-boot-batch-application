package com.accenture.exportmetadatabatch.repositories;

import com.accenture.exportmetadatabatch.entities.MetFamille;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface MetFamilleRepository extends JpaRepository<MetFamille, Long> {

    List<MetFamille> findByPhrase(String phrase);

    List<MetFamille> findByDateLancement(Date dateLancement);

    List<MetFamille> findByCode(String code);

    @Query("SELECT f.code, ft.description " +
            "FROM MetFamille f " +
            "JOIN MetFamilleThesaurus ft ON f.id = ft.familleId " +
            "JOIN MetLanguages l ON ft.languageId = l.id " +
            "WHERE l.code = :languageCode")
    List<Object[]> findFamilleCodeAndDescriptionByLanguageCode(@Param("languageCode") String languageCode);

    @Query("SELECT f.code, lcdvs.code, lt.description " +
            "FROM MetFamille f " +
            "JOIN MetLcdvs lcdvs ON lcdvs.familleId = f.id " +
            "JOIN MetLcdvsThesaurus lt ON lt.lcdvsId = lcdvs.id " +
            "JOIN MetLanguages l ON lt.languagesId = l.id " +
            "WHERE l.code = :languageCode AND f.code = 'f.id'")
    List<Object[]> findFamilleAndLcdvsCodeAndDescriptionByLanguageCode(@Param("languageCode") String languageCode);

}