package ua.edu.kibit.lms.service;

import ua.edu.kibit.lms.dto.ScoreData;

public interface ScoreService {
    void createScore(ScoreData scoreData);

    ScoreData retrieveScore(String email);

    boolean updateScore(ScoreData scoreData);

    boolean deleteScore(String email);
}
