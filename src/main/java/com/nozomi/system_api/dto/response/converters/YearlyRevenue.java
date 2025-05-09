package com.nozomi.system_api.dto.response.converters;

import java.math.BigDecimal;

public interface YearlyRevenue {
    Integer getYear();
    BigDecimal getTotalRevenue();
}
