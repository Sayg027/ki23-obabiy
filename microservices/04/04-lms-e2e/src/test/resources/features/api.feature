Feature: API testing

  Background:
    Given a valid profile payload with name "Kibit", email "info@kibit.edu.ua" and mobile number "0503414242"
    And a valid score payload with email "info@kibit.edu.ua" and totalScore "0"
    And a valid assessment payload with email "info@kibit.edu.ua", type "quiz1" and points "8"

  @api
  Scenario Outline: Check general api for profile, score and assessment
    When a POST request is sent to create an profile
    Then the profile is successfully created with status code <createStatus> and message "<createMessage>"
    When a POST request is sent to create a score
    Then the score is successfully created with status code <createStatus> and message "<createMessage>"
    When a GET request is sent to retrieve the score with email "<email>"
    Then the response contains score email "<email>" and totalScore "<totalScore>"
    When a POST request is sent to create a assessment
    Then the assessment is successfully created with status code <createStatus> and message "<createMessage>"
    When a GET request is sent to retrieve the assessment with email "<email>"
    Then the response contains assessment email "<email>", type "<assessmentTypeQuiz>" and points "<assessmentPointsQuiz>"
    When an updated score payload with email "<email>" and totalScore "<assessmentPointsQuiz>"
    And a PUT request is sent to update the score
    Then the score is successfully updated with status code <updateStatus> and message "<updateMessage>"
    When a GET request is sent to retrieve the score with email "<email>"
    Then the response contains score email "<email>" and totalScore "<assessmentPointsQuiz>"
    When an updated assessment payload with email "<email>", type "<assessmentTypePractice>" and points "<assessmentPointsPractice>"
    And a PUT request is sent to update the assessment
    Then the assessment is successfully updated with status code <updateStatus> and message "<updateMessage>"
    When a GET request is sent to retrieve the assessment with email "<email>"
    Then the response contains assessment email "<email>", type "<assessmentTypePractice>" and points "<assessmentPointsPractice>"
    When an updated score payload with email "<email>" and totalScore "<totalScoreSum>"
    And a PUT request is sent to update the score
    Then the score is successfully updated with status code <updateStatus> and message "<updateMessage>"
    When a GET request is sent to retrieve the score with email "<email>"
    Then the response contains score email "<email>" and totalScore "<totalScoreSum>"
    When a DELETE request is sent to delete the profile with email "<email>"
    Then the profile is successfully deleted with status code <deleteStatus> and message "<deleteMessage>"
    When a DELETE request is sent to delete the score with email "<email>"
    Then the score is successfully deleted with status code <deleteStatus> and message "<deleteMessage>"
    When a DELETE request is sent to delete the assessment with email "<email>"
    Then the assessment is successfully deleted with status code <deleteStatus> and message "<deleteMessage>"
    Examples:
      | createStatus | createMessage        | email             | deleteStatus | deleteMessage        | totalScore | assessmentTypeQuiz | assessmentPointsQuiz | updateStatus | updateMessage                  | assessmentTypePractice | assessmentPointsPractice | totalScoreSum |
      | 201          | Created successfully | info@kibit.edu.ua | 204          | Deleted successfully | 0          | quiz1              | 8                    | 200          | Request processed successfully | practice1              | 17                       | 25            |