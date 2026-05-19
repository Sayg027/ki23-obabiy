package ua.edu.kibit.lms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(
        name = "Assessment",
        description = "Schema to hold Assessment information"
)
@Data
public class AssessmentData {

    @Schema(description = "Email address of the profile", example = "info@kibit.edu.ua")
    private String email;

    @Schema(description = "Assessment type", example = "quiz1")
    private String type;

    @Schema(description = "Points", example = "0")
    private int points;
}
