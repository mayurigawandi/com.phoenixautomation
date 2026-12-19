package com.api.tests;

import static io.restassured.RestAssured.*;

import java.io.IOException;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;

public class MasterApiTest {
	@Test
	public void verifyMasterApiTest() throws IOException {
		given()
		.baseUri(ConfigManager.readProperty("BASE_URI"))//baseuri is helper method 
		.header("Authorization",AuthTokenProvider.getToken(Role.FD))//raw header
		.contentType(ContentType.JSON)
		.and()//just readability conjuction
		.log().uri()//log our request section uri
		.log().headers()
		.log().method()
		.when()//its our action
		.post("/v1/master")//for post request default content type as application/formencoded
		.then()//validatable response means something can be asserted 
		.log()
		.all()
		.statusCode(200)
		.time(Matchers.lessThan(1000L))//L means long value
		.body("message", Matchers.equalTo("Success"))//message key storing the value as success or not
		.body("data", Matchers.notNullValue())
		.body("data",Matchers.hasKey("mst_oem"))
		.body("data", Matchers.hasKey("mst_model"))
		.body("$",Matchers.hasKey("data"))//$ is used for the outer whole bigger json 
		.body("data.mst_oem.size()",Matchers.equalTo(2))
		.body("data.mst_model.size()",Matchers.greaterThan(0))
		.body("data.mst_oem.id", Matchers.everyItem(Matchers.notNullValue()))//all the id in json array of mst_oem
		.body("data.mst_oem.name", Matchers.everyItem(Matchers.notNullValue()))//all the name in json array of mst_oem
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("responseSchema/masterApiResponseSchema-FD.json"))
		;
	}
	
	@Test
	public void invalidTokenMasterApiTest() throws IOException
	{
		given()
		.baseUri(ConfigManager.readProperty("BASE_URI"))//baseuri is helper method 
		.header("Authorization","")//raw header
		.contentType(ContentType.JSON)
		.and()//just readability conjuction
		.log().uri()//log our request section uri
		.log().headers()
		.log().method()
		.when()//its our action
		.post("/v1/master")//for post request default content type as application/formencoded
		.then()//validatable response means something can be asserted 
		.log()
		.all()
		.statusCode(401)
		;
	}

}
