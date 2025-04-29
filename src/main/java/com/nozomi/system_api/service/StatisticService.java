package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.ResponseClientViewBasicStatisticsDTO;

public interface StatisticService {

    ResponseClientViewBasicStatisticsDTO getBasicStatistics();
}
