package api.tests;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import api.payloads.User_payload;
import api.requests.Requests;

public class Pet_store_UserTC {
	Faker faker;
	User_payload userpayload;
	String username;

	@BeforeClass
	public void setupData() {
		faker = new Faker();
		userpayload = new User_payload();
		userpayload.setId(faker.idNumber().hashCode());
		String username = faker.name().username();
		userpayload.setUsername(username);
		System.out.println(username);
		userpayload.setFirstname(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password());
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		userpayload.setUserStatus(1);

	}
	@Test(priority=1)
	public void  ValidateCreateUser() {
		Response post_response = Requests.createRequest(userpayload);
		post_response.then().log().all();
		Assert.assertEquals(post_response.getStatusCode(), 200);
	}
	@Test(priority=2)
	public void  validate_getUser()
	{
		username=this.userpayload.getUsername();
		System.out.println("User name="+username);
		Response get_response= Requests.getRequest(this.userpayload.getUsername());
		get_response.then().log().all();
		Assert.assertEquals(get_response.statusCode(), 200);				
	}

	@Test(priority=3)
	public void validate_update_user()
	{
		
		userpayload.setFirstname(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setUserStatus(0);
		Response update_response = Requests.update_Request(userpayload);
		Assert.assertEquals(update_response.statusCode(),200 );
				
	}

}
