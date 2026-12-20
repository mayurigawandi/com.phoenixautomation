package com.api.tests;

import com.api.utils.ConfigManager;

import static io.restassured.RestAssured.*;

import java.io.IOException;

import org.apache.http.entity.ContentType;
import org.testng.annotations.Test;

import com.api.pojo.UserCredentials;

public class LoginApiTest {
	static UserCredentials userCredentials = new UserCredentials("iamfd", "password");

	// static String requestBody="{\"email\": \"eve.holt@reqres.in\", \"password\":
	// \"cityslicka\"}";
	@Test
	public void loginApiTest() {
		try {
			String token = given().baseUri(ConfigManager.readProperty("BASE_URI")).contentType("application/json")
					.body(userCredentials).log().uri()// log our request section uri
					.log().headers().log().method().log().body().when().post("/v1/login").then().log().all().extract()
					.body().jsonPath().getString("token");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
