package com.nozomi.system_api.dto.response;

import lombok.*;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseAuthenticatedCourseStageTypeDTO {
    private String contentType;
    private List<ResponseAuthnticatedCourseStageDTO> stages;
}