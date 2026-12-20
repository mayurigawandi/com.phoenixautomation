package com.api.tests;

import static io.restassured.RestAssured.*;

import java.io.IOException;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;

import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class CountApiTest {
	@Test
	public void verifyCountTest() throws IOException {
		given().baseUri(ConfigManager.readProperty("BASE_URI"))
		.header("Authorization", AuthTokenProvider.getToken(Role.FD)).and().log().uri().log().headers().log()
		.method().when().get("/v1/dashboard/count").then().log().all().statusCode(200)
		.time(Matchers.lessThan(1000L)).body("message", Matchers.equalTo("Success"))
		.body("data", Matchers.notNullValue()).body("data.size()", Matchers.equalTo(3))// check the size of the
		// data array is 3
		.body("data.count", Matchers.everyItem(Matchers.greaterThanOrEqualTo(0)))// check the count value is
		// greater that or equal to
		// 0
		.body("data.label", Matchers.everyItem(Matchers.not(Matchers.blankOrNullString())))// the label should
		// not be null or
		// blank string
		.body("data.key",
				Matchers.containsInAnyOrder("pending_for_delivery", "created_today", "pending_fst_assignment"))// the
		// key
		// value
		// shsould
		// from
		// this
		// 3
		// or
		// not
		// check
		.body(matchesJsonSchemaInClasspath("responseSchema/CountApiResponseSchema-FD.json"))// import statically
		;
	}

	@Test
	public void countApiTest_missingAuthToken() throws IOException {
		given().baseUri(ConfigManager.readProperty("BASE_URI")).and().log().uri().log().headers().log().method().when()
		.get("/v1/dashboard/count").then().log().all().statusCode(401);

	}

}
