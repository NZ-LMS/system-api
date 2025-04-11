package com.nozomi.system_api.dto.response.paginate;

import com.nozomi.system_api.dto.response.ResponsePendingInstructorRegistrationDetailDTO;
import lombok.*;

import java.util.List;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginateResponsePendingInstructorRegistrationDetailDTO {
    private int count;
    private List<ResponsePendingInstructorRegistrationDetailDTO> dataList;
}
