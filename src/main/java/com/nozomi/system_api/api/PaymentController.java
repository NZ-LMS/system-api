package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.request.RequestInstallmentPaymentDTO;
import com.nozomi.system_api.dto.request.RequestPaymentDTO;
import com.nozomi.system_api.service.PaymentService;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;
    private static final Logger logger = LoggerFactory.getLogger(PaymentController.class);

    @PostMapping(value = "/initiate-payment", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> directToPayHereGatewayServer(
            @RequestBody RequestPaymentDTO dto
    ) {
        String htmlForm = paymentService.initiatePayment(dto); // this returns HTML string
        return ResponseEntity
                .status(HttpStatus.OK)
                .contentType(MediaType.TEXT_HTML)
                .body(htmlForm);
    }

    @PostMapping(value = "/initiate-installment-payment", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> directToPayHereGatewayServerForInstallmentPayment(
            @RequestBody RequestInstallmentPaymentDTO dto
    ) {
        String htmlForm = paymentService.initiateInstallmentPayment(dto); // this returns HTML string
        return ResponseEntity
                .status(HttpStatus.OK)
                .contentType(MediaType.TEXT_HTML)
                .body(htmlForm);
    }


    @PostMapping("/notify")
    public ResponseEntity<StandardResponseDTO> gatewayCallBack(@RequestParam Map<String, String> payload){
        boolean updated = paymentService.handlePaymentCallback(payload);
        return ResponseEntity
                .status(updated ? HttpStatus.OK : HttpStatus.BAD_REQUEST)
                .body(
                        StandardResponseDTO.builder()
                                .code(updated ? 200 : 400)
                                .message(updated ? "Payment processed" : "Invalid order ID or already processed")
                                .data(null)
                                .build()
                );
    }

    @GetMapping("/revenue/monthly")
    public ResponseEntity<StandardResponseDTO> getMonthlyRevenue(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        StandardResponseDTO.builder()
                                .code(200)
                                .message("Monthly revenue calculated")
                                .data(paymentService.calculateMonthlyRevenue())
                                .build()
                );
    }

    @GetMapping("/revenue/yearly")
    public ResponseEntity<StandardResponseDTO> getYearlyRevenue(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        StandardResponseDTO.builder()
                                .code(200)
                                .message("Yearly revenue calculated")
                                .data(paymentService.calculateYearlyRevenue())
                                .build()
                );
    }

    @GetMapping("/revenue/total")
    public ResponseEntity<StandardResponseDTO> getTotalRevenue(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        StandardResponseDTO.builder()
                                .code(200)
                                .message("Total revenue calculated")
                                .data(paymentService.totalRevenue())
                                .build()
                );
    }
}
