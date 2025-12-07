package com.dummyjson.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class APITest {
	
	@BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://dummyjson.com";
    }
	
	@Test
    public void testLoginMock() {
        given()
            .contentType(ContentType.JSON)
            .body("{ \"username\": \"kminchelle\", \"password\": \"0lelplR\" }")
        .when()
            .post("/users/add")
        .then()
            .statusCode(201)
            .body("username", equalTo("kminchelle"))
            .body("id", notNullValue());
    }
	
	 @Test
	    public void testGetAllProducts() {
	        given()
	            .get("/products")
	        .then()
	            .statusCode(200)
	            .body("products", not(empty()))
	            .body("limit", notNullValue())
	            .body("skip", notNullValue())
	            .body("total", notNullValue());
	    }
	 
	 @Test
	    public void testAddProductToCart() {
	        String payload = "{ \"userId\": 1, \"products\": [ { \"id\": 1, \"quantity\": 2 }, { \"id\": 2, \"quantity\": 3 } ] }";

	        given()
	            .contentType(ContentType.JSON)
	            .body(payload)
	        .when()
	            .post("/carts/add")	
	        .then()
	            .statusCode(201)
	            .body("products", hasSize(2))
	            .body("total", greaterThan(0.0F));
	    }
	 
	 @Test
	    public void testAddProductToCartNegative() {
	        // Missing userId
	        String payloadMissingUser = "{ \"products\": [ { \"id\": 1, \"quantity\": 2 } ] }";

	        given()
	            .contentType(ContentType.JSON)
	            .body(payloadMissingUser)
	        .when()
	            .post("/carts/add")
	        .then()
	            .statusCode(anyOf(is(400), is(404)));

	    }
	 
	 @Test
	    public void testSearchProducts() {
	        given()
	            .get("/products/search?q=laptop")
	        .then()
	            .statusCode(200)
	            .body("products", not(empty()))
	            .body("products[0].category", containsStringIgnoringCase("laptop"));
	    }
}
