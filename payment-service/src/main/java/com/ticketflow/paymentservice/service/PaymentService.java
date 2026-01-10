package com.ticketflow.paymentservice.service;

import com.ticketflow.paymentservice.dto.request.CreatePaymentRequest;
import com.ticketflow.paymentservice.dto.response.PaymentResponse;
import com.ticketflow.paymentservice.model.PaymentStatus;

import java.util.List;

public interface PaymentService {
    
    PaymentResponse createPayment(CreatePaymentRequest request);
    
    PaymentResponse getPaymentById(Long id);
    
    PaymentResponse getPaymentByTicketId(Long ticketId);
    
    PaymentResponse getPaymentByTransactionId(String transactionId);
    
    List<PaymentResponse> getAllPayments();
    
    List<PaymentResponse> getPaymentsByUserId(Long userId);
    
    List<PaymentResponse> getPaymentsByStatus(PaymentStatus status);
    
    PaymentResponse processPayment(Long paymentId);
    
    PaymentResponse refundPayment(Long paymentId);
    
    void deletePayment(Long id);
}
