package ua.edu.kibit.lms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(
        name = "Score",
        description = "Schema to hold Score information"
)
@Data
public class ScoreData {

    @Schema(description = "Email address of the profile", example = "info@kibit.edu.ua")
    private String email;

    @Schema(description = "Total score", example = "0")
    private int totalScore;
}
