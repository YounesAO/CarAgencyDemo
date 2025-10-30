package org.ensaj.voiture.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Voiture {
    @Id
    @GeneratedValue
    private Long Id;
    private String matricule;
    private String marque;
    private String modele;
    @Column(name = "id_client")
    private Long idClient;
    @Transient
    private Client client;
}