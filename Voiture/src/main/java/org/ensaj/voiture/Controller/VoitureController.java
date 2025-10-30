package org.ensaj.voiture.Controller;

import org.ensaj.voiture.Entity.Voiture;
import org.ensaj.voiture.Service.ClientService;
import org.ensaj.voiture.Repository.VoitureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class VoitureController {

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private ClientService clientService;
    @GetMapping("/voiture")
    public List<Voiture> getAllVoitures() {
        List<Voiture> voitures = new ArrayList<Voiture>();
        voitureRepository.findAll().forEach(voiture -> voitures.add(voiture));
        for (Voiture voiture : voitures) {
            voiture.setClient(clientService.clientById(voiture.getIdClient()));
        }
        return voitures;
    }
    @GetMapping("/voitures/clients/{clientId}")
    public List<Voiture> findByClient(@PathVariable("clientId") Long clientId) {
        return voitureRepository.findByIdClient(clientId);
    }
}
