package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetAndPost {
	@Test
	public void testGet() {
		baseURI="https://api.restful-api.dev";
		given().
		    get("/objects").
		    then().
		    statusCode(200).
		    body("[3].name",equalTo("Apple iPhone 11, 64GB")).
		    body("name",hasItems("Apple iPhone 11, 64GB"));
		
	}

}
