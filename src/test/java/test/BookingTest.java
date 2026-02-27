package test;

import api.endpoints.BookingEndpoints;
import com.github.javafaker.Faker;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payload.BookingDates;
import payload.BookingPayload;
import utilities.BaseClass;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class BookingTest extends BaseClass {
    static int bookingid;


    BookingPayload payload;


    @BeforeClass
    public void setUpData() {


        payload = new BookingPayload();

        payload.setFirstname("ved");
        payload.setLastname("shinde");
        payload.setAdditionalneeds("POPCORN & samosa");
        payload.setDepositpaid(true);
        payload.setTotalprice(300);
        BookingDates dates = new BookingDates("2026-03-03", "2026-04-05");
        payload.setBookingdates(dates);

    }

    @Test(priority = 1)
    public void testCreatebooking() throws InterruptedException {


        Response response = BookingEndpoints.create_booking(payload);
        Thread.sleep(2000);

        response.then().log().all();
        Assert.assertEquals(response.statusCode(), 200);
        response.then().header("Content-Type", containsString("application/json"));

        bookingid = response.jsonPath().getInt("bookingid");   // 👈 ADD THIS
        System.out.println("Generated id is " + bookingid);
    }


    @Test(priority = 2)
    public void getbooking() throws InterruptedException {
        Thread.sleep(2000);

        Response response = BookingEndpoints.get_booking(String.valueOf(bookingid));
        response.then().log().all();
        Assert.assertEquals(response.statusCode(), 200);
        response.then().header("Content-Type", containsString("application/json"));

    }



}
