package ua.edu.kibit.lms.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.kibit.lms.dto.ScoreData;
import ua.edu.kibit.lms.entity.Score;
import ua.edu.kibit.lms.mapper.ScoreMapper;
import ua.edu.kibit.lms.repository.ScoreRepository;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class DefaultScoreService implements ScoreService{

    private ScoreRepository scoreRepository;

    @Override
    public void createScore(ScoreData scoreData) {
        Score score = ScoreMapper.toScore(scoreData);
        score.setCreatedAt(LocalDateTime.now());
        score.setCreatedBy("system");
        scoreRepository.save(score);
    }

    @Override
    public ScoreData retrieveScore(String email) {
        Score score = scoreRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Score with email " + email + " not found")
        );
        return ScoreMapper.toScoreData(score);
    }

    @Override
    public boolean updateScore(ScoreData scoreData) {
        String email = scoreData.getEmail();
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        Score score = scoreRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Score with email " + email + " not found")
        );
        Score updatedScore = ScoreMapper.mapScoreDataToScore(scoreData, score);
        scoreRepository.save(updatedScore);
        return true;
    }

    @Override
    public boolean deleteScore(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        Score score = scoreRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Score with email " + email + " not found")
        );
        scoreRepository.deleteById(score.getScoreId());
        return true;
    }
}
