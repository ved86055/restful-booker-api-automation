package api.endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payload.BookingPayload;

import java.util.ResourceBundle;

import static io.restassured.RestAssured.given;


public class BookingEndpoints {

    public static ResourceBundle getURL() {
        ResourceBundle routes = ResourceBundle.getBundle("routes");
        return routes;

    }


    public static Response create_booking(BookingPayload payload) {
        String baseURL = getURL().getString("base_url");
        String createbookingURL = getURL().getString("create_bookingURL");

        Response response = given()
                .baseUri(baseURL)
                .log().all()
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")   //
                .body(payload)
                .when()
                .post(createbookingURL);

        return response;
    }

    public static Response get_booking(String bookingid) {
        String baseURL = getURL().getString("base_url");
        String getbookingURL = getURL().getString("get_bookingURL");

        Response response = given()
                .pathParam("id", bookingid)
                .baseUri(baseURL)
                .header("Accept", "application/json")


                .when()
                .get(getbookingURL);
        System.out.println("generated id is" + bookingid);

        return response;

    }

    public static Response update_booking(String id, BookingPayload payload) {

        String baseURL = getURL().getString("base_url");
        String updatebookingURL = getURL().getString("update_bookingURL");

        return given()
                .baseUri(baseURL)
                .auth().preemptive().basic("admin", "password123")
                .contentType(ContentType.JSON)
                .pathParam("id", id)
                .body(payload)
                .when()
                .put(updatebookingURL);
    }


    public static Response delete_booking(String token, String id)
    {
        String baseURL = getURL().getString("base_url");
        String deletebookingURL = getURL().getString("delete_bookingURL");

        return given()
                .baseUri(baseURL)
                .cookie("token", token)
                .pathParam("id", id)
                .when()
                .delete(deletebookingURL);
    }


























}
