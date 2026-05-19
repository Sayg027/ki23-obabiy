package ua.edu.kibit.lms.mapper;

import ua.edu.kibit.lms.dto.ScoreData;
import ua.edu.kibit.lms.entity.Score;

public class ScoreMapper {

    public static Score toScore(ScoreData scoreData) {
        return mapScoreDataToScore(scoreData, new Score());
    }

    public static Score mapScoreDataToScore(ScoreData scoreData, Score score) {
        score.setEmail(scoreData.getEmail());
        score.setTotalScore(scoreData.getTotalScore());
        return score;
    }

    public static ScoreData toScoreData(Score score) {
        return mapScoreToScoreData(score, new ScoreData());
    }

    public static ScoreData mapScoreToScoreData(Score score, ScoreData scoreData) {
        scoreData.setEmail(score.getEmail());
        scoreData.setTotalScore(score.getTotalScore());
        return scoreData;
    }
}
