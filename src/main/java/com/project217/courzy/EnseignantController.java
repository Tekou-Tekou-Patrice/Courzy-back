package com.project217.courzy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@CrossOrigin(origins = "*")
public class EnseignantController {

    @Autowired
    private EnseignantRepository enseignantRepo;
@PostMapping("/loginenseignant")
public ResponseEntity<?> loginEnseignant(@RequestBody Enseignant enseignant) {
    Enseignant e = enseignantRepo.findByEmailAndPassword(
        enseignant.getEmail(),
        enseignant.getPassword()
    );

    if (e != null) {
        return ResponseEntity.ok(e); 
    } else {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email ou mot de passe incorrect");
    }
}

     @PostMapping("/addenseignant")
    public Enseignant addEnseignant(@RequestBody Enseignant enseignant) {
        return enseignantRepo.save(enseignant);
    }

@GetMapping("/enseignant")
public List<Enseignant> getAll() {
    return enseignantRepo.findAll();
}

    @PutMapping("/updateenseignant")
    public Enseignant updateEnseignant(@RequestBody Enseignant enseignant) {
        return enseignantRepo.save(enseignant);
    }


}
