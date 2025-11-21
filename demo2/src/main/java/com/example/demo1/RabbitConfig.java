package com.example.demo1;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_NAME = "demo.exchange";
    public static final String QUEUE_A = "demo.queue.a";
    public static final String QUEUE_B = "demo.queue.b";
    public static final String ROUTING_KEY_A = "demo.a";
    public static final String ROUTING_KEY_B = "demo.b";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue queueA() {
        return new Queue(QUEUE_A, true);
    }

    @Bean
    public Queue queueB() {
        return new Queue(QUEUE_B, true);
    }

    @Bean
    public Binding bindingA(Queue queueA, TopicExchange exchange) {
        return BindingBuilder.bind(queueA).to(exchange).with(ROUTING_KEY_A);
    }

    @Bean
    public Binding bindingB(Queue queueB, TopicExchange exchange) {
        return BindingBuilder.bind(queueB).to(exchange).with(ROUTING_KEY_B);
    }
}
