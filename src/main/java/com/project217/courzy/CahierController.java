package com.project217.courzy;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CahierController {

    @Autowired
    private CahierRepository cahierRepository;

    @PostMapping("/addcahier")
    public CahierDeTexte addCahier(@RequestBody CahierDeTexte cahier){
        return cahierRepository.save(cahier);
    }

    @GetMapping("/cahiers")
    public List<CahierDeTexte> getAllCahiers() {
        return cahierRepository.findAll();
    }
}