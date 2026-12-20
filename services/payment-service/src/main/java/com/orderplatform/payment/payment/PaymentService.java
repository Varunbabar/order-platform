package com.orderplatform.payment.payment;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentService {

	private final PaymentRepository paymentRepository;
	
	public PaymentService(PaymentRepository paymentRepository) {
		this.paymentRepository = paymentRepository;
		
	}
	public Payment processPayment(String orderId, BigDecimal amount) {

	    Payment payment = new Payment();

	    payment.setOrderId(orderId);
	    payment.setAmount(amount);
	    payment.setStatus(PaymentStatus.PENDING);

	    return paymentRepository.save(payment);
	}
}
