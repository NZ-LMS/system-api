package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.request.RequestLessonAssignmentDTO;
import com.nozomi.system_api.dto.response.ResponseLessonAssignmentDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedLessonAssignmentDTO;
import com.nozomi.system_api.entity.enums.LessonAssignmentStatusTypes;
import com.nozomi.system_api.service.LessonAssignmentService;
import com.nozomi.system_api.util.StandardResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/test/assignments")
@RequiredArgsConstructor
public class LessonAssignmentController {
    private final LessonAssignmentService lessonAssignmentService;

    @PostMapping("/{lessonId}")
    public ResponseEntity<StandardResponseDTO> createAssignment(
            @Valid @RequestBody RequestLessonAssignmentDTO dto,
            @PathVariable String lessonId
    ) {
        String assignmentId = lessonAssignmentService.createAssignment(dto, lessonId);
        return new ResponseEntity<>(
                new StandardResponseDTO(201,"Assignment Create Successfully",assignmentId),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{assignmentId}")
    public ResponseEntity<StandardResponseDTO> updateAssignment(
            @RequestBody RequestLessonAssignmentDTO dto,
            @PathVariable String assignmentId
    ){
        lessonAssignmentService.updateAssignment(dto,assignmentId);
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        201,
                        "Assignment Updated Successfully",
                        null
                ),
                HttpStatus.CREATED
        );
    }

    @PatchMapping
    public ResponseEntity<StandardResponseDTO> changeStatus(
            @Valid @RequestParam LessonAssignmentStatusTypes statusType,
            @RequestParam String assignmentId
    ){
        lessonAssignmentService.changeStatus(statusType,assignmentId);
        return new ResponseEntity<>(
                new StandardResponseDTO(201,"Assignment Status Changed",null),
                HttpStatus.CREATED
        );
    }

    @DeleteMapping("/{assignmentId}")
    public ResponseEntity<StandardResponseDTO> deleteAssignment(
            @PathVariable String assignmentId
    ){
        lessonAssignmentService.deleteAssignment(assignmentId);
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        200,
                        "Assignment Deleted Successfully",
                        null
                ),
                HttpStatus.OK
        );
    }

    @GetMapping("/all")
    public ResponseEntity<StandardResponseDTO> getAllAssignments(
            @RequestParam String lessonId,
            @RequestParam int page,
            @RequestParam int size
    ){
        PaginatedLessonAssignmentDTO allData = lessonAssignmentService.getAllByLessonId(lessonId, page, size);
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        200,
                        "All Assignments Data",
                        allData
                ),
                HttpStatus.OK
        );
    }

    @GetMapping("/{assignmentId}")
    public ResponseEntity<StandardResponseDTO> findByAssignmentId(
            @PathVariable String assignmentId
    ){
        ResponseLessonAssignmentDTO data = lessonAssignmentService.findById(assignmentId);
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        200,
                        data.getTitle() + " Assignment data found",
                        data
                ),
                HttpStatus.OK
        );
    }

//    @PutMapping("/{assignmentId}")
//    public ResponseEntity<StandardResponseDTO> updateAssignment(
//            @Valid @RequestBody RequestLessonAssignmentDTO dto,
//            @PathVariable String assignmentId
//    ){
//        lessonAssignmentService
//    }
}
