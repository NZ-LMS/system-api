package com.nozomi.system_api.dto.response.paginate;

import com.nozomi.system_api.dto.response.ResponseFailedRequestCustomDTO;
import lombok.*;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PaginatedFailedRequestsDTO {
    private long count;
    private List<ResponseFailedRequestCustomDTO> dataList;
}
