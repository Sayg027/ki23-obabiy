package ua.edu.kibit.lms.mapper;

import ua.edu.kibit.lms.dto.AssessmentData;
import ua.edu.kibit.lms.entity.Assessment;

public class AssessmentMapper {

    public static Assessment toAssessment(AssessmentData assessmentData) {
        return mapAssessmentDataToAssessment(assessmentData, new Assessment());
    }

    public static Assessment mapAssessmentDataToAssessment(AssessmentData assessmentData, Assessment assessment) {
        assessment.setEmail(assessmentData.getEmail());
        assessment.setType(assessmentData.getType());
        assessment.setPoints(assessmentData.getPoints());
        return assessment;
    }

    public static AssessmentData toAssessmentData(Assessment assessment) {
        return mapAssessmentToAssessmentData(assessment, new AssessmentData());
    }

    public static AssessmentData mapAssessmentToAssessmentData(Assessment assessment, AssessmentData assessmentData) {
        assessmentData.setEmail(assessment.getEmail());
        assessmentData.setType(assessment.getType());
        assessmentData.setPoints(assessment.getPoints());
        return assessmentData;
    }
}
