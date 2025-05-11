package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.ResponsePurchaseDetailDTO;

import java.util.List;

public interface PurchaseDetailService {

    List<ResponsePurchaseDetailDTO> getPurchaseDetails(String studentId);
}
