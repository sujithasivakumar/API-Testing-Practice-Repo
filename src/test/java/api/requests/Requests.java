package api.requests;
import api.payloads.*;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Requests {
	
	public static ResourceBundle get_endpoints()
	{
		ResourceBundle endpoints =  ResourceBundle.getBundle("routes");
		return endpoints;
		
		
	}
	
	public static Response createRequest(User_payload payload)
	{
		/**
		 *       Can use this
		 * ResourceBundle endpoint= get_endpoints();
		String post_url=endpoint.getString("post_request");
		         or below one
		**/
				
		String post_url= get_endpoints().getString("post_request") ;
		Response res= given()
				.contentType("application/json")
				.accept(ContentType.JSON)
				.body(payload)
				.when()
				.post(post_url);
		return res;
		
	}
	
	public static Response getRequest(String Username)
	{
		String get_url = get_endpoints().getString("get_request") ;
		Response get_response= given()
				.pathParam("username",Username )
				.when()
				.get(get_url);
		
	  return get_response;
	}
	
	public static Response update_Request(User_payload payload)
	{
		String update_url= get_endpoints().getString("update_request");
		Response update_response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", payload.getUsername())
				.body(payload)
				.when()
				.put(update_url);
		return update_response;
		
	}

}
