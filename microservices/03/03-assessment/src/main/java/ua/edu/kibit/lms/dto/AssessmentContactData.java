package ua.edu.kibit.lms.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "assessment")
public record AssessmentContactData(String message, Map<String, String> contacts, List<String> phones) {
}