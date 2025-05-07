package com.nozomi.system_api.service;


import com.nozomi.system_api.dto.request.RequestPaymentDTO;

import java.util.Map;

public interface PaymentService {

    String initiatePayment(RequestPaymentDTO requestPaymentDTO);
    boolean handlePaymentCallback(Map<String, String> payload);

}
