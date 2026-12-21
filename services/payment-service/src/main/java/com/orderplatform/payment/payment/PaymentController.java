package com.orderplatform.payment.payment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/payments")
public class PaymentController {
private final PaymentService paymentService;

public PaymentController(PaymentService paymentService) {
	this.paymentService = paymentService;
}
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public Payment processPayment(@Valid @RequestBody PaymentRequestDTO request) {
    return paymentService.processPayment(
            request.getOrderId(),
            request.getAmount()
    );
}
@GetMapping("/{paymentId}")
public Payment getPaymentById(@PathVariable String paymentId) {
    return paymentService.getPaymentById(paymentId);
}
@PutMapping("/{paymentId}/status")
public Payment updatePaymentStatus(
        @PathVariable String paymentId,
        @RequestParam PaymentStatus status) {

    return paymentService.updatePaymentStatus(paymentId, status);
}
}
