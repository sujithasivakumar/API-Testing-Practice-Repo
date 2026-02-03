package api.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import api.payloads.User_payload;
import api.requests.Requests;
import api.utilities.dataProviders;
import io.restassured.response.Response;

public class dataprovider_tests {
	
	User_payload payload= new User_payload();
	
	@Test(priority=1,dataProvider="Data", dataProviderClass=api.utilities.dataProviders.class)
	public void Test_postUser( int id, String username, String firstname,
			String lastName, String email, String password,String phone, int userStatus)
	{		
	
		payload.setId(id);
		payload.setFirstname(firstname);
		payload.setLastName(lastName);
		payload.setEmail(email);
		payload.setUsername(username);
		payload.setPassword(password);
		payload.setPhone(phone);
		payload.setUserStatus(userStatus);		
		Response post_response= Requests.createRequest(payload);
		Assert.assertEquals(post_response.statusCode(), 200);		
	}

}
