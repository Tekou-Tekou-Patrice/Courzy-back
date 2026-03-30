package com.project217.courzy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
@Query(value = "SELECT * FROM cours WHERE enseignant_id = :id AND jour_de_la_semaine = :jour", nativeQuery = true)
    List<Cours> findByEnseignantIdAndJourDeLaSemaine(@Param("id") Long id, @Param("jour") String jour);

    List<Cours> findByEnseignantId(Long enseignantId);

    @Query("SELECT c FROM Cours c WHERE c.enseignant.nom = :nomEnseignant")
    List<Cours> trouverCoursParNomEnseignant(@Param("nomEnseignant") String nomEnseignant);

    @Query("SELECT c FROM Cours c WHERE c.jourDeLaSemaine = :jour AND :heure BETWEEN c.heureDebut AND c.heureFin")
    List<Cours> findCurrentCours(@Param("jour") String jour, @Param("heure") LocalTime heureActuelle);

    
}