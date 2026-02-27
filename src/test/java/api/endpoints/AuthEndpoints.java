package api.endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.ResourceBundle;

import static io.restassured.RestAssured.given;

public class AuthEndpoints {
    public static ResourceBundle getURL() {

        return ResourceBundle.getBundle("routes");

    }

    public static String generateToken() {

        String baseURL = getURL().getString("base_url");
        String authURL = getURL().getString("authURL");

        HashMap<String, String> UnPwd = new HashMap<>();
        UnPwd.put("username", "admin");
        UnPwd.put("password", "password123");

        Response response = given()
                .baseUri(baseURL)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(UnPwd)
                .when()
                .post(authURL);

        return response.jsonPath().getString("token");
    }


    }

















