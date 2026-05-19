package ua.edu.kibit.lms.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum HttpStatus {
    STATUS_201("201"),
    STATUS_200("200"),
    STATUS_422("422"),
    STATUS_204("204");

    private final String value;
}
