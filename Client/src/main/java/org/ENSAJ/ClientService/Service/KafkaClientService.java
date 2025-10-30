package org.ENSAJ.ClientService.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class KafkaClientService {
    private final KafkaTemplate<String,String> kafkaTemplate;
    private final ObjectMapper mapper = new ObjectMapper();
    // correlationId -> future of raw JSON response
    private final Map<String, CompletableFuture<String>> pending = new ConcurrentHashMap<>();

    public KafkaClientService(KafkaTemplate<String,String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public CompletableFuture<String> requestVoitures(Long clientId) throws Exception {
        String correlationId = UUID.randomUUID().toString();
        CompletableFuture<String> fut = new CompletableFuture<>();
        pending.put(correlationId, fut);
        var payload = mapper.createObjectNode();
        payload.put("clientId", clientId);
        payload.put("correlationId", correlationId);
        kafkaTemplate.send("voiture-requests", correlationId, mapper.writeValueAsString(payload));
        return fut;
    }

    // called by listener when response arrives
    public void completeResponse(String correlationId, String responseJson) {
        var fut = pending.remove(correlationId);
        if (fut != null) fut.complete(responseJson);
    }
}