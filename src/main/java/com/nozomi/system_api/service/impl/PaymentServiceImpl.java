package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.entity.Intake;
import com.nozomi.system_api.entity.Payment;
import com.nozomi.system_api.entity.Student;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.exception.InternalServerException;
import com.nozomi.system_api.exception.InvalidAccessException;
import com.nozomi.system_api.repository.EnrollmentRepository;
import com.nozomi.system_api.repository.IntakeRepository;
import com.nozomi.system_api.repository.PaymentRepository;
import com.nozomi.system_api.repository.StudentRepository;
import com.nozomi.system_api.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Service;


import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;

import static org.apache.logging.log4j.ThreadContext.isEmpty;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final IntakeRepository integrationRepository;
    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    @Value("${payhere.merchant_id}")
    private String merchantId;

    @Value("${payhere.merchant_secret}")
    private String merchantSecret;

    @Value("${payhere.return_url}")
    private String returnUrl;

    @Value("${payhere.cancel_url}")
    private String cancelUrl;

    @Value("${payhere.notify_url}")
    private String notifyUrl;

    @Value("${payhere.target_url}")
    private String targetUrl;


    @Override
    public String initiatePayment(String intakeId, String studentId) {

        Intake selectedIntake = integrationRepository.findById(intakeId).orElseThrow(() -> new EntryNotFoundException("intakeId not found"));
        Student selectedStudent = studentRepository.findById(studentId).orElseThrow(() -> new EntryNotFoundException("studentId not found"));


        Payment payment = Payment.builder()
                .propertyId(UUID.randomUUID().toString())
                .status("PENDING")
                .amount(selectedIntake.getPrice())
                .student(selectedStudent)
                .intake(selectedIntake)
                .paidAt(Instant.now())
                .build();

        Payment savedPayment = paymentRepository.save(payment);

        DecimalFormat df = new DecimalFormat("0.00");
        String amountFormatted = df.format(selectedIntake.getPrice());

        StringBuilder form = new StringBuilder();
        form
                .append("<html><body>")
                .append("<form id='payhere-form' method='post' action='").append(targetUrl).append("'>")
                .append("<input type='hidden' name='merchant_id' value='").append(merchantId).append("'/>")
                .append("<input type='hidden' name='return_url' value='").append(returnUrl).append("'/>")
                .append("<input type='hidden' name='cancel_url' value='").append(cancelUrl).append("'/>")
                .append("<input type='hidden' name='notify_url' value='").append(notifyUrl).append("'/>")
                .append("<input type='hidden' name='order_id' value='").append(savedPayment.getPropertyId()).append("'/>")
                .append("<input type='hidden' name='items' value='Course Payment'/>")
                .append("<input type='hidden' name='currency' value='LKR'/>")
                .append("<input type='hidden' name='amount' value='").append(amountFormatted).append("'/>")
                .append("<input type='hidden' name='first_name' value='").append(selectedStudent.getFirstName()).append("'/>")
                .append("<input type='hidden' name='last_name' value='").append(selectedStudent.getLastName()).append("'/>")
                .append("<input type='hidden' name='email' value='").append(selectedStudent.getEmail()).append("'/>")
                .append("<input type='hidden' name='phone' value='").append(selectedStudent.getApplicationUser().getPhoneNumber()).append("'/>")
                .append("<input type='hidden' name='address' value='").append(selectedStudent.getAddress()).append("'/>")
                .append("<input type='hidden' name='city' value='").append(selectedStudent.getCity()).append("'/>")
                .append("<input type='hidden' name='country' value='").append(selectedStudent.getCountry()).append("'/>")
                .append("<input type='hidden' name='hash' value='").append(
                        getMd5(merchantId + savedPayment.getPropertyId() + amountFormatted + "LKR" + getMd5(merchantSecret))
                ).append("'/>")
                .append("</form>")
                .append("<script> document.getElementById('payhere-form').submit();</script>")
                .append("</body></html>");

        return form.toString();


//        RestTemplate restTemplate = new RestTemplate();
//
//        Map<String,Object> requestBody = new HashMap<>();
//        requestBody.put("merchant_id",merchantId);
//        requestBody.put("return_url",returnUrl);
//        requestBody.put("cancel_url",cancelUrl);
//        requestBody.put("notify_url",notifyUrl);
//        requestBody.put("first_name",selectedStudent.getFirstName());
//        requestBody.put("last_name", selectedStudent.getLastName());
//        requestBody.put("email", selectedStudent.getEmail());
//        requestBody.put("phone", selectedStudent.getApplicationUser().getPhoneNumber());
//        requestBody.put("address", selectedStudent.getAddress());
//        requestBody.put("city", selectedStudent.getCity());
//        requestBody.put("country", selectedStudent.getCountry());
//        requestBody.put("order_id", savedPayment.getPropertyId());
//        requestBody.put("items",1);
//        requestBody.put("currency","LKR");
//        requestBody.put("amount",selectedIntake.getPrice());
//        requestBody.put("hash",getMd5(merchantId +  savedPayment.getPropertyId() + amountFormatted + "LKR" + getMd5(merchantSecret)));
//
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
//
//        ResponseEntity<String> response = restTemplate.postForEntity(targetUrl, request, String.class);


        // 3. Return necessary PayHere client-side info (to be used in Angular front-end)
//        return ResponsePayHereInitiate.builder()
//                .merchantId("YOUR_MERCHANT_ID")
//                .notifyUrl("https://your-backend/api/v1/payment/callback")
//                .returnUrl("https://your-frontend/success")
//                .cancelUrl("https://your-frontend/cancel")
//                .orderId(payment.getPropertyId())
//                .amount(paymentDTO.getAmount())
//                .firstName(paymentDTO.getFirstName())
//                .lastName(paymentDTO.getLastName())
//                .email(paymentDTO.getEmail())
//                .phone(paymentDTO.getPhone())
//                .build();
    }

    @Override
    public boolean handlePaymentCallback(Map<String, String> payload) {

        String orderId = payload.get("order_id");
        String statusCode = payload.get("status_code");
        String paidAmount = payload.get("payhere_amount");
        String payhereRefId = payload.get("payment_id");
        String receivedHash = payload.get("md5sig");

        String merchantId = payload.get("merchant_id");
        String currency = payload.get("payhere_currency");

        String localHash = getMd5(merchantId + orderId + paidAmount + currency + statusCode + getMd5(merchantSecret));


        if (!localHash.equals(receivedHash)) throw new InvalidAccessException("Invalid signature");

        Optional<Payment> selectedPayment = paymentRepository.findById(orderId);

        if (selectedPayment.isEmpty()) return false;

        if (!"PENDING".equals(selectedPayment.get().getStatus())) return false;

        switch (statusCode){
            case "2" :
                selectedPayment.get().setStatus("SUCCESS");
                selectedPayment.get().setPayHerePaymentId(payhereRefId);
                break;

            case "0" :
                selectedPayment.get().setStatus("PENDING");
                break;

            case "-1" :
                selectedPayment.get().setStatus("CANCELLED");
                break;

            case "-2" :
                selectedPayment.get().setStatus("FAILED");
                break;

            case "-3" :
                selectedPayment.get().setStatus("CHARGED_BACK");
                break;
        }


        Payment updatedPayment = paymentRepository.save(selectedPayment.get());

        if (updatedPayment.getStatus().equals("SUCCESS")) {
            System.out.println("Course enrolled successfully");

            return true;
        }

        return false;
    }

    private static String getMd5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes());
            BigInteger no = new BigInteger(1, messageDigest);
            String hashtext = no.toString(16);
            while (hashtext.length() < 32) {
                hashtext = "0" + hashtext;
            }
            return hashtext.toUpperCase();
        }
        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
//Mzg5MzExNjQ1MTIzOTkxOTEwNTkxODg3MzIyMjUwMjIyMTA3Njc4Mg==
//www.nozomi-e-learning.com


