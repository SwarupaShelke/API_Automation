package com.dummyjson.api.Services;

import static io.restassured.RestAssured.given;

import com.dummyjson.api.endpoints.APIendpoints;

import io.restassured.http.ContentType;

public class AddToCartService {
	
	public static io.restassured.response.Response addTocart(String body) {
	return given()
    .contentType(ContentType.JSON)
    .body(body)
    .when()
    .post(APIendpoints.ADDTOCART);	
	}
}
