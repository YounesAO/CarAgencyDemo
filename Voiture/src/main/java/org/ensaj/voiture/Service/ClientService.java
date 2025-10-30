package org.ensaj.voiture.Service;


import org.ensaj.voiture.Entity.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="service-liste-clients")
public interface ClientService{
    @GetMapping(path = "/client/{id}")
    public Client clientById(@PathVariable("id") Long id);
}