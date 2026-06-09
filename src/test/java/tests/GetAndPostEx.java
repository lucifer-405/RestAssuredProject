package tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

public class GetAndPostEx {
	
	//@Test
	public void testGet() {
		baseURI="https://api.restful-api.dev";
		given().
		get("/objects").
		then().
		statusCode(200).
		body("[3].name",equalTo("Apple iPhone 11, 64GB"));
		
		
	}
	
	
	@Test
	public void testpost() {
		
		
		JSONObject request =new JSONObject();
		
		
		request.put("year","2019");
		request.put("price","1849.99");
		request.put("CPU model","Intel Core i9");
		request.put("Hard disk size","1 TB");
		System.out.println(request.toJSONString());
		baseURI="https://api.restful-api.dev";
		
		given().
		header("Content-Type","application/json").
		contentType(ContentType.JSON).
		accept(ContentType.JSON).
		body(request.toJSONString()).
		when().
		post("/objects").
		then().
		statusCode(201).
		log().all();
		
		
		
		
	}

}



