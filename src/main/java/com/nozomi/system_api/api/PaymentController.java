package com.nozomi.system_api.api;

import com.nozomi.system_api.service.PaymentService;
import com.nozomi.system_api.service.impl.FileServiceImpl;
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

    @GetMapping(value = "/initiate-payment", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> directToPayHereGatewayServer(
            @RequestParam String intakeId,
            @RequestParam String studentId
    ) {
        String htmlForm = paymentService.initiatePayment(intakeId, studentId); // this returns HTML string
        return ResponseEntity
                .status(HttpStatus.OK)
                .contentType(MediaType.TEXT_HTML)
                .body(htmlForm);
    }


    @PostMapping("/notify")
    public ResponseEntity<StandardResponseDTO> gatewayCallBack(@RequestParam Map<String, String> payload){


        logger.info("Received PayHere callback: {}", payload);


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
}
