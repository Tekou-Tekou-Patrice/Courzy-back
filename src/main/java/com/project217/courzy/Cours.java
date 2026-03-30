package com.project217.courzy;

import jakarta.persistence.*;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nomcours") 
    private String nomcours;
    
    private String salle;
    private String niveau;
    private String groupe;

    @Column(name = "jour_de_la_semaine") 
    private String jourDeLaSemaine;

    private LocalTime heureDebut;
    private LocalTime heureFin;

@ManyToOne
@JoinColumn(name = "enseignant_id")
@JsonBackReference 
private Enseignant enseignant;
    
    public Cours() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomcours() { return nomcours; }
    public void setNomcours(String nomcours) { this.nomcours = nomcours; }
    public String getSalle() { return salle; }
    public void setSalle(String salle) { this.salle = salle; }
    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }
    public String getGroupe() { return groupe; }
    public void setGroupe(String groupe) { this.groupe = groupe; }
    public String getJourDeLaSemaine() { return jourDeLaSemaine; }
    public void setJourDeLaSemaine(String jourDeLaSemaine) { this.jourDeLaSemaine = jourDeLaSemaine; }
    public LocalTime getHeureDebut() { return heureDebut; }
    public void setHeureDebut(LocalTime heureDebut) { this.heureDebut = heureDebut; }
    public LocalTime getHeureFin() { return heureFin; }
    public void setHeureFin(LocalTime heureFin) { this.heureFin = heureFin; }
    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }
}