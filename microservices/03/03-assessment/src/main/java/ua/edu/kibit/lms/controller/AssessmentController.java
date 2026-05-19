package ua.edu.kibit.lms.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.kibit.lms.dto.AssessmentContactData;
import ua.edu.kibit.lms.dto.AssessmentData;
import ua.edu.kibit.lms.dto.ResponseData;
import ua.edu.kibit.lms.service.AssessmentService;

import static ua.edu.kibit.lms.constant.HttpMessage.*;
import static ua.edu.kibit.lms.constant.HttpStatus.*;

@Tag(
        name = "CRUD REST APIs for Assessment",
        description = "to CREATE, READ, UPDATE, DELETE assessment details"
)
@RestController
@AllArgsConstructor
@RequestMapping(path = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
public class AssessmentController {
    private AssessmentService assessmentService;

    private AssessmentContactData assessmentContactData;

    @Operation(
            summary = "Create Assessment API",
            description = "REST API to create new Assessment"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED"
            ),
    }
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseData> createAssessment(@RequestBody AssessmentData assessmentData) {
        assessmentService.createAssessment(assessmentData);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseData(STATUS_201.getValue(), MESSAGE_201.getValue()));
    }

    @Operation(
            summary = "Read Assessment API",
            description = "REST API to fetch Assessment details based on an email"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
    }
    )
    @GetMapping("/retrieve")
    public ResponseEntity<AssessmentData> retrieveAssessment(@RequestParam String email) {
        AssessmentData assessmentData = assessmentService.retrieveAssessment(email);
        return ResponseEntity.status(HttpStatus.OK).body(assessmentData);
    }

    @Operation(
            summary = "Update Assessment API",
            description = "REST API to update Assessment details"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "422",
                    description = "Unprocessable Entity"
            ),
    }
    )
    @PutMapping("/update")
    public ResponseEntity<ResponseData> updateAssessment(@RequestBody AssessmentData assessmentData) {
        return assessmentService.updateAssessment(assessmentData)
                ? ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseData(STATUS_200.getValue(), MESSAGE_200.getValue()))
                : ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(new ResponseData(STATUS_422.getValue(), MESSAGE_422_UPDATE.getValue()));
    }

    @Operation(
            summary = "Delete Assessment API",
            description = "REST API to delete Assessment details based on an email"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "422",
                    description = "Unprocessable Entity"
            ),
    }
    )
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseData> deleteAssessment(@RequestParam String email) {
        return assessmentService.deleteAssessment(email)
                ? ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseData(STATUS_204.getValue(), MESSAGE_204.getValue()))
                : ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(new ResponseData(STATUS_422.getValue(), MESSAGE_422_DELETE.getValue()));
    }

    @Operation(
            summary = "Read Contact Data",
            description = "Retrieve the contact data for issues related to the assessment microservice"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
    }
    )
    @GetMapping("/contact-data")
    public ResponseEntity<AssessmentContactData> retrieveContactData() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(assessmentContactData);
    }

}
