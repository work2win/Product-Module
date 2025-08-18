package com.work2win;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
public class VersionSteps {
	
	   @Autowired
	    private TestRestTemplate restTemplate;

	    private ResponseEntity<String> responseEntity;

	    @When("the client calls the GET {string} endpoint")
	    public void theClientCallsTheGETEndpoint(String endpoint) {
	        responseEntity = restTemplate.getForEntity(endpoint, String.class);
	    }

	    @Then("the client receives a status code of {int}")
	    public void theClientReceivesAStatusCodeOf(int statusCode) {
	        assertEquals(HttpStatus.valueOf(statusCode), responseEntity.getStatusCode());
	    }

	    @And("the response body contains {string}")
	    public void theResponseBodyContains(String expectedBody) {
	        assertTrue(responseEntity.getBody().contains(expectedBody));
	    }

}
