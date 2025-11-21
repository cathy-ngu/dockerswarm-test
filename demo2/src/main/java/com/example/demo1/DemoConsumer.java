package com.example.demo1;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import static com.example.demo1.RabbitConfig.QUEUE_A;

@Service
public class DemoConsumer {

    @RabbitListener(queues = QUEUE_A)
    public void receiveMessage(String msg) {
        System.out.println("[service-b] Reçu : " + msg);
    }
}
