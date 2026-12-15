import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Vòng lặp
        //For (Khuyên dùng cho automance test), while, do ... while
        //b1: Điều kiện bắt đầu lòng lặp
        //b2: Tìm điều kiện kết thúc vòng lặp (QUAN TRỌNG)
        //b3: Bước nhảy để tiến tới điều kiện dừng (QUAN TRỌNG)
        // For(<ĐK bắt đầu vòng lặp> ; <Điều kiện dừng> ; <Bước nhảy>){
        // Code ở đây
        // }

        //BÀi 1: In các số từ 1 đến 50
        // có biến i chạy xuyên suot vòng lặp
        //
        Printnumber();

        //Bài 2: Tính tổng các số từ 1 đến 50
        Sumnumber();

        // Tính tổng các số chẵn từ 1 đến 100
        Tong_so_chan();

        //In bảng cữu chương bất kì (n:2=>9)
        In_bang_cuu_chuong();

        //    Mảng - ARRAY
        int [] arr = {4,1,5,8,9,10};
        //BT1: In các số trong mảng
        System.out.println("Bài tập in các số trong mảng");
        for (int i = 0;i < arr.length; i++)
        {
            System.out.println("Số trong mảng "+ arr[i]);
        }
        System.out.println("-----------------------------------");
//        Bt2: In các số chẵn trong mảng
        System.out.println("Bài tập in các số chẵn trong mảng");
        System.out.println( "số chẵn trong mảng: ");
        for (int i = 0; i<arr.length;i++)
        {
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]);
            }
        }
        System.out.println("-----------------------------------");
        //BT3: tìm số lớn nhất trong mảng
        int max = arr[0];
        for (int i = 1; i< arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }

        }
        System.out.println("Số lớn nhất trong mảng là:" + max);
        System.out.println("-----------------------------------");
        // Bài 4: Đảo ngược mảng
        System.out.println("Mảng đảo ngược là: ");
        for(int i = arr.length -1 ; i >=0; i--)
        {
            System.out.println(arr[i]);
        }
        System.out.println("-----------------------------------");
//        Bài 5: Sắp xếp mảng theo hướng tăng dần giá trị
//        C1: for lồng
//        C2: Dùng thư viện java hỗ trợ sắp xếp (Arrays)
//        => Sort()
//        LƯU Ý: Hàm sort sẽ thay đổi vị trí các phần tử của mảng
//        KHUYÊN: sao chep mảng mới rồi sử dụng =>copyOf
//        Sao chép bao nhiêu phần tử của mảng cũ
        int [] copyArr ;
        copyArr= Arrays.copyOf(arr,arr.length);
        Arrays.sort(copyArr);
//        In các phần tử của mảng copyArr => toString()
        System.out.println("Mảng đã đảo ngược : "+Arrays.toString(copyArr));
//        Load dữ liệu từ file csv, excel vào java
//        Hiểu cách lưu trữ đối tượng vào java => object, json
//        Đối tượng Users: taiKhoan, matKhau, Expected
//                          {"admin","123456","success"}
//                          {"user", "123456", "failed"}
//        JAVA sẽ lưu theo dạng ma trận (MATRIX) => M(Số hàng) xN(Số cột)
//        String[][]
        String[][] dulieu = {
                {"admin","123456","success"},
                {"user", "123456", "failed"}
        };
//        Dùng 2 vòng for lồng nhau
//        Vòng for 1 => số hàng
//        Vòng for 2 => số cột
        for (int hang = 0; hang<dulieu.length; hang ++){
            for (int cot = 0 ; cot < dulieu[hang].length; cot++)
            {
                System.out.println(dulieu[hang][cot]);
            }
        }

//        Ánh xạ đến automance test - selenium
//        TestNG
//        load dữ liệu => object[][] của testNG
    }
    //Hàm dành cho bài 1
    public static void Printnumber ()
    {

        System.out.println("Bài tập 1 in các số từ 1 đến 50: ");
        for (int i = 1; i <=50; i++)
        {
            System.out.println(i);
        }

    }
    // Hàm cho bài tập 2
    public static void Sumnumber(){
        System.out.println("Bài tập 2 tính tổng các số từ 1 đến 50");
        int Sum = 0;
        for(int i =1; i<=50; i++)
        {
            Sum = Sum + i;

        }
        System.out.println("Tổng là: "+ Sum);
    }
    // Hàm cho bài 3
    public static void Tong_so_chan ()
    {
        System.out.println("Bài tập 3 tổng các số chẵn từ 1 đn 100");
        int tong = 0;
        for (int i = 1; i<=100; i++)
        //Cách 2: for(int i = 1; i<=100; i+=2) =>> vòng lặp nhảy 2 số
        {
            if(i % 2 ==0)
            {
                tong = tong + i;
            }
        }
        System.out.println("Tổng các số chẵn: "+ tong);

    }
    // HÀm bài 4
    public static void In_bang_cuu_chuong ()
    {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Nhập bảng cửu chương bạn muốn tính ");
//       int n = scanner.nextInt();
//        if (n < 2 || n > 9) {
//            System.out.println("Giá trị không hợp lệ! Vui lòng nhập n trong khoảng từ 2 đến 9 ");
//        } else {
//            System.out.println("BẢNG CỬU CHƯƠNG " + n);
//            for (int i = 1; i <= 10; i++) {
//                System.out.println(n + " x " + i + " = " + (n * i));
//            }
        //cách 2 dùng vòng lặp lồng
        for(int i = 1; i<=9; i++)
        {
            System.out.println("BẢNG CỬU CHƯƠNG " + i);
            for(int j = 1; j<=10; j++)
            {
               //Nối chuỗi
                //System.out.println(i + " x " + j + " = " + (j * i));
                //Dùng string.format
                //%d = số nguyên
//                %s = chuỗi
//                %f = số thực
//                %b = boolean
//                %c = kí tự(char)
//                flag thường gặp:
//                - = căn trái => %-5d,4 = 4     |
//                0 = đếm số 0 =>%05d,4 = 00004|
                String fomart = String.format("%d x %d = %d", i, j, i*j);
                System.out.println(fomart);
            }

        }

        }

    }
