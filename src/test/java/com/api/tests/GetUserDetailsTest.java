package com.api.tests;

import java.io.IOException;

import org.hamcrest.Matcher.*;
import org.testng.annotations.Test;

import com.api.utils.ConfigManager;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class GetUserDetailsTest {
	
	@Test()
	public void getUserDetails() throws IOException {
	RestAssured.given()
			.baseUri(ConfigManager.readProperty("BASE_URI"))
			.when()
			.log().uri()
			.log().headers()
			.log().params()
			.log().body()
			.get("/users/2")
			.then()
			.log()
			.all()
			.statusCode(200);
	//System.out.println(response.asString());
	
	}

}
