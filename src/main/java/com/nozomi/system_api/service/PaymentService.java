package com.nozomi.system_api.service;


import java.util.Map;

public interface PaymentService {

    String initiatePayment(String intakeId, String studentId);
    boolean handlePaymentCallback(Map<String, String> payload);
}
