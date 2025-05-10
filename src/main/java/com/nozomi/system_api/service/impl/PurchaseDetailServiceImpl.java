package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.response.ResponsePurchaseCourseDetailDTO;
import com.nozomi.system_api.dto.response.ResponsePurchaseDetailDTO;
import com.nozomi.system_api.dto.response.ResponsePurchaseOrderPaymentDetailDTO;
import com.nozomi.system_api.dto.response.ResponseStudentInstallmentPlanDTO;
import com.nozomi.system_api.entity.*;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.CourseRepository;
import com.nozomi.system_api.repository.EnrollmentRepository;
import com.nozomi.system_api.repository.PaymentRepository;
import com.nozomi.system_api.repository.StudentInstallmentPlanRepository;
import com.nozomi.system_api.service.PurchaseDetailService;
import com.nozomi.system_api.service.StudentInstallmentPlanService;
import com.nozomi.system_api.util.FileDataHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseDetailServiceImpl implements PurchaseDetailService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentInstallmentPlanService studentInstallmentPlanService;
    private final FileDataHandler fileDataHandler;


    @Override
    public ResponsePurchaseDetailDTO getPurchaseDetail(String enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new EntryNotFoundException("Enrollment not found"));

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

        return ResponsePurchaseDetailDTO.builder()
                .courseDetailDTO(courseDetailDTO)
                .orderPaymentDetailDTO(orderPaymentDetailDTO)
                .build();
    }



    private ResponsePurchaseCourseDetailDTO mapCourseToDTO(Course course, Intake intake) {
        return ResponsePurchaseCourseDetailDTO.builder()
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
