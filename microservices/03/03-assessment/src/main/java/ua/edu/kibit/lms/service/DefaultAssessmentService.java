package ua.edu.kibit.lms.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.kibit.lms.dto.AssessmentData;
import ua.edu.kibit.lms.entity.Assessment;
import ua.edu.kibit.lms.mapper.AssessmentMapper;
import ua.edu.kibit.lms.repository.AssessmentRepository;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class DefaultAssessmentService implements AssessmentService{

    private AssessmentRepository assessmentRepository;

    @Override
    public void createAssessment(AssessmentData assessmentData) {
        Assessment assessment = AssessmentMapper.toAssessment(assessmentData);
        assessment.setCreatedAt(LocalDateTime.now());
        assessment.setCreatedBy("system");
        assessmentRepository.save(assessment);
    }

    @Override
    public AssessmentData retrieveAssessment(String email) {
        Assessment assessment = assessmentRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Assessment with email " + email + " not found")
        );
        return AssessmentMapper.toAssessmentData(assessment);
    }

    @Override
    public boolean updateAssessment(AssessmentData assessmentData) {
        String email = assessmentData.getEmail();
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        Assessment assessment = assessmentRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Assessment with email " + email + " not found")
        );
        Assessment updatedAssessment = AssessmentMapper.mapAssessmentDataToAssessment(assessmentData, assessment);
        assessmentRepository.save(updatedAssessment);
        return true;
    }

    @Override
    public boolean deleteAssessment(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        Assessment assessment = assessmentRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Assessment with email " + email + " not found")
        );
        assessmentRepository.deleteById(assessment.getAssessmentId());
        return true;
    }
}
