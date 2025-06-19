package com.nozomi.system_api.service;


import com.nozomi.system_api.dto.request.RequestInstallmentPaymentDTO;
import com.nozomi.system_api.dto.request.RequestPaymentDTO;
import com.nozomi.system_api.dto.response.converters.MonthlyRevenue;
import com.nozomi.system_api.dto.response.converters.YearlyRevenue;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface PaymentService {

    String initiatePayment(RequestPaymentDTO requestPaymentDTO);
    void initiatePaymentWithSlip(MultipartFile file, RequestPaymentDTO requestPaymentDTO);
    String initiateInstallmentPayment(RequestInstallmentPaymentDTO requestInstallmentPaymentDTO);
    boolean handlePaymentCallback(Map<String, String> payload);
    boolean handlePaymentSlipData(String paymentId);
}
