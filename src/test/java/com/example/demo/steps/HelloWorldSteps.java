package com.example.demo.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class HelloWorldSteps {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private ResponseEntity<String> response;

    @Given("the application is running")
    public void theApplicationIsRunning() {
        assertThat(port).isGreaterThan(0);
    }

    @When("I send a GET request to {string}")
    public void iSendAGetRequestTo(String path) {
        String url = "http://localhost:" + port + path;
        response = restTemplate.getForEntity(url, String.class);
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatus) {
        assertThat(response.getStatusCodeValue()).isEqualTo(expectedStatus);
    }

    @And("the response body should be {string}")
    public void theResponseBodyShouldBe(String expectedBody) {
        assertThat(response.getBody()).isEqualTo(expectedBody);
    }

    @Then("the response content type should contain {string}")
    public void theResponseContentTypeShouldContain(String expectedContentType) {
        assertThat(response.getHeaders().getContentType()).isNotNull();
        assertThat(response.getHeaders().getContentType().toString()).contains(expectedContentType);
    }
}
