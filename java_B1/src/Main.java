import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //tên main không được sửa
    //vì đây là nơi java chạy code
    public static void main(String[] args) {
        // Đây là comment code
        // java sẽ không đi qua những comment code này
        // Làm quen việc in dữ liệu ra màn hình terminal
        System.out.println("Tôi tên là HAN");
        System.out.println("hello world");
        // 1.Học về khai báo biến
        // Số (Số nguyên, số thực, chuỗi, kí tự)
        // <Kiểu dữ liệu> <Tên biến>;
        //<Kiểu dữ liệu> <Tên biến> = <Giá trị mặc định>;
//        int soTestcase = 10;
//        String ten = "Nguyễn Văn A";
//        double Thoi_gian = 10.5;
//        boolean isTrue = true;
//        System.out.println(soTestcase);
//        System.out.println(ten);
//        System.out.println(Thoi_gian);
//        System.out.println(isTrue);
        // Khai báo ép kiểu
        // Số thực => số nguyên
        int a = (int) 10.5;
        // chuỗi => số
        int timeout = Integer.parseInt("10");
        // Số => chuỗi
        String num = String.valueOf(10);
        // Hằng số - biến lưu trữ giá trị không đổi
        // Lưu trữ đường dẫn URL, TIMEOUT, USERNAME,TOKEN, ...
        final String BASE_URL = "https://demo5.cybersoft.edu.vn";
        //Bài tập tạo biến Chuột - 150000 - true
        String ten_san_pham = "Chuột";
        int gia_san_pham = 150000;
        boolean isThanhToan = true;
        //  System.out.println(ten_san_pham+ "-" + gia_san_pham + "-" + isThanhToan);
        // Nhập dữ liệu từ bàn phím
        //=> Scanner
        //B1: Tạo đối tượng Scanner
        Scanner scanner = new Scanner(System.in);
        // Nhập dữ liệu từ bàn phím => label, thông báo cho user biết là nhập gì
//        System.out.println("Mời bạn nhập số: ");
//        int number1 = Integer.parseInt(scanner.nextLine());
//        System.out.println("Số bạn đã nhập " +  number1);
//        System.out.println("Mời bạn nhập họ tên: ");
//        String name = scanner.nextLine();
//        System.out.println("Họ và tên đã nhập " + name);
//        //LƯU Ý: Nếu vừa nhập số vừa nhập chữ trong biến Scanner thì dùng
//        //Nextline()
//        // Nếu kiểu dữ liệu khác phải chuyển đổi về kiểu String rồi mới code
//        // VD: Integer.parseInt(scanner.nextline())
//        //     Double.parseDouble(scanner.nextline())
//        System.out.println("Mời bạn nhập số thực: ");
//        double number2 = Double.parseDouble(scanner.nextLine());
//        System.out.println("Số Thực mà bạn đã nhập: "+ number2);
        // Toán tử và gán biến
        int num1 = 10;
        int num2 = 5;
        // cách 1: Tạo biến sum
        int sum = num1 + num2;
        System.out.println("Tổng 2 số a và b là: " + sum);
        //cách 2 cộng trực tiếp không qua biến khác
        System.out.println("Tổng 2 số a và b là: " + (num1 + num2));
        num1 += 1; //num1 = num1 + 1
        num1++; //num1 = num1 + 1
        ++num1; //num1 = num1 + 1
        //VD: khác nhau giữa num++ và ++num
        int num3 = 10;
        int num4 = num3++; // Gán giá trị num3(10) cho num4(10), tăng num3 => num3 = 11
        System.out.println(num3);
        System.out.println(num4);
        int num5 = ++num3; //Tăng num3 lên 1 đơn vị sau đó mơi gán giá trị đó cho num5
        //Phép trừ là tương tự
        // LƯU Ý: Phép nhân, phép chia sẽ không có **, //, %%
        // num7*= 2, num7 /= 2, num7%= 2 => Đúng
//     Phép toán logic
        int expected = 200;
        int actual = 404;
        boolean result1 = expected == actual; //false
        boolean result2 = expected != actual; //true
        //LƯU Ý: CÁC PHÉP TOÁN SO SÁNH LUÔN ĐI KÈM VỚI CONDITION STATEMENT VÀ
        // TOÁN TỬ BA NGÔI (BẢN RUT GỌN CỦA IF - ELSE)
        // Nối nhiều điều kiện (&&, ||)
        //&& (VÀ): Chỉ TRUE khi các điều kiện đều là TRUE
        // || (HOẶC): CHỈ FALSE khi các điều kiện đều là FALSE
        // ! (phủ định) => làm gọn code (if(expected == false) = if(!expected))

//      if-else statement
        // Kiểm tra tính chẵn lẻ của một số nguyên
        Scanner scanner1 = new Scanner(System.in);
        Chan_le(scanner1);
//  2: Xếp loại học lực của học sinh dựa vào điểm trung bình
        //9<= đtb<=10 =>GIỎI
        // 8<= dtb<9 => KHÁ
        // 6.5 <= dtb <8 => TRUNG BÌNH
        // dtb < 5 => YEU
        // C1: Dùng if - else
        // C2: Dùng case - switch
        Xep_loai(scanner1);
//        //c2: Dùng case switch
//        if (dtb < 0 || dtb > 10) {
//            System.out.println("Điểm không hợp lệ! Vui lòng nhập từ 0 đến 10.");
//        } else {
//            // Quy đổi điểm sang mức số nguyên để dùng với switch:
//            // 10: >= 9.0 | 9: 8.0 - 8.9 | 8: 7.0 - 7.9 | 7: 6.5 - 6.9 | 6: 5.0 - 6.4 | 5: < 5.0
//            int mucDiem;
//            if (dtb >= 9.0) {
//                mucDiem = 10;
//            } else if (dtb >= 8.0) {
//                mucDiem = 9;
//            } else if (dtb >= 7.0) {
//                mucDiem = 8;
//            } else if (dtb >= 6.5) {
//                mucDiem = 7;
//            } else if (dtb >= 5.0) {
//                mucDiem = 6;
//            } else {
//                mucDiem = 5;
//            }
//
//            switch (mucDiem) {
//                case 10:
//                    System.out.println("XUẤT SẮC"); // Hoặc "Học sinh xuất sắc" theo comment đầu bài
//                    break;
//                case 9:
//                    System.out.println("GIỎI");
//                    break;
//                case 8:
//                    System.out.println("GIỎI");
//                    break;
//                case 7:
//                    System.out.println("KHÁ");
//                    break;
//                case 6:
//                    System.out.println("TRUNG BÌNH"); // Khoảng 5.0 - 6.4 nếu cần tách riêng
//                    break;
//                case 5:
//                    System.out.println("TRUNG BÌNH");
//                    break;
//                default:
//                    System.out.println("Không xác định");
//                    break;
//            }
//        }


      //  bài 3: tìm số lớn nhất trong 3 số nguyên tự nhập
       //  Gán 1 số bất kì làm số "lớn nhất"
        //nếu số đang xét
        int max = Tim_max(scanner1);
        System.out.println("Số lớn nhất là số " + max);

        // VIết hàm
        // Trong hàm main có quá nhiều dòng code, muốn chạy dòng code nào phải cmt code ở chỗ khác,..
        //=> phức tạp và khó đọc => tách nhỏ thành từng hàm riêng
        //CÚ PHÁP: <Phạm vi truy cập: public(Hay dùng), private,protected> <Kiểu dữ liệu> <Ten hàm> <>
    }
    String browser = "Chrome";
