package org.example.rebbitdemo.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class RabbitConfig {

    // ----- Direct -----
    public static final String DIRECT_EX = "ex.direct.demo";
    public static final String Q_INVOICE = "q.invoice";
    public static final String RK_INVOICE_PAID = "invoice.paid";
    public static final String RK_INVOICE_FAILED = "invoice.failed";

    @Bean DirectExchange directExchange() { return new DirectExchange(DIRECT_EX, true, false); }
    @Bean Queue qInvoice() { return QueueBuilder.durable(Q_INVOICE).build(); }
    @Bean Binding bDirectPaid() {
        return BindingBuilder.bind(qInvoice()).to(directExchange()).with(RK_INVOICE_PAID);
    }

    // ----- Topic -----
    public static final String TOPIC_EX = "ex.topic.demo";
    public static final String Q_ORDER_US = "q.order.us";
    public static final String Q_ORDER_CREATED = "q.order.created";

    @Bean TopicExchange topicExchange() { return new TopicExchange(TOPIC_EX, true, false); }
    @Bean Queue qOrderUS() { return QueueBuilder.durable(Q_ORDER_US).build(); }
    @Bean Queue qOrderCreated() { return QueueBuilder.durable(Q_ORDER_CREATED).build(); }

    @Bean Binding bTopicUS() {
        // nhận order.*.us
        return BindingBuilder.bind(qOrderUS()).to(topicExchange()).with("order.*.us");
    }
    @Bean Binding bTopicCreated() {
        // nhận order.created.*
        return BindingBuilder.bind(qOrderCreated()).to(topicExchange()).with("order.created.*");
    }

    // ----- Fanout -----
    public static final String FANOUT_EX = "ex.fanout.demo";
    public static final String Q_BC_A = "q.broadcast.A";
    public static final String Q_BC_B = "q.broadcast.B";

    @Bean FanoutExchange fanoutExchange() { return new FanoutExchange(FANOUT_EX, true, false); }
    @Bean Queue qBroadcastA() { return QueueBuilder.durable(Q_BC_A).build(); }
    @Bean Queue qBroadcastB() { return QueueBuilder.durable(Q_BC_B).build(); }

    @Bean Binding bFanoutA() { return BindingBuilder.bind(qBroadcastA()).to(fanoutExchange()); }
    @Bean Binding bFanoutB() { return BindingBuilder.bind(qBroadcastB()).to(fanoutExchange()); }

    // ----- Headers -----
    public static final String HEADERS_EX = "ex.headers.demo";
    public static final String Q_REPORT_JSON = "q.report.json";
    public static final String Q_ANY_XML = "q.any.xml";

    @Bean HeadersExchange headersExchange() { return new HeadersExchange(HEADERS_EX, true, false); }
    @Bean Queue qReportJson() { return QueueBuilder.durable(Q_REPORT_JSON).build(); }
    @Bean Queue qAnyXml() { return QueueBuilder.durable(Q_ANY_XML).build(); }

    @Bean Binding bHeadersReportJson() {
        // x-match=all, format=json AND type=report
        return BindingBuilder.bind(qReportJson())
                .to(headersExchange())
                .whereAll(Map.of("format","json","type","report")).match();
    }
    @Bean Binding bHeadersAnyXml() {
        // x-match=any, format=xml OR type=xml
        return BindingBuilder.bind(qAnyXml())
                .to(headersExchange())
                .whereAny(Map.of("format","xml","type","xml")).match();
    }
}
