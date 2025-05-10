package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.response.ResponsePurchaseDetailDTO;
import com.nozomi.system_api.service.PurchaseDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/purchase-details")
public class PurchaseDetailController {

    private final PurchaseDetailService purchaseDetailService;

    @GetMapping("/{enrollmentId}")
    public ResponseEntity<ResponsePurchaseDetailDTO> getPurchaseDetails(
            @PathVariable String enrollmentId) {

        ResponsePurchaseDetailDTO detailDTO = purchaseDetailService.getPurchaseDetail(enrollmentId);
        return ResponseEntity.ok(detailDTO);
    }
}
