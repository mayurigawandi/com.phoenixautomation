package com.api.utils;

import java.io.IOException;

import org.hamcrest.Matchers;

import static com.api.constants.Role.*;

import com.api.constants.Role;
import com.api.pojo.UserCredentials;

import io.restassured.RestAssured;

public class AuthTokenProvider {

	private AuthTokenProvider() {
	}

	public static String getToken(Role role) throws IOException {
		// TODO Auto-generated method stub
		// We are adding the main method to just how to get the token later covert it
		// into the helper method
		UserCredentials userCredentials = null;
		if (role == FD) { // this is for role based token providing. But now we will use the Roles
							// enumeration(Enume) that is never read like String
			userCredentials = new UserCredentials("iamfd", "password");
		} else if (role == SUP) {
			userCredentials = new UserCredentials("iamsup", "password");// Now this is also redueced the statement of
																		// role==Role.SUP into only SUP by import it
																		// staticallyso no need to use the enum name
		} else if (role == ENG) {
			userCredentials = new UserCredentials("iameng", "password");
		} else if (role == QC) {
			userCredentials = new UserCredentials("iameqc", "password");
		}

		String token = RestAssured.given().baseUri(ConfigManager.readProperty("BASE_URI"))
				.contentType(io.restassured.http.ContentType.JSON).body(userCredentials).when().post("/v1/login").then()
				.log().ifValidationFails().statusCode(200).body("message", Matchers.equalTo("Success")).extract().body()
				.jsonPath().getString("data.token");
		return token;
	}

}
