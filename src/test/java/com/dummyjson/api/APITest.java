package com.dummyjson.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.dummyjson.api.Services.AddToCartService;
import com.dummyjson.api.Services.SearchProductService;
import com.dummyjson.api.Services.UserService;
import com.dummyjson.api.base.BaseTest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class APITest extends BaseTest{
	
	/*
	 * @BeforeClass public void setup() { RestAssured.baseURI =
	 * "https://dummyjson.com"; }
	 */
	
	@Test
    public void testLoginMock() {
		
		String body ="{ \"username\": \"kminchelle\", \"password\": \"0lelplR\" }";
		
		UserService.Login(body)
		.then()
		.statusCode(201)
		.body("username", equalTo("kminchelle"))
		.body("id", notNullValue());
		}
	
	 @Test
	    public void testGetAllProducts() {
		 SearchProductService.searchProduct()
		 .then()
		 .statusCode(200) 
		 .body("products", not(empty())) 
		 .body("limit", notNullValue())
		 .body("skip", notNullValue())
		 .body("total", notNullValue());
	    }
	 
	 @Test
	    public void testAddProductToCart() {
	        String body = "{ \"userId\": 1, \"products\": [ { \"id\": 1, \"quantity\": 2 }, { \"id\": 2, \"quantity\": 3 } ] }";

	       AddToCartService.addTocart(body)
	        .then()
	            .statusCode(201)
	            .body("products", hasSize(2))
	            .body("total", greaterThan(0.0F));
	    }
	 
	 @Test
	    public void testAddProductToCartNegative() {
	        // Missing userId
	        String payloadMissingUser = "{ \"products\": [ { \"id\": 1, \"quantity\": 2 } ] }";

	        AddToCartService.addTocart(payloadMissingUser)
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
