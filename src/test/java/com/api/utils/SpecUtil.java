package com.api.utils;

import java.io.IOException;

import org.hamcrest.Matchers;

import com.api.constants.Role;
import com.api.pojo.UserCredentials;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecUtil {

	public static RequestSpecification requestSpec() throws IOException {
		RequestSpecification request=new RequestSpecBuilder()
		.setBaseUri(ConfigManager.readProperty("BASE_URI"))
		.setAccept(ContentType.JSON)
		.setContentType(ContentType.JSON)
		.log(LogDetail.URI)
		.log(LogDetail.METHOD)
		.log(LogDetail.HEADERS)
		.log(LogDetail.BODY)
		.build();
		return request;
					
	}
	
	public static RequestSpecification requestSpec(Object payload) throws IOException {
		RequestSpecification request=new RequestSpecBuilder()
		.setBaseUri(ConfigManager.readProperty("BASE_URI"))
		.setAccept(ContentType.JSON)
		.setContentType(ContentType.JSON)
		.setBody(payload)
		.log(LogDetail.URI)
		.log(LogDetail.METHOD)
		.log(LogDetail.HEADERS)
		.log(LogDetail.BODY)
		.build();
		return request;
					
	}
	
	//This is the method for set header with authorization 
	public static RequestSpecification requestSpecWithAuth(Role role) throws IOException {
		RequestSpecification request=new RequestSpecBuilder()
		.setBaseUri(ConfigManager.readProperty("BASE_URI"))
		.setAccept(ContentType.JSON)
		.setContentType(ContentType.JSON)
		.addHeader("Authorization", AuthTokenProvider.getToken(role))
		.log(LogDetail.URI)
		.log(LogDetail.METHOD)
		.log(LogDetail.HEADERS)
		.log(LogDetail.BODY)
		.build();
		return request;
					
	}
	
	public static ResponseSpecification responseSpec() {
		ResponseSpecification responseSpecification =new ResponseSpecBuilder()
				.expectContentType(ContentType.JSON)
				.expectStatusCode(200)
				.expectResponseTime(Matchers.lessThan(1000L))
				.log(LogDetail.ALL)
				.build();
		return responseSpecification;
	}
	
	//This method is for not checking the content type and invalid status code 
	public static ResponseSpecification responseSpec_TEXT(int statusCode) {
		ResponseSpecification responseSpecification =new ResponseSpecBuilder()
				.expectStatusCode(statusCode)
				.expectResponseTime(Matchers.lessThan(1000L))
				.log(LogDetail.ALL)
				.build();
		return responseSpecification;
	}
	
	
}
