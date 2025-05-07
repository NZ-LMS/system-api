package com.nozomi.system_api.dto.response.paginate;

import com.nozomi.system_api.dto.response.ResponseAssignmentQuestionTempDTO;
import com.nozomi.system_api.dto.response.ResponseLessonAssignmentTempDTO;
import lombok.*;

import java.util.List;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PaginatedAssignmentQuestionTempDTO {
    private Long count;
    private List<ResponseAssignmentQuestionTempDTO> dataList;
}
