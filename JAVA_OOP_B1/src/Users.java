public class Users {
    //Liệt kê các biến
    int ID;
    String full_name;
    String Email;
    String Password;

    //Liệt kê hàm
// Mặc định hàm đang ở ch độ private
//    Muốn dùng chỗ khác => chế độ public
    public void Xuat_thong_tin ()
    {
        System.out.println("ID: " + ID);
        System.out.println("Họ và tên : "+ full_name);
        System.out.println("Email: "+ Email);
        System.out.println("Mật khẩu: "+ Password);
    }
}
