package jira.requests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.ResponseValidations;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteIssue extends ResponseValidations {

	@BeforeTest
	public void setValues() {
		testCaseName 	= "Delete an issue";
		testNodes 		= "Delete";
		testDescription = "Delete an issue from Jira after verifying if it exists";
		category 		= "JiraTests";
		authors 		= "Mythili";
		excelName 		= "TC005";
	}
	
	@Test(dataProvider="fetchData")
	public void deleteIssue(String issue) {
			
		// Send request and store response
		Response response = 	
				RestAssured
				.given()
				.get("/2/issue/"+issue)
				.then()
				.extract().response();
		
	//	verifyResponseStatus(response, "OK");
		int statusCode = response.getStatusCode();
		
		if(statusCode == 200)
		{
			Response response1 = 	
					RestAssured
					.given().delete("/2/issue/"+issue)
					.then()
					.extract().response();
			System.out.println("Delete response"+response1.getStatusLine());
		} else
		{
			System.out.println("Issue does not exist."+issue);
		}
		
	}
	
}
