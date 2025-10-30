package org.ENSAJ.ClientService.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaResponseListener {
    private final KafkaClientService clientService;
    private final ObjectMapper mapper = new ObjectMapper();
    public KafkaResponseListener(KafkaClientService clientService) { this.clientService = clientService; }

    @KafkaListener(topics = "voiture-responses", groupId = "client-response-group")
    public void onResponse(String msg) throws Exception {
        JsonNode node = mapper.readTree(msg);
        String correlationId = node.get("correlationId").asText();
        clientService.completeResponse(correlationId, msg);
    }
}