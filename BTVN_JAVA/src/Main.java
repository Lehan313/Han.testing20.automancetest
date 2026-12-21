import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //         BTVN
//        Cấp đô 1
//        BT1: Xóa Nguyên Âm Trong Chuỗi
//        Mô tả: Viết một hàm để xóa tất cả các nguyên âm (a, e, i, o, u) trong một chuỗi ký tự. Hàm sẽ nhận
//        vào một chuỗi và trả về chuỗi đó sau khi đã xóa tất cả các nguyên âm.
//                Yêu cầu:
//        Hàm sẽ nhận vào một chuỗi và trả về chuỗi đó sau khi đã xóa tất cả các nguyên âm.
//        Không sử dụng các hàm có sẵn để xóa ký tự.
//
        System.out.println("Bài 1: Xóa nguyên âm:");
        String str1 = "Hello World";
        System.out.println(xoaNguyenAm(str1));


//        BT2: Tìm Giá Trị Lớn Thứ Hai Trong Mảng
//        Mô tả: Viết một hàm để tìm giá trị lớn thứ hai trong một mảng số nguyên. Hàm sẽ nhận vào một
//          mảng số nguyên và trả về giá trị lớn thứ hai trong mảng.
//        Yêu cầu:
//              Hàm sẽ nhận vào một mảng số nguyên và trả về giá trị lớn thứ hai trong mảng.
//              Nếu mảng có ít hơn hai phần tử, trả về một giá trị đặc biệt (ví dụ: Integer.MIN_VALUE)
        System.out.println("Bài tập 2 Tìm giá trị lớn thứ hai có trong mảng ");
        int[] arr2= {5, 6, 1, 2, 3, 4, 7};
        System.out.println(Tim_so_lon_thu2(arr2));

//        BT3: Tính Tổng Các Số Chẵn
//          Mô tả: Viết một hàm tính tổng các số chẵn từ 0 đến một số nguyên dương n cho trước.
//          Yêu cầu:
//              Hàm nhận vào một số nguyên dương n.
//              Trả về tổng của tất cả các số chẵn từ 0 đến n.
        System.out.println("Bài tập 3: Tính tổng các số chẵn từ 0 đến n ");
        int n = 100;
        System.out.println(tongSoChan(n));

//        BT4: Đếm số từ trong một chuỗi
//        Mô tả: Viết một hàm đếm số từ trong một chuỗi.
//        Yêu cầu:
//        Hàm nhận vào một chuỗi.
//        Trả về số từ trong chuỗi.
//        Dùng split () để tách 1 chuỗi => 1 mảng các chuỗi
//        " Xin chao cac ban" = ["Xin","chao","cac","Ban"]
//        size() hoặc length để đếm phần tử
//        Clean chuỗi : Xóa space ở 2 đầu của chuỗi, xóa space thừa giữa các từ
//        Xóa space ở 2 đầu chuỗi => trim ();
//        Xóa space giữa các từ => \\s+
        System.out.println("Bài tập 4: Đếm số từ trong chuỗi ");
        String str2 = "Xin chào các bạn ";
        System.out.println(Dem_so_tu(str2));

//        Bài tập 5: In Chữ Cái Đầu Của Mỗi Từ
//        Mô tả: Viết một hàm in ra chữ cái đầu tiên của mỗi từ trong một chuỗi.
//        Yêu cầu:
//        Hàm nhận vào một chuỗi.
//        Trả về chuỗi chứa các chữ cái đầu của mỗi từ
        System.out.println("Bai tạp 5: IN hoa chữ cái đầu của mỗi từ: ");
        System.out.println(In_chu_cai(str2));
        System.out.println("===============================================");
//        Bài tập cấp độ 2
        System.out.println("====BÀI TẬP CẤP ĐỘ 2======");
