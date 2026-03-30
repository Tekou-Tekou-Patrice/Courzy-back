package com.project217.courzy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/enseignant")
@CrossOrigin(origins = "*")
public class CoursController {

    @Autowired
    private CoursRepository coursRepository;

    @GetMapping("/{id}/cours-du-jour")
    public ResponseEntity<?> getCoursDuJour(@PathVariable Long id) {
        try {
            String today = LocalDate.now().getDayOfWeek().name();
            
            List<Cours> cours = coursRepository.findByEnseignantIdAndJourDeLaSemaine(id, today);
            return ResponseEntity.ok(cours);
        } catch (Exception e) {
            e.printStackTrace(); 
            return ResponseEntity.status(500).body("Erreur interne du serveur");
        }
    }


    @PostMapping("/addcours")
    public Cours addCours(@Valid @RequestBody Cours cours){
        return  coursRepository.save(cours);
    }

    @GetMapping("/getCours")
    public List<Cours> getCours(){
        return coursRepository.findAll();
    }


@GetMapping("/actuels")
public List<Cours> getCoursActuels() {
    String jourActuel = LocalDate.now().getDayOfWeek().name();
    
    LocalTime heureActuelle = LocalTime.now().withNano(0);
    
    return coursRepository.findCurrentCours(jourActuel, heureActuelle);
}


@PutMapping("/update-time/{id}")
public ResponseEntity<?> updateCoursTime(
    @PathVariable Long id, 
    @RequestBody Cours coursDetails
) {
    return coursRepository.findById(id).map(cours -> {
        cours.setJourDeLaSemaine(coursDetails.getJourDeLaSemaine().toUpperCase());
        cours.setHeureDebut(coursDetails.getHeureDebut());
        cours.setHeureFin(coursDetails.getHeureFin());
        
        Cours updated = coursRepository.save(cours);
        return ResponseEntity.ok(updated);
    }).orElse(ResponseEntity.notFound().build());
}

}