//   switch (browser) {
//        case "Chrome":
//            System.out.println("Mở Chrome");
//            break;
//        case "firefox":
//            System.out.println("Mở Firefox");
//            break;
//        default:
//            System.out.println("Không hỗ trợ");
//    }
    // Bài 1: Viết ha cho kiểm tra tính chẵn lẻ của một số nguyên
    //Nguyên tắc mô hình 3 khối
    //input - process - output
    //input: songuyen => int Songuyen => Tham số của hàm
    // output: Tùy vào yêu cầu
    // - in true/false => boolean => Kiểu dữ liệu hàm
    // - in thông báo => void
    //Process: Kiểm tra số chẵn = % 2 =0
    //          Ngược lại là số lẻ
    public static void Chan_le(Scanner scanner1) {

        System.out.print("Nhập số nguyên cần kiểm tra: ");
        int number = scanner1.nextInt();

        if (number % 2 == 0) {
            System.out.println("Số " + number + " là số chẵn");
        } else {
            System.out.println("Số " + number + " là số lẻ");
        }
    }

    // Tìm số lớn nhất trong 3 số
    public static int Tim_max(Scanner scanner1) {
        System.out.print("Nhập số thứ nhất: ");
        int so1 = scanner1.nextInt();

        System.out.print("Nhập số thứ hai: ");
        int so2 = scanner1.nextInt();

        System.out.print("Nhập số thứ ba: ");
        int so3 = scanner1.nextInt();
        int max = so1;
        if (so2 > max) {
            max = so2;
        }
        if (so3 > max)
            max = so3;
        return max;
    }
    //bài 3: Xếp loại học lực
    // input: double
    public static double Xep_loai (Scanner scanner1)
    {
        System.out.println("Nhập điểm trung bình của học sinh: ");
        double dtb = scanner1.nextDouble();
        if(9<= dtb && dtb <=10){
            System.out.println("Học sinh xuất sắc");
        } else if (8<= dtb && dtb <9 ) {
            System.out.println("Học sinh giỏi");
        } else if (6.5 <= dtb && dtb <8) {
            System.out.println("Học sinh khá");
        }
        else
        {
            System.out.println("Học sinh trung bình");
        }
        return dtb;
    }

// Sử dụng Switch - Case

}

