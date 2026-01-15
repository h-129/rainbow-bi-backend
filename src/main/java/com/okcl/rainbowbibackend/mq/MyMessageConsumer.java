package com.okcl.rainbowbibackend.mq;

import jakarta.annotation.Resource;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class MyMessageConsumer {
    @Resource
    private RabbitTemplate rabbitTemplate;
}
