package org.ENSAJ.ClientService.Service;


import org.ENSAJ.ClientService.Model.Voiture;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "voiture", path = "/voitures")
public interface VoitureService {
    @GetMapping("/clients/{clientId}")
    List<Voiture> findByClient(@PathVariable("clientId") Long clientId);
}