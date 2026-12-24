public class LoginPage {
//    Liệt kê biến: thẻ trên login page
    String inputUsername;
    String InputPassword;
    String Loginbtn;

//    Hàm khởi tạo đối tượng
//    Gán giá trị cho các thuộc tính
//    Chức năng (AutomanceTest)
//    Thiết lập cài đặt mtrg để chạy test case
//     + browser nào
//    + Kích thước màn hình
//     + Device nào (desktop, android, ios,..)
//     + Chạy ngầm (CI pipeline) hay muốn tạo browser chạy test
//   Hàm khởi tạo không tham số
    public LoginPage()
    {
        System.out.println("Setup môi trường test");

    }
//    Hàm khởi tạo có tham số
    public LoginPage(String Username, String password)
    {
        System.out.println("Setup môi trường test");
        inputUsername = Username;
        InputPassword = password;
    }
    public void GotoPage ()
    {

        System.out.println("Go to login page");
    }
//    Tạo tham số username và password
    public void Login(String Username, String password)
    {
        System.out.println("Fill username: "+ Username);
        inputUsername = Username;
        System.out.println("Fill password: "+ password);
        InputPassword = password;
        System.out.println("Click login button" );
    }
//    Hàm kiểm tra giữa kết quả actual và expected
    public boolean Ket_qua()
    {
        System.out.println("Check login success");
        return true;
    }


}
