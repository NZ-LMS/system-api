package com.nozomi.system_api.dto.response.paginate;

import com.nozomi.system_api.dto.response.ResponseLessonAssignmentDTO;
import com.nozomi.system_api.dto.response.ResponseLessonAssignmentTempDTO;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PaginatedLessonAssignmentDTO {
    private long count;
    private List<ResponseLessonAssignmentDTO> dataList;
}
