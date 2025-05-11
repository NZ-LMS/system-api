package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.response.ResponsePurchaseDetailDTO;
import com.nozomi.system_api.service.PurchaseDetailService;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/test/purchase-details")
public class PurchaseDetailController {

    private final PurchaseDetailService purchaseDetailService;

    @GetMapping("/{studentId}")
    public ResponseEntity<StandardResponseDTO> getPurchaseDetails(
            @PathVariable String studentId) {


        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        StandardResponseDTO.builder()
                                .code(200)
                                .message("Purchase detail found")
                                .data(purchaseDetailService.getPurchaseDetails(studentId))
                                .build()
                );
    }
}
