//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//Gia lap class main là class test
        BookingPage bookingPage = new BookingPage("http://demo5.com/booking");
        bookingPage.Open();
        bookingPage.setPricePerNight(300000);
        bookingPage.booking(2);

//        Kiem tra giua actual va expected
        int actual = bookingPage.getTotal();
        if(actual==600000)
        {
            System.out.println("Test pass");
        }
        else {
            System.out.println("Test failed");
        }

    }
}