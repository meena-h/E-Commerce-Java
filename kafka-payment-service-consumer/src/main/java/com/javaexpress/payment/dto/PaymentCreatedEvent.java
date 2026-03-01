package com.javaexpress.payment.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PaymentCreatedEvent implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Long orderId;
	private Long userId;
	private BigDecimal amount;
	private String status;
	private Long paymentId;
}
