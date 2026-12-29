public class BasePage {
    private String Url;
    public BasePage (String url)
    {
        this.Url = url;
    }
    public void Open ()
    {
        System.out.println("Opening "+ Url);
    }
}
