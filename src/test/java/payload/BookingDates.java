package payload;

//class BookingDates we are creating bcz : BookingDates is custom datatype so whwnever we use BookingDates we must create class

public class BookingDates
{
     public String checkin;
     public String checkout;         // these 2 names match exactly as in json


    public BookingDates(String checkin, String checkout)
    {
        this.checkin=checkin;
        this.checkout=checkout;
    }

    //Below 2 methods These are required for serialization.//RestAssured uses Jackson internally.
    //Jackson converts Java object → JSON using getters.

    public String getCheckin()
    {
        return checkin;
    }

    public String getCheckout()
    {
        return checkout;
    }
}
