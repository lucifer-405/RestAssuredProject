package tests;

//import java.net.http.HttpResponse.ResponseInfo;


import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
//import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class TestsEx {
	@Test
	public void test_1() {
		
		Response response =get("https://api.restful-api.dev/objects");
		System.out.println(response.getStatusCode());
		System.out.println(response.getTime());
		
		System.out.println(response.getBody().asString());
		System.out.println(response.getStatusLine());
		int status =response.getStatusCode();
		Assert.assertEquals(status, 200);
	
		
		

}
	
	@Test
	public void Test_2() {
		baseURI="https://api.restful-api.dev";

		given().
		   get("/objects").
		then().
		   statusCode(200).
		body("[1].id",equalTo("2"));
		
	}

		
	
}