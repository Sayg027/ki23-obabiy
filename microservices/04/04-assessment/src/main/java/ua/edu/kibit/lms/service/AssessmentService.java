package ua.edu.kibit.lms.service;

import ua.edu.kibit.lms.dto.AssessmentData;

public interface AssessmentService {
    void createAssessment(AssessmentData assessmentData);

    AssessmentData retrieveAssessment(String email);

    boolean updateAssessment(AssessmentData assessmentData);

    boolean deleteAssessment(String email);
}