//        BT1: Mô tả: Viết một chương trình Java tính thuế thu nhập cá nhân dựa trên mức thu nhập hàng năm của
//          một người. Chương trình sẽ yêu cầu người dùng nhập thu nhập hàng năm và sau đó tính thuế dựa trên các mức thuế sau:
//          1.Thu nhập từ 0 đến 5 triệu đồng: 5%
//          2.Thu nhập từ 5 triệu đến 10 triệu đồng: 10%
//          3.Thu nhập từ 10 triệu đến 18 triệu đồng: 15%
//          4.Thu nhập từ 18 triệu đến 32 triệu đồng: 20%
//          5.Thu nhập từ 32 triệu đến 52 triệu đồng: 25%
//          6.Thu nhập từ 52 triệu đến 80 triệu đồng: 30%
//          7.Thu nhập trên 80 triệu đồng: 35%
//      Yêu cầu:
//          1.Nhập thu nhập hàng năm từ người dùng.
//          2.Tính số thuế phải trả theo từng mức thuế suất.
//          3.Xuất số thuế phải trả.
        Scanner scanner1 = new Scanner(System.in);
        System.out.println("Nhập thu nhập hàng năm ");
        double Thu_nhap = scanner1.nextDouble();
        if (Thu_nhap <= 0)
        {
            System.out.println("Thu nhập không hợp lệ. Vui lòng nhập lại!! ");
            scanner1.close();
            return;
        }
        double thue = Tinh_thue(Thu_nhap);
        System.out.printf("Số Thuế phải trả: %.4f triệu đồng%n", thue);

        scanner1.close();




//        BT2:Kiểm Tra Chuỗi Đối Xứng
//  Mô tả: Viết một hàm kiểm tra xem một chuỗi có phải là chuỗi đối xứng (palindrome) không.
//  Yêu cầu:
//  Hàm nhận vào một chuỗi.
//  Trả về true nếu chuỗi là đối xứng, false nếu không.

        System.out.println("Bài tập cấp 2 bài 2: Kiểm tra chuỗi đối xứng");
        System.out.println(ChuoiDoiXung(str2));


        // Bài tập 3: Xóa Ký Tự Lặp Lại Trong Chuỗi
//          Mô tả: Viết một hàm xóa các ký tự lặp lại trong chuỗi,
//          chỉ giữ lại ký tự xuất hiện đầu tiên của mỗi loại.
//          Yêu cầu:
//          Hàm nhận vào một chuỗi và trả về chuỗi mới không chứa ký tự lặp lại.
        System.out.println("Bài tập 3: Xóa kí tự lặp lại trong chuỗi");
        String str3 = "Hello";
    System.out.println(Xoa_ki_tu_lap(str3));
//
        System.out.println("==========================");
//        Bài tập cấp độ 3
        System.out.println("=====BÀI TẬP CẤP ĐỘ 3=====");
//        Bài tập 1: Two Sum II - Input Array Is Sorted
//          Mô tả: Cho một mảng đã được sắp xếp tăng dần và một số nguyên target, hãy tìm hai số trong
//          mảng có tổng bằng target và trả về chỉ số (index) của chúng (bắt đầu từ 1).
        System.out.println(" Bài tập 1: Cộng 2 số trong mảng ");
        int arr1[] = {1,3,5,7,8,9};
        int target = 6;
        int[] ketQua = Tong_2_so_target(arr1, target);
        if (ketQua.length == 0) {
            System.out.println("Khong tim thay");
        } else {
            System.out.println("[" + ketQua[0] + ", " + ketQua[1] + "]");
        }
//        Bài tập 2: Longest Palindromic Substring
//          Mô tả: Tìm chuỗi con đối xứng (palindromic substring)
//          dài nhất trong một chuỗi cho trước.
    System.out.println("Bài tập 3: Tìm chuỗi đối xứng dài nhất ");
        String str4 = "happylife";

    }



// Hàm cho bài tập cấp độ 1

//Hàm dùng cho BT1:
    public static String xoaNguyenAm(String str) {
        StringBuilder sb = new StringBuilder();
        String Nguyen_am = "aeiouAEIOU";
        for (int i = 0 ; i < str.length();i ++){
            char c = str.charAt(i);
            if(Nguyen_am.indexOf(c)==-1){
                sb.append(c);
            }
        }
        return sb.toString();
    }
    //    Hàm cho bài tập 2:
    public static int Tim_so_lon_thu2 (int [] arr)
    {
        if (arr == null || arr.length < 2) {
            return Integer.MIN_VALUE;
        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++)
        {
            int num = arr[i];
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2 && num < max1) {
                max2 = num;
            }
        }

        return max2;
    }

