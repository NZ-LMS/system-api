package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.ResponsePurchaseDetailDTO;

public interface PurchaseDetailService {

    ResponsePurchaseDetailDTO getPurchaseDetail(String enrollmentId);
}
