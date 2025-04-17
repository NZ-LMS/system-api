package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.enums.CourseLevel;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestCourseDTO {

    private String name;
    private String description;
    private int duration;
    private BigDecimal price;
    private String introVideoUrl;
    private CourseLevel courseLevel; // VERY_BEGINNER, BEGINNER, INTERMEDIATE, BUSINESS, ADVANCE_NATIVE
    private List<String> prerequisites;
    private MultipartFile courseThumbnail;
}
