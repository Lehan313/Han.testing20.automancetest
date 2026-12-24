public class BaseTest {
//    Thuộc tính chung
    String browser;
    String browserWait;


    public BaseTest(){
        System.out.println("Set up môi trường test");
        System.out.println("Set up Browser");
        System.out.println("Setup Browser Wait");
        System.out.println("Setup Driver");
        System.out.println("Kích thước màn hình ");
        browser = "Chrome";
        browserWait = "60";
    }
    public void Hightlight (String element){
        System.out.println("HightLight: "+element);
    }
// Chụp màn hình qua mỗi step thu được
    public void ScreenShot (String name)
    {
        System.out.println("ScreenShot: "+ name);
    }
//    Sau khi chạy xong testcase thì phải clear môi trường
    public void tearDown()
    {
        System.out.println("TearDown");
    }
}
