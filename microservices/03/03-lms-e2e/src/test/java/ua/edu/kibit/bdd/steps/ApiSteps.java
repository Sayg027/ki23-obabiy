package ua.edu.kibit.bdd.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.anyOf;

public class ApiSteps {
    private static final String GATEWAY_BASE_URL = "http://localhost:8072";
    private static final String PROFILE = GATEWAY_BASE_URL + "/lms/profile/api";
    private static final String SCORE   = GATEWAY_BASE_URL + "/lms/score/api";
    private static final String ASSESSMENT = GATEWAY_BASE_URL + "/lms/assessment/api";

    private RequestSpecification profileRequest = RestAssured.given();
    private RequestSpecification scoreRequest = RestAssured.given();
    private RequestSpecification assessmentRequest = RestAssured.given();
    private Response response;

    @Given("a valid profile payload with name {string}, email {string} and mobile number {string}")
    public void prepareValidProfilePayload(String name, String email, String mobileNumber) {
        givenValidProfilePayload(name, email, mobileNumber);
    }

    public void givenValidProfilePayload(String name, String email, String mobileNumber) {
        Map<String, String> profilePayload = Map.of("name", name,
                "email", email,
                "mobileNumber", mobileNumber
        );
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonProfilePayload;
        try {
            jsonProfilePayload = objectMapper.writeValueAsString(profilePayload);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize profile payload", e);
        }
        profileRequest.contentType("application/json")
                .body(jsonProfilePayload);
    }

    @When("a POST request is sent to create an profile")
    public void sendCreateProfileRequest() {
        response = profileRequest.post(PROFILE + "/create");
    }

