package com.accenture.exportmetadatabatch.repositories;


import com.accenture.exportmetadatabatch.entities.Famille;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FamilleRepository extends JpaRepository<Famille, Long> {

    @Query("SELECT f.id, f.code, ft.description " +
            "FROM Famille f " +
            "JOIN FamilleThesaurus ft ON f.id = ft.fkFamilleId " +
            "JOIN Lingual l ON ft.fkLingualId = l.id " +
            "WHERE l.code = 'it_GB'")
    List<Famille> findAllFamilles();

}