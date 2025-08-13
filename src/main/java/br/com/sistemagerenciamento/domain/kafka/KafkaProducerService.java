package br.com.sistemagerenciamento.domain.kafka;

import br.com.sistemagerenciamento.domain.dto.PedidoDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviarPedidoCriado(PedidoDto pedido) {
        String topico = "pedido.criado";
        String mensagem = pedidoToJson(pedido);

        kafkaTemplate.send(topico, mensagem);
    }

    private String pedidoToJson(PedidoDto pedido) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(pedido);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erro ao serializar pedido", e);
        }
    }
}