    @Then("the profile is successfully created with status code {int} and message {string}")
    public void verifyProfileCreatedSuccessfully(int statusCode, String statusMessage) {
        response.then()
                .statusCode(statusCode)
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @When("a GET request is sent to retrieve the profile with email {string}")
    public void aGETRequestIsSentToRetrieveTheProfileWithEmail(String email) {
        response = RestAssured.given().queryParam("email", email)
                .get(PROFILE + "/retrieve");
    }

    @Then("the response contains profile name {string} and mobile number {string}")
    public void theResponseContainsProfileNameAndMobileNumber(String profileName, String mobileNumber) {
        response.then()
                .body("name", equalTo(profileName))
                .body("mobileNumber", equalTo(mobileNumber));
    }

    @When("a DELETE request is sent to delete the profile with email {string}")
    public void verifyProfileDeletedSuccessfully(String email) {
        response = RestAssured.given().queryParam("email", email)
                .delete(PROFILE + "/delete");
    }

    @Then("the profile is successfully deleted with status code {int} and message {string}")
    public void theProfileIsSuccessfullyDeletedWithStatusCodeAndMessage(int statusCode, String statusMessage) {
        response.then()
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @And("an updated profile payload with name {string}, email {string} and mobile number {string}")
    public void anUpdatedProfilePayloadWithNameEmailAndMobileNumber(String name, String email, String mobileNumber) {
        Map<String, String> profilePayload = Map.of(
                "name", name,
                "email", email,
                "mobileNumber", mobileNumber
        );
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonProfilePayload;
        try {
            jsonProfilePayload = objectMapper.writeValueAsString(profilePayload);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize profile payload", e);
        }
        profileRequest.contentType("application/json")
                .body(jsonProfilePayload);
    }

    @When("a PUT request is sent to update the profile")
    public void aPUTRequestIsSentToUpdateTheProfile() {
        response = profileRequest.put(PROFILE + "/update");
    }

    @Then("the profile is successfully updated with status code {int} and message {string}")
    public void theProfileIsSuccessfullyUpdatedWithStatusCodeAndMessage(int statusCode, String statusMessage) {
        response.then()
                .statusCode(statusCode)
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @Then("the response contains status code {int} and error {string}")
    public void theResponseContainsStatusCodeAndError(int statusCode, String errorMessage) {
        response.then()
                .statusCode(statusCode)
                .body("error", equalTo(errorMessage));
    }

    @Then("the profile is not successfully deleted with status code {int} and message {string}")
    public void theProfileIsNotSuccessfullyDeletedWithStatusCodeAndMessage(int statusCode, String statusMessage) {
        theProfileIsSuccessfullyDeletedWithStatusCodeAndMessage(statusCode, statusMessage);
    }

    @When("a POST request is sent to create a score")
    public void sendCreateScoreRequest() {
        response = scoreRequest.post(SCORE + "/create");
    }

    @Then("the score is successfully created with status code {int} and message {string}")
    public void verifyScoreCreatedSuccessfully(int statusCode, String statusMessage) {
        response.then()
                .statusCode(statusCode)
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @When("a DELETE request is sent to delete the score with email {string}")
    public void sendDeleteScoreRequest(String email) {
        response = RestAssured.given().queryParam("email", email)
                .delete(SCORE + "/delete");
    }

    @Then("the score is successfully deleted with status code {int} and message {string}")
    public void verifyScoreDeletedSuccessfully(int statusCode, String statusMessage) {
        response.then()
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @When("a POST request is sent to create a assessment")
    public void sendCreateAssessmentRequest() {
        response = assessmentRequest.post(ASSESSMENT + "/create");
    }

    @Then("the assessment is successfully created with status code {int} and message {string}")
    public void verifyAssessmentCreatedSuccessfully(int statusCode, String statusMessage) {
        response.then()
                .statusCode(statusCode)
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @When("a DELETE request is sent to delete the assessment with email {string}")
    public void sendDeleteAssessmentRequest(String email) {
        response = RestAssured.given().queryParam("email", email)
                .delete(ASSESSMENT + "/delete");
    }

    @Then("the assessment is successfully deleted with status code {int} and message {string}")
    public void verifyAssessmentDeletedSuccessfully(int statusCode, String statusMessage) {
        response.then()
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @And("a valid score payload with email {string} and totalScore {string}")
    public void prepareValidScorePayload(String email, String totalScore) {
        Map<String, String> payload = Map.of(
                "email", email,
                "totalScore", totalScore
        );
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPayload;
        try {
            jsonPayload = objectMapper.writeValueAsString(payload);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize score payload", e);
        }
        scoreRequest.contentType("application/json")
                .body(jsonPayload);
    }

    @And("a valid assessment payload with email {string}, type {string} and points {string}")
    public void prepareValidAssessmentPayload(String email, String type, String points) {
        Map<String, String> payload = Map.of(
                "email", email,
                "type", type,
                "points", points
        );
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPayload;
        try {
            jsonPayload = objectMapper.writeValueAsString(payload);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize assessment payload", e);
        }
        assessmentRequest.contentType("application/json")
                .body(jsonPayload);
    }

    @When("a GET request is sent to retrieve the score with email {string}")
    public void aGETRequestIsSentToRetrieveTheScoreWithEmail(String email) {
        response = RestAssured.given().queryParam("email", email)
                .get(SCORE + "/retrieve");
    }

    @Then("the response contains score email {string} and totalScore {string}")
    public void theResponseContainsScoreEmailAndTotalScore(String email, String totalScore) {
        response.then()
                .body("email", equalTo(email))
                .body("totalScore", equalTo(Integer.valueOf(totalScore)));
    }

    @When("a GET request is sent to retrieve the assessment with email {string}")
    public void aGETRequestIsSentToRetrieveTheAssessmentWithEmail(String email) {
        response = RestAssured.given().queryParam("email", email)
                .get(ASSESSMENT + "/retrieve");
    }

    @Then("the response contains assessment email {string}, type {string} and points {string}")
    public void theResponseContainsAssessmentEmailTypeAssessmentTypeQuizAndPoints(String email, String type, String points) {
        response.then()
                .body("email", equalTo(email))
                .body("type", equalTo(type))
                .body("points", equalTo(Integer.valueOf(points)));
    }

    @When("an updated score payload with email {string} and totalScore {string}")
    public void anUpdatedScorePayloadWithEmailAndTotalScore(String email, String totalScore) {
        prepareValidScorePayload(email, totalScore);
    }

    @And("a PUT request is sent to update the score")
    public void aPUTRequestIsSentToUpdateTheScore() {
        response = scoreRequest.put(SCORE + "/update");
    }

    @Then("the score is successfully updated with status code {int} and message {string}")
    public void theScoreIsSuccessfullyUpdatedWithStatusCodeUpdateStatusAndMessage(int statusCode, String statusMessage) {
        response.then()
                .statusCode(statusCode)
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @When("an updated assessment payload with email {string}, type {string} and points {string}")
    public void anUpdatedAssessmentPayloadWithEmailTypeAndPoints(String email, String type, String points) {
        prepareValidAssessmentPayload(email, type, points);
    }

    @And("a PUT request is sent to update the assessment")
    public void aPUTRequestIsSentToUpdateTheAssessment() {
        response = assessmentRequest.put(ASSESSMENT + "/update");
    }

    @Then("the assessment is successfully updated with status code {int} and message {string}")
    public void theAssessmentIsSuccessfullyUpdatedWithStatusCodeUpdateStatusAndMessage(int statusCode, String statusMessage) {
        response.then()
                .statusCode(statusCode)
                .body("statusCode", equalTo(String.valueOf(statusCode)))
                .body("statusMessage", equalTo(statusMessage));
    }

    @When("a GET request is sent to retrieve {word} contact-data")
    public void sendRetrieveContactDataRequest(String service) {
        String key = service.trim().toLowerCase();
        String url = switch (key) {
            case "profile" -> PROFILE + "/contact-data";
            case "score" -> SCORE + "/contact-data";
            case "assessment" -> ASSESSMENT + "/contact-data";
            default -> throw new IllegalArgumentException("Unknown service: " + key);
        };
        response = RestAssured.get(url);
    }

    @Then("the contact-data response status is {int} and contains expected structure")
    public void theContactDataResponseContainsExpectedStructure(int statusCode) {
        response.then()
                .statusCode(statusCode)
                .body("message", notNullValue())
                .body("contacts", notNullValue())
                .body("phones", notNullValue());
    }

    @Then("the contact-data message is {string}")
    public void theContactDataMessageIs(String message) {
        response.then()
                .body("message", equalTo(message));
    }

    @Then("the contact-data fields are:")
    public void theContactDataFieldsAre(io.cucumber.datatable.DataTable table) {
        List<String> row = table.row(1);
        if (row.size() < 3) {
            throw new IllegalArgumentException("Expected table with message, name and email");
        }
        String expectedMessage = row.get(0).trim();
        String expectedName = row.get(1).trim();
        String expectedEmail = row.get(2).trim();
        response.then()
                .body("message", equalTo(expectedMessage))
                .body("contacts.name", equalTo(expectedName))
                .body("contacts.email", equalTo(expectedEmail));
    }

    @Then("the contact-data phones are:")
    public void theContactDataPhonesAre(io.cucumber.datatable.DataTable table) {
        List<String> expectedPhones = table.row(0);
        if (expectedPhones.size() < 3) {
            throw new IllegalArgumentException("Expected at least 3 phone values in the table");
        }
        for (int index = 0; index < 3; index++) {
            String expectedPhone = expectedPhones.get(index).trim();
            response.then().body("phones[" + index + "]", anyOf(equalTo(expectedPhone), equalTo(Integer.valueOf(expectedPhone))));
        }
    }
}
