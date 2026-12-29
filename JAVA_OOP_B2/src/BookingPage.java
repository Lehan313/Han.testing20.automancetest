public class BookingPage extends BasePage {
   private int pricePerNight;
   private int total;

    public BookingPage (String url)
    {
//        LUU Y: Khi ke thua class cha
//        =>> class con BAT BUOC phai ke thua ham khoi tao cua class cha
//        Super: ke thua cac ham cua class cha
        super(url);
    }
//    De truy cap cac attribute => Gan value, lay value
//    Dung ham trung gian (setter, getter) de tuong tac

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
//        Ham giup kiem tra du lieu truoc khi gan cho attribute
        if(pricePerNight >0)
            this.pricePerNight = pricePerNight;

    }
    public void booking (int nights)
    {
        if (nights>0)
            total = pricePerNight * nights;
    }
}
