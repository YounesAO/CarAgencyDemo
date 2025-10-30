package org.ENSAJ.ClientService.Controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.ENSAJ.ClientService.Model.Client;
import org.ENSAJ.ClientService.Model.Voiture;
import org.ENSAJ.ClientService.Repository.ClientRepository;
import org.ENSAJ.ClientService.Service.ClientService;
import org.ENSAJ.ClientService.Service.KafkaClientService;
import org.ENSAJ.ClientService.Service.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
public class ClientController {
    @Autowired
    ClientRepository clientRepository;

    @Autowired
    VoitureService  voitureService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private KafkaClientService kafkaClientService;

    @GetMapping("/clients")

    public List<Client> getClients() {
        return clientService.retournerListClients();
    }
    @GetMapping("/client/{id}")
    public Client rechercheClients(@PathVariable Long id) throws Exception {
        return clientService.retournerClientById(id);
    }

    @GetMapping("/client/{id}/voitures")
    public List<Voiture> getVoitures(@PathVariable Long id) throws Exception {
        List<Voiture> voitures = new ArrayList<>();
        voitureService.findByClient(id).forEach(voiture -> voitures.add(voiture));
        return voitures;
    }

    @PostMapping("/client")
    public Client enregistreClient( @RequestBody Client client) throws Exception {
        return clientService.enregistrerClient(client);
    }
    @PutMapping("/client/{id}")
    public ResponseEntity<Client> modifierClient(@PathVariable Long id, @RequestBody Client client) throws Exception {
        return clientService.modifierClient(id,client);
    }
    @DeleteMapping("/client/{id}")
    public void supprimerClient(@PathVariable Long id) throws Exception {
        clientService.supprimerClient(id);
    }

    @GetMapping("/client/{id}/voituresKafka")
    public ResponseEntity<?> getVoituresKafka(@PathVariable Long id) throws Exception {
        CompletableFuture<String> raw = kafkaClientService.requestVoitures(id);
        String respJson = raw.get();
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(respJson);
        return ResponseEntity.ok(json);
    }

}

