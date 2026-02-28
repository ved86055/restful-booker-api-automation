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


    Faker fr;
    BookingPayload payload;


    @BeforeClass
    public void setUpData() {


        fr=new Faker();

        payload = new BookingPayload();

        payload.setFirstname(fr.name().firstName());
        payload.setLastname(fr.name().lastName());
        payload.setAdditionalneeds("POPCORN & samosa& coke");
        payload.setDepositpaid(true);
        payload.setTotalprice(fr.number().numberBetween(234,567));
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
    @Test(priority = 3)

    public void updatebooking() throws InterruptedException {
        Thread.sleep(3000);
        Response response =
                BookingEndpoints.update_booking(String.valueOf(bookingid), payload);
        response.then().log().all();
        Assert.assertEquals(response.statusCode(), 200);

    }
    @Test(priority = 4)
    public void deletebooking() throws InterruptedException {
        Thread.sleep(3000);
        Response response =
                BookingEndpoints.delete_booking(token,String.valueOf(bookingid));
        Assert.assertEquals(response.statusCode(), 201);


    }

    @Test(dependsOnMethods = "deletebooking")
    void verifyDeletion()
    {
        Response responseafterdeletion =
                BookingEndpoints.get_booking(String.valueOf(bookingid));

        responseafterdeletion.then()
                .log().all()
                .statusCode(404);
    }



}
