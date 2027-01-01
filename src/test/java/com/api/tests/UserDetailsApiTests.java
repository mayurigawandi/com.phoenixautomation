package com.api.tests;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static com.api.constants.Role.*;

import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;

public class UserDetailsApiTests {
	@Test
	public void userDetailsApiTest() throws IOException {

		given().spec(SpecUtil.requestSpecWithAuth(FD)).when().get("/v1/userdetails").then()
				.spec(SpecUtil.responseSpec()).body(JsonSchemaValidator
						.matchesJsonSchemaInClasspath("responseSchema/UserDetailsResponseSchema.json"));

	}

}
