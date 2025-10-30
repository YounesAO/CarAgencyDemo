package org.ensaj.voiture.Kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.ensaj.voiture.Entity.Voiture;
import org.ensaj.voiture.Repository.VoitureRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VoitureKafkaHandler {
    private final VoitureRepository repo;
    private final KafkaTemplate<String,String> kafkaTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    public VoitureKafkaHandler(VoitureRepository repo, KafkaTemplate<String,String> kafkaTemplate) {
        this.repo = repo;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "voiture-requests", groupId = "voiture-request-group")
    public void onRequest(String msg) throws Exception {
        var node = mapper.readTree(msg);
        Long clientId = node.get("clientId").asLong();
        String correlationId = node.get("correlationId").asText();

        List<Voiture> voitures = repo.findByIdClient(clientId);
        ObjectNode resp = mapper.createObjectNode();
        resp.put("correlationId", correlationId);
        resp.set("voitures", mapper.valueToTree(voitures));
        kafkaTemplate.send("voiture-responses", correlationId, mapper.writeValueAsString(resp));
    }
}