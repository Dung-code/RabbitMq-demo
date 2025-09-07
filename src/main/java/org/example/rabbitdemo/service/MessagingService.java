package org.example.rabbitdemo.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.rabbitdemo.config.RabbitConfig;
import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessagingService implements RabbitTemplate.ReturnsCallback, RabbitTemplate.ConfirmCallback {

    private final RabbitTemplate rabbit;

    @jakarta.annotation.PostConstruct
    void initCallbacks() {
        rabbit.setReturnsCallback(this);
        rabbit.setConfirmCallback(this);
        rabbit.setMandatory(true); // để server "return" nếu message mồ côi
    }

    // ----- Direct -----
    public void sendDirect(String routingKey, Object payload) {
        rabbit.convertAndSend(RabbitConfig.DIRECT_EX, routingKey, payload,
                new CorrelationData("direct-" + System.currentTimeMillis()));
    }

    // ----- Topic -----
    public void sendTopic(String routingKey, Object payload) {
        rabbit.convertAndSend(RabbitConfig.TOPIC_EX, routingKey, payload,
                new CorrelationData("topic-" + System.currentTimeMillis()));
    }

    // ----- Fanout -----
    public void sendFanout(Object payload) {
        rabbit.convertAndSend(RabbitConfig.FANOUT_EX, "", payload,
                new CorrelationData("fanout-" + System.currentTimeMillis()));
    }

    // ----- Headers -----
    public void sendHeaders(Map<String,Object> headers, Object payload) {
        rabbit.convertAndSend(RabbitConfig.HEADERS_EX, "", payload, m -> {
            headers.forEach((k,v) -> m.getMessageProperties().setHeader(k, v));
            return m;
        }, new CorrelationData("headers-" + System.currentTimeMillis()));
    }



    @Override
    public void confirm(CorrelationData cd, boolean ack, String cause) {
        log.info("PUBLISH CONFIRM id={} ack={} cause={}", cd != null ? cd.getId() : "null", ack, cause);
    }

    @Override
    public void returnedMessage(ReturnedMessage returnedMessage) {

    }
}
