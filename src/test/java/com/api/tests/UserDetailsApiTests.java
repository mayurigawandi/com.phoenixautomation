package com.api.tests;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static com.api.constants.Role.*;

import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;

public class UserDetailsApiTests {
	@Test
	public void userDetailsApiTest() throws IOException {
		Header authHeader = new Header("Authorization", AuthTokenProvider.getToken(SUP));
		given().baseUri(ConfigManager.readProperty("BASE_URI")).header(authHeader).contentType(ContentType.JSON).and()
		.log().uri().log().headers().log().method().when().get("/v1/userdetails").then().log().all()
		.statusCode(200).time(Matchers.lessThan(1000L)).body(JsonSchemaValidator
				.matchesJsonSchemaInClasspath("responseSchema/UserDetailsResponseSchema.json"));

	}

}
