package com.accenture.exportmetadatabatch.repositories;

import com.accenture.exportmetadatabatch.entities.MetLcdvs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MetLcdvsRepository extends JpaRepository<MetLcdvs, Integer> {

    List<MetLcdvs> findByCode(Long code);

    List<MetLcdvs> findByPhrase(String phrase);

    List<MetLcdvs> findByPhaseMarketing(String phaseMarketing);

    List<MetLcdvs> findByFamilleId(Long familleId);

    List<MetLcdvs> findByDateActivation(String dateActivation);

    List<Object[]> findAllByFamilleId(Long familleId);

}
