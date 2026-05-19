package ua.edu.kibit.lms.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum HttpMessage {
    MESSAGE_201("Created successfully"),
    MESSAGE_200("Request processed successfully"),
    MESSAGE_422_UPDATE("Update operation failed"),
    MESSAGE_422_DELETE("Delete operation failed"),
    MESSAGE_204("Deleted successfully");

    private final String value;
}
