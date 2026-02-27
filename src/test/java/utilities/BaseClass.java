package utilities;
import io.restassured.RestAssured;


import api.endpoints.AuthEndpoints;
import org.testng.annotations.BeforeClass;


public class BaseClass
{
    protected String token;


    @BeforeClass
        public void setUpToken()
        {
            RestAssured.baseURI="https://restful-booker.herokuapp.com";
            RestAssured.useRelaxedHTTPSValidation();
            token=AuthEndpoints.generateToken();

        }
}
