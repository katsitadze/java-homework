package org.example.projecta.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitConfig {

    public static final String QUEUE = "order_queue";

    @Bean
    public Queue queue() {
        return new Queue(QUEUE);
    }
}
