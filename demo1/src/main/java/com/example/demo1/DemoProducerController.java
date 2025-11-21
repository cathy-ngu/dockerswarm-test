package com.example.demo1;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.*;

import static com.example.demo1.RabbitConfig.EXCHANGE_NAME;
import static com.example.demo1.RabbitConfig.ROUTING_KEY_A;

@RestController
@RequestMapping("/demo")
public class DemoProducerController {

    private final RabbitTemplate rabbitTemplate;

    public DemoProducerController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam String msg) {
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, ROUTING_KEY_A, msg);
        return "Message sent: " + msg;
    }
}

