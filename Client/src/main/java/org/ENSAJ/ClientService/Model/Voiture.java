package org.ENSAJ.ClientService.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voiture {
    private Long Id;
    private String matricule;
    private String marque;
    private String modele;
    private Long id_client;


}
