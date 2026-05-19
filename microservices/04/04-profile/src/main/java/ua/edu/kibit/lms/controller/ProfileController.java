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
import ua.edu.kibit.lms.dto.ProfileContactData;
import ua.edu.kibit.lms.dto.ProfileData;
import ua.edu.kibit.lms.dto.ResponseData;
import ua.edu.kibit.lms.service.ProfileService;

import static ua.edu.kibit.lms.constant.HttpMessage.*;
import static ua.edu.kibit.lms.constant.HttpStatus.*;

@Tag(
        name = "CRUD REST APIs for Profile",
        description = "to CREATE, READ, UPDATE, DELETE profile details"
)
@RestController
@AllArgsConstructor
@RequestMapping(path = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
public class ProfileController {
    private ProfileService profileService;

    private ProfileContactData profileContactData;

    @Operation(
            summary = "Create Profile API",
            description = "REST API to create new Profile"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED"
            ),
    }
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseData> createProfile(@RequestBody ProfileData profileData) {
        profileService.createProfile(profileData);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseData(STATUS_201.getValue(), MESSAGE_201.getValue()));
    }

    @Operation(
            summary = "Read Profile API",
            description = "REST API to fetch Profile details based on an email"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
    }
    )
    @GetMapping("/retrieve")
    public ResponseEntity<ProfileData> retrieveProfile(@RequestParam String email) {
        ProfileData profileData = profileService.retrieveProfile(email);
        return ResponseEntity.status(HttpStatus.OK).body(profileData);
    }

    @Operation(
            summary = "Update Profile API",
            description = "REST API to update Profile details"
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
    public ResponseEntity<ResponseData> updateProfile(@RequestBody ProfileData profileData) {
        return profileService.updateProfile(profileData)
                ? ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseData(STATUS_200.getValue(), MESSAGE_200.getValue()))
                : ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(new ResponseData(STATUS_422.getValue(), MESSAGE_422_UPDATE.getValue()));
    }

    @Operation(
            summary = "Delete Profile API",
            description = "REST API to delete Profile details based on an email"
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
    public ResponseEntity<ResponseData> deleteProfile(@RequestParam String email) {
        return profileService.deleteProfile(email)
                ? ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseData(STATUS_204.getValue(), MESSAGE_204.getValue()))
                : ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(new ResponseData(STATUS_422.getValue(), MESSAGE_422_DELETE.getValue()));
    }

    @Operation(
            summary = "Read Contact Data",
            description = "Retrieve the contact data for issues related to the profile microservice"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
    }
    )
    @GetMapping("/contact-data")
    public ResponseEntity<ProfileContactData> retrieveContactData() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(profileContactData);
    }

}
