package org.example.rabbitdemo.core;

import lombok.extern.log4j.Log4j2;
import org.example.rabbitdemo.config.RabbitConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class Consumers {

    @RabbitListener(queues = RabbitConfig.Q_INVOICE)
    public void invoice(String body) { log.info("[Q_INVOICE] {}", body); }

    @RabbitListener(queues = RabbitConfig.Q_ORDER_US)
    public void orderUS(String body) { log.info("[Q_ORDER_US] {}", body); }

    @RabbitListener(queues = RabbitConfig.Q_ORDER_CREATED)
    public void orderCreated(String body) { log.info("[Q_ORDER_CREATED] {}", body); }

    @RabbitListener(queues = RabbitConfig.Q_BC_A)
    public void bcA(String body) { log.info("[Q_BROADCAST_A] {}", body); }

    @RabbitListener(queues = RabbitConfig.Q_BC_B)
    public void bcB(String body) { log.info("[Q_BROADCAST_B] {}", body); }

    @RabbitListener(queues = RabbitConfig.Q_REPORT_JSON)
    public void reportJson(String body) { log.info("[Q_REPORT_JSON] {}", body); }

    @RabbitListener(queues = RabbitConfig.Q_ANY_XML)
    public void anyXml(String body) { log.info("[Q_ANY_XML] {}", body); }
}