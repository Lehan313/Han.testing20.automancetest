import java.util.Objects;

public class RegisterPage {
    String InputTaikhoan;
    String Input_matkhau;
    String Input_nhaplaiMK;
    String Full_name;
    String Input_email;
    String Button_register;
    private boolean isRegistered = false;
    public void GotoRegisterpage ()
    {
        System.out.println("Go to register page ");
    }
    public void Register (String taikhoan, String matkhau, String nhaplaiMK, String Hovaten, String email)
    {
        System.out.println("Nhập tài khoản đăng kí "+ taikhoan);
        InputTaikhoan= taikhoan;
        System.out.println("Nhập mật khẩu tài khoản: "+ matkhau);
        Input_matkhau = matkhau;
        System.out.println("Nhap lại mật khẩu: "+ nhaplaiMK);
        Input_nhaplaiMK = nhaplaiMK;
//       !Objects.equals(matkhau, nhaplaiMK)
        if (nhaplaiMK != matkhau) {
            System.out.println("Mật khẩu nhập lại không khớp!!! Vui lòng nhập lại");
            return;
        }
        System.out.println("Nhập họ và tên đăng kí: "+ Hovaten);
        Full_name = Hovaten;
        System.out.println("Nhập email đăng kí "+ email);
        Input_email = email;
        System.out.println("Nhấn button đăng kí ");
        Button_register = "Click";
        isRegistered = true;
    }
    public boolean Kiem_tra_KQ ()
    {
        System.out.println("Kiểm tra thông tin đăng kí ");
        return isRegistered;
    }
}
