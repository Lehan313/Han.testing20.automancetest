public class LoginTest extends BaseTest{

    public void TestLoginSuccess ()
    {
//        LƯU Ý: VÌ CHƯA APPLY SELENIUM
//        GỌI KHỞI TẠO CỦA CLASS CHA

        LoginTest loginTest = new LoginTest();
        LoginPage loginPage = new LoginPage();
        loginPage.GotoPage();
        loginPage.Login("admin","12345");
//        hàm Screenshot là của class cha
        ScreenShot("Login");
        System.out.println(loginPage.Ket_qua());
        loginTest.tearDown();;
    }
}
