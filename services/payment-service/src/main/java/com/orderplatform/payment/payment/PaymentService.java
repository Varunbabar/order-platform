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
	public Payment getPaymentById(String paymentId) {
	    return paymentRepository.findById(paymentId)
	            .orElseThrow(() ->
	                    new PaymentNotFoundException("Payment not found"));
	}	
	public Payment updatePaymentStatus(String paymentId, PaymentStatus status) {
	    Payment payment = getPaymentById(paymentId);

	    if (payment.getStatus() != PaymentStatus.PENDING) {
	        throw new IllegalStateException(
	                "Only pending payments can be updated");
	    }

	    if (status == PaymentStatus.PENDING) {
	        throw new IllegalArgumentException(
	                "Payment status must be SUCCESS or FAILED");
	    }

	    payment.setStatus(status);
	    return paymentRepository.save(payment);
	}

}
