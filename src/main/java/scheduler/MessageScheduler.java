package scheduler;

import lombok.RequiredArgsConstructor;
import org.example.projecta.dto.OrderMessage;
import org.example.projecta.producer.producer.MessageProducer;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MessageScheduler {

    private final MessageProducer producer;

    @Scheduled(fixedRate = 15000)
    public void sendMessage() {
        OrderMessage msg = new OrderMessage(
                UUID.randomUUID().toString(),
                "Laptop",
                3
        );
        producer.send(msg);
    }
}
