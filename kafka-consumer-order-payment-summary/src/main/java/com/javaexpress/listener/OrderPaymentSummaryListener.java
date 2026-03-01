package com.javaexpress.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.javaexpress.dto.OrderPaymentSummary;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class OrderPaymentSummaryListener {
	
	@KafkaListener(topics = "order-payment-summary-topic", groupId = "order-summary-consumer-group")
    public void consume(OrderPaymentSummary summary) {
        System.out.println("Received joined event: " + summary);
        // Example: store in DB, call API, or update analytics
    }
}
