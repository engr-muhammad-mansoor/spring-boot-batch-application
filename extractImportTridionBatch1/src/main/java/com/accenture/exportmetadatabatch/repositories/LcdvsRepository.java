package com.accenture.exportmetadatabatch.repositories;

import com.accenture.exportmetadatabatch.entities.Lcdvs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LcdvsRepository extends JpaRepository<Lcdvs, Long> {


    @Query("SELECT (f.code, lcdvs.code, lt.description, 2) " +
            "FROM Famille f " +
            "JOIN Lcdvs lcdvs ON lcdvs.familleId = f.id " +
            "JOIN LcdvsThesaurus lt ON lt.fkLcdvsId = lcdvs.id " +
            "JOIN Lingual l ON lt.fkLingualId = l.id " +
            "WHERE l.code = 'en_GB' AND f.code = :familleCode")
    List<Lcdvs> findLcdvsByFamilleCode(@Param("familleCode") String familleCode);

}