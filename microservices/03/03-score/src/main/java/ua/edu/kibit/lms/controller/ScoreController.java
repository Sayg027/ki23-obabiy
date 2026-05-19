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
import ua.edu.kibit.lms.dto.ScoreContactData;
import ua.edu.kibit.lms.dto.ScoreData;
import ua.edu.kibit.lms.dto.ResponseData;
import ua.edu.kibit.lms.service.ScoreService;

import static ua.edu.kibit.lms.constant.HttpMessage.*;
import static ua.edu.kibit.lms.constant.HttpStatus.*;

@Tag(
        name = "CRUD REST APIs for Score",
        description = "to CREATE, READ, UPDATE, DELETE score details"
)
@RestController
@AllArgsConstructor
@RequestMapping(path = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
public class ScoreController {
    private ScoreService scoreService;

    private ScoreContactData scoreContactData;

    @Operation(
            summary = "Create Score API",
            description = "REST API to create new Score"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED"
            ),
    }
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseData> createScore(@RequestBody ScoreData scoreData) {
        scoreService.createScore(scoreData);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseData(STATUS_201.getValue(), MESSAGE_201.getValue()));
    }

    @Operation(
            summary = "Read Score API",
            description = "REST API to fetch Score details based on an email"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
    }
    )
    @GetMapping("/retrieve")
    public ResponseEntity<ScoreData> retrieveScore(@RequestParam String email) {
        ScoreData scoreData = scoreService.retrieveScore(email);
        return ResponseEntity.status(HttpStatus.OK).body(scoreData);
    }

    @Operation(
            summary = "Update Score API",
            description = "REST API to update Score details"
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
    public ResponseEntity<ResponseData> updateScore(@RequestBody ScoreData scoreData) {
        return scoreService.updateScore(scoreData)
                ? ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseData(STATUS_200.getValue(), MESSAGE_200.getValue()))
                : ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(new ResponseData(STATUS_422.getValue(), MESSAGE_422_UPDATE.getValue()));
    }

    @Operation(
            summary = "Delete Score API",
            description = "REST API to delete Score details based on an email"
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
    public ResponseEntity<ResponseData> deleteScore(@RequestParam String email) {
        return scoreService.deleteScore(email)
                ? ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseData(STATUS_204.getValue(), MESSAGE_204.getValue()))
                : ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(new ResponseData(STATUS_422.getValue(), MESSAGE_422_DELETE.getValue()));
    }

    @Operation(
            summary = "Read Contact Data",
            description = "Retrieve the contact data for issues related to the score microservice"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
    }
    )
    @GetMapping("/contact-data")
    public ResponseEntity<ScoreContactData> retrieveContactData() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(scoreContactData);
    }
}
