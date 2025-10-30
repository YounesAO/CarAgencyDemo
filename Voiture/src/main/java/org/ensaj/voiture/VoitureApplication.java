package org.ensaj.voiture;

import org.ensaj.voiture.Entity.Client;
import org.ensaj.voiture.Entity.Voiture;
import org.ensaj.voiture.Repository.VoitureRepository;
import org.ensaj.voiture.Service.ClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication
public class VoitureApplication {

	public static void main(String[] args) {
		SpringApplication.run(VoitureApplication.class, args);
	}



	@Bean
	CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository, ClientService clientService) {
		return args -> {
			Client cl = clientService.clientById(2L);
			System.out.println("*************************");
			System.out.println("ID est " + cl.getId());
			System.out.println("nom est " + cl.getName());
			System.out.println("*************************");

			voitureRepository.save(new Voiture(Long.parseLong("1"), "A 25 333", "Toyota", "Corolla", 1L, null));
			voitureRepository.save(new Voiture(Long.parseLong("2"), "B 6 3456", "Renault", "Megane", 1L, null));
			voitureRepository.save(new Voiture(Long.parseLong("3"), "A 55 4444", "Peugeot", "301", 2L, null));
		};
	}
}
