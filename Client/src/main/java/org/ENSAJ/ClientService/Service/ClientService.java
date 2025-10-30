package org.ENSAJ.ClientService.Service;

import org.ENSAJ.ClientService.Model.Client;
import org.ENSAJ.ClientService.Repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {
    @Autowired
    ClientRepository clientRepository;
    public List<Client> retournerListClients() {
        return clientRepository.findAll();
    }
    public Client retournerClientById(Long id) throws Exception {
        return clientRepository.findById(id).orElseThrow(()-> (new Exception("Client n'existe pas")));
    }
    public Client enregistrerClient(Client client)  {
        return clientRepository.save(client);
    }
    public ResponseEntity<Client> modifierClient(Long id, Client client) throws Exception {
        Client c1 = clientRepository.findById(id).orElseThrow(()-> (new Exception("Client n'existe pas")));
        c1.setName(client.getName());
        c1.setAge(client.getAge());
        clientRepository.save(c1);
        return ResponseEntity.ok(c1);
    }
    public void supprimerClient(Long id) throws Exception {
        clientRepository.deleteById(id);
    }
}
