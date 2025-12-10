package com.dummyjson.api.Services;

import io.restassured.http.ContentType;
import com.dummyjson.api.endpoints.APIendpoints;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class UserService {
	
	public static io.restassured.response.Response Login(String body){
		return given().contentType(ContentType.JSON)
        .body(body)
        .post(APIendpoints.LOGIN);
	}
}
