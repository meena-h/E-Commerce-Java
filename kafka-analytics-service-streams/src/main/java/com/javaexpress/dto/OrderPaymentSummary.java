package com.javaexpress.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderPaymentSummary {

	private Long orderId;
    private Long userId;
    private BigDecimal amount;
	private String status;
	private Long paymentId;
}
