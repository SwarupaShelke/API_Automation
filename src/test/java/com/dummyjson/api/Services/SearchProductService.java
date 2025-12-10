package com.dummyjson.api.Services;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import com.dummyjson.api.endpoints.APIendpoints;

import io.restassured.http.ContentType;

import static org.hamcrest.MatcherAssert.assertThat;

public class SearchProductService {
	
	public static io.restassured.response.Response searchProduct() {
		return given().contentType(ContentType.JSON).get(APIendpoints.SEARCH);
	}

}
