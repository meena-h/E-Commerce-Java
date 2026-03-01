package com.javaexpress.listener;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.JoinWindows;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.StreamJoined;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.support.serializer.JsonSerde;
import org.springframework.stereotype.Component;

import com.javaexpress.dto.OrderCreatedEvent;
import com.javaexpress.dto.OrderPaymentSummary;
import com.javaexpress.dto.PaymentCreatedEvent;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class SalesAnalyticsStream {

    @Bean
    public KStream<String, OrderCreatedEvent> kStream(StreamsBuilder builder) {

        JsonSerde<OrderCreatedEvent> orderSerde = new JsonSerde<>(OrderCreatedEvent.class);
        JsonSerde<PaymentCreatedEvent> paymentSerde = new JsonSerde<>(PaymentCreatedEvent.class);
        JsonSerde<OrderPaymentSummary> summarySerde = new JsonSerde<>(OrderPaymentSummary.class);
        
     // Configure serdes to ignore header-based class resolution and set trusted packages locally
        Map<String, Object> serdeProps = new HashMap<>();
        serdeProps.put("spring.json.use.type.headers", false); // force serde to use the provided Class<T>
        serdeProps.put("spring.json.trusted.packages", "com.javaexpress.dto,com.javaexpress.payment.dto");
        orderSerde.configure(serdeProps, false);
        paymentSerde.configure(serdeProps, false);
        summarySerde.configure(serdeProps, false);

        // Consume order events
        KStream<String, OrderCreatedEvent> orderStream =
                builder.stream("order-events", Consumed.with(Serdes.String(), orderSerde));

        // Consume payment events
        KStream<String, PaymentCreatedEvent> paymentStream =
                builder.stream("payment-events", Consumed.with(Serdes.String(), paymentSerde));

        // Join both streams using orderId (key)
        KStream<String, OrderPaymentSummary> joinedStream = orderStream.join(
                paymentStream,
                (order, payment) -> {
                    log.info("Joining Order {} with Payment {}", order.getOrderId(), payment.getPaymentId());
                    return new OrderPaymentSummary(
                            order.getOrderId(),
                            order.getUserId(),
                            order.getAmount(),
                            payment.getStatus(),
                            payment.getPaymentId()
                    );
                },
                JoinWindows.ofTimeDifferenceWithNoGrace(Duration.ofMinutes(5)),
                StreamJoined.with(Serdes.String(), orderSerde, paymentSerde)
        );

        // Write the joined results to a new topic
        joinedStream.peek((key, value) -> log.info("Publishing joined event: {}", value))
                    .to("order-payment-summary-topic");

        return orderStream;
    }
}
