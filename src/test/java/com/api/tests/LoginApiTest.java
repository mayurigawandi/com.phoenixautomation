package com.api.tests;

import com.api.utils.SpecUtil;

import static io.restassured.RestAssured.*;

import java.io.IOException;

import org.apache.http.entity.ContentType;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.api.pojo.UserCredentials;

public class LoginApiTest {
	static UserCredentials userCredentials = new UserCredentials("iamfd", "password");

	// static String requestBody="{\"email\": \"eve.holt@reqres.in\", \"password\":
	// \"cityslicka\"}";
	@Test
	public void loginApiTest() throws IOException {
		given().spec(SpecUtil.requestSpec(userCredentials)) //used the spec() method it accepts the requestSpecification which is created n SpecUtil
				.when()
				.post("/v1/login")
				.then().spec(SpecUtil.responseSpec())
				.body("message",Matchers.equalTo("Success"));


	}

}
