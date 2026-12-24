import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
// Tạo đối tượng User
//    Users user1 = new Users();
//    user1.ID = 12012;
//    user1.full_name = "Lê Văn A";
//    user1.Email = "levana@gmail.com";
//    user1.Password = "123456";
//    System.out.println("Thông tin user đã nhập ");
//     user1.Xuat_thong_tin();
//     giả lập class chuyên để test
//        LoginPage loginpage = new LoginPage();
//        loginpage.GotoPage();
//        loginpage.Login("admin","123456");
//        System.out.println(loginpage.Ket_qua());
//Giả lập class đăng kí
//        RegisterPage registerPage = new RegisterPage();
//        registerPage.GotoRegisterpage();
//        registerPage.Register("admin123","123456","123456 ","Lê VĂn A", "levana@gmail.com");
//        System.out.println(registerPage.Kiem_tra_KQ());

        System.out.println("======================");
        LoginTest loginTest = new LoginTest();
        loginTest.TestLoginSuccess();
    }
}