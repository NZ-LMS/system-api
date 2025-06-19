package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.response.ResponsePurchaseCourseDetailDTO;
import com.nozomi.system_api.dto.response.ResponsePurchaseDetailDTO;
import com.nozomi.system_api.dto.response.ResponsePurchaseOrderPaymentDetailDTO;
import com.nozomi.system_api.dto.response.ResponseStudentInstallmentPlanDTO;
import com.nozomi.system_api.entity.*;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.*;
import com.nozomi.system_api.service.PurchaseDetailService;
import com.nozomi.system_api.service.StudentInstallmentPlanService;
import com.nozomi.system_api.util.FileDataHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseDetailServiceImpl implements PurchaseDetailService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentInstallmentPlanService studentInstallmentPlanService;
    private final FileDataHandler fileDataHandler;
    private final StudentRepository studentRepository;


    @Override
    public List<ResponsePurchaseDetailDTO> getPurchaseDetails(String studentId) {
        studentRepository.findById(studentId).orElseThrow(() -> new EntryNotFoundException("Student not found"));
        List<Enrollment> enrollmentList = enrollmentRepository.findAllByStudent_PropertyId(studentId);

        List<ResponsePurchaseDetailDTO> purchaseDetailDTOS = new ArrayList<>();

        for (Enrollment enrollment : enrollmentList) {
            Course course = enrollment.getCourse();
            Intake intake = enrollment.getIntake();
            Student student = enrollment.getStudent();


            // Fetch latest payment for this student & intake
            Payment payment = intake.getPayments().stream()
                    .filter(p -> p.getStudent().getPropertyId().equals(student.getPropertyId()))
                    .findFirst()
                    .orElseThrow(() -> new EntryNotFoundException("Payment not found"));

            // Map to Response DTOs
            ResponsePurchaseCourseDetailDTO courseDetailDTO = mapCourseToDTO(course, intake);
            ResponsePurchaseOrderPaymentDetailDTO orderPaymentDetailDTO = mapPaymentToDTO(payment);

            purchaseDetailDTOS.add(ResponsePurchaseDetailDTO.builder()
                    .courseDetailDTO(courseDetailDTO)
                    .orderPaymentDetailDTO(orderPaymentDetailDTO)
                    .paymentSlip(
                            payment.getPaymentSlips().get(0) != null ? fileDataHandler.byteArrayToString(payment.getPaymentSlips().get(0).getResourceUrl()) : "")
                    .build());
        }

        return purchaseDetailDTOS;
    }


    private ResponsePurchaseCourseDetailDTO mapCourseToDTO(Course course, Intake intake) {
        return ResponsePurchaseCourseDetailDTO.builder()
                .courseId(course.getPropertyId())
                .intakeId(intake.getPropertyId())
                .courseName(course.getName())
                .courseLevel(course.getCourseLevel().name())
                .courseThumbnail(course.getCourseThumbnail() != null ? fileDataHandler.byteArrayToString(course.getCourseThumbnail().getResourceUrl()) : null)
                .price(intake.getPrice().doubleValue())
                .build();
    }

    private ResponsePurchaseOrderPaymentDetailDTO mapPaymentToDTO(Payment payment) {
        List<ResponseStudentInstallmentPlanDTO> sip = studentInstallmentPlanService.getStudentInstallmentPlans(payment.getStudent().getPropertyId(), payment.getIntake().getPropertyId());


        return ResponsePurchaseOrderPaymentDetailDTO.builder()
                .paidAt(payment.getPaidAt() != null ? payment.getPaidAt().toString() : null)
                .installmentEnabled(payment.isInstallmentEnabled())
                .method(payment.getMethod())
                .cardHolderName(payment.getCardHolderName())
                .cardNumber(payment.getCardNumber())
                .cardExpiryDate(payment.getExpiryDate())
                .orderId(payment.getPropertyId())
                .status(payment.getStatus().name())
                .studentInstallmentPlanDTO(sip)
                .build();
    }
}