//    Hàm cho bt3:
public static double tongSoChan(int n) {
    if (n < 0) {
        return 0;
    }

    int sum = 0;
    for (int i = 0; i <= n; i += 2) {
        sum += i;
    }
    return sum;
}
    // Hàm dùng cho BT4
    public static int Dem_so_tu(String str){
        if(str.isBlank())
            return 0;
        String[] arr = str.trim().split("\\s+");
        return arr.length;

    }
    //Hàm cho bài 5
    public static String In_chu_cai(String str) {
        if (str == null || str.isBlank()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        String[] arr = str.trim().split("\\s+");

        for (String s : arr) {
            char c = Character.toUpperCase(s.charAt(0));
            sb.append(c).append(" ");
        }

        // Xóa khoảng trắng dư thừa ở cuối cùng (nếu muốn output chuẩn "X C C B")
        return sb.toString().trim();
    }
    //    Hàm cho bài tập cấp độ 2
// Hàm cho bài tập 1:
public static double Tinh_thue (double Thu_nhap)
{
    if (Thu_nhap <= 0)
    return 0;

    double thue = 0;
    double bac1 = Math.min(Thu_nhap, 5.0);
    thue += bac1 * 0.05;
    // Bậc 2: 5 -> 10 (10%)
    if (Thu_nhap > 5.0) {
        double bac2 = Math.min(Thu_nhap - 5.0, 10.0 - 5.0);
        thue += bac2 * 0.10;
    }
    // Bậc 3: 10 -> 18 (15%)
    if (Thu_nhap > 10.0) {
            double bac3 = Math.min(Thu_nhap - 10.0, 18.0 - 10.0);
        thue += bac3 * 0.15;
    }
    // Bậc 4: 18 -> 32 (20%)
    if (Thu_nhap > 18.0) {
        double bac4 = Math.min(Thu_nhap - 18.0, 32.0 - 18.0);
        thue += bac4 * 0.20;
    }
    // Bậc 5: 32 -> 52 (25%)
    if (Thu_nhap > 32.0) {
        double bac5 = Math.min(Thu_nhap - 32.0, 52.0 - 32.0);
        thue += bac5 * 0.25;
    }
    // Bậc 6: 52 -> 80 (30%)
    if (Thu_nhap > 52.0) {
        double bac6 = Math.min(Thu_nhap - 52.0, 80.0 - 52.0);
        thue += bac6 * 0.30;
    }
    // Bậc 7: > 80 (35%)
    if (Thu_nhap > 80.0) {
        thue += (Thu_nhap - 80.0) * 0.35;
    }
    return thue;
}

    // Hàm cho bài tập 2:
//        input: String
//        output: boolean
//        int trai = 0; int phai = s.length -1
//        ĐK dừng: trái và phải chưa đụng nhau: trai < phai
//        Dùng while (trai < phai)
    public static boolean ChuoiDoiXung(String str) {
        if (str == null)
            return false;

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

//    Hàm cho bài tập 3:
public static String Xoa_ki_tu_lap (String str)
{
    if(str == null)
        return null;
    boolean[] Tim = new boolean[256];
    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < str.length(); i++) {
        char c = str.charAt(i);
        if (c < 256 && !Tim[c]) {
            Tim[c] = true;
            sb.append(c);
        }
    }

    return sb.toString();
    }
//    Hàm cho bài tập cấp độ 3
//    Hàm cho bài tập 1
    public static int[] Tong_2_so_target (int[] arr, int target)
    {
        if(arr == null || arr.length <2)
            return new int [0];
        int trai = 0;
        int phai = arr.length -1;
        while ( trai < phai )
        {
            int sum = arr[trai] + arr[phai];
            if (sum == target)
            {
                return new int[]{trai + 1, phai + 1}; // 1-based index
            } else if (sum < target) {
                trai++;
            } else {
                phai--;

            }
        }
        return new int [0];
    }
}
