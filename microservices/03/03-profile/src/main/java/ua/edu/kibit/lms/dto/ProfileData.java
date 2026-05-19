package ua.edu.kibit.lms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(
        name = "Profile",
        description = "Schema to hold Profile information"
)
@Data
public class ProfileData {

    @Schema(description = "Name of the profile", example = "Kibit")
    private String name;

    @Schema(description = "Email address of the profile", example = "info@kibit.edu.ua")
    private String email;

    @Schema(description = "Mobile Number of the profile", example = "0503414242")
    private String mobileNumber;
}
