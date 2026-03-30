package com.project217.courzy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@CrossOrigin(origins = "*")
public class ChefController {

    @Autowired
    private ChefRepository chefRepo;

         @PostMapping("/addchef")
    public Chef addChef(@RequestBody Chef chef) {
        return chefRepo.save(chef);
    }

 @PostMapping("/loginchef")
public ResponseEntity<?> loginchef(@RequestBody Chef chef) {
    Chef e = chefRepo.findChefByEmailAndPassword(
        chef.getEmail(),
        chef.getPassword()
    );


    if (e != null) {
        return ResponseEntity.ok(e); 
    } else {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email ou mot de passe incorrect");
    }
}
}