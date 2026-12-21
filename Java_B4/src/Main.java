import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> arr = List.of(4, 1, 5, 8, 3);

        //Đếm phần tử
        System.out.println(arr.size());

        //Muon lấy pt ra
        System.out.println(arr.get(0));
        // Kiểm tra phần tử có nằm trong arr không
        System.out.println(arr.contains(4));

        //Lấy 1 nhóm pt trong mảng ra
        System.out.println(arr.subList(0, 3));

//        Thêm, xóa, Sửa, Hiển thị
//        => ArrayList vì List.of không thể sửa list được
        List<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(6);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);

//        Xóa
        list.remove(0);
        System.out.println(list);
//        Vì số 2 không là object nên cần convert về object
        list.remove(Integer.valueOf(2));
        System.out.println(list);
//        Xóa theo điều kiện cho trước
//        x -> x % 2 == 0 ==> lambda function
        list.removeIf(x -> x % 2 == 0);
        System.out.println(list);

//        Sửa
//         Tham số 1: Index của phần tử muốn sửa
//        Tham số 2: Giá trị (value) mới
        list.set(0, 4);
        System.out.println(list);
//        Sort, tìm kiếm
        Collections.sort(list);// Sắp xếp tăng dần
        System.out.println(list);
        Collections.sort(list, Collections.reverseOrder()); // Sắp xếp giảm dần
//        LƯU Ý: dùng Collections.sort sẽ làm thay đổi thứ tự phần tử của mảng
//        MUốn giữ lại array gốc => stream
        List<Integer> Copyarr = list.stream().sorted().toList();
        System.out.println("Mảng gốc: " + list);
        System.out.println("Mảng mới sắp xếp" + Copyarr);

//        Xử lý chuỗi
//        String => KHÔNG THẺ SỬA DỮ LIỆU
//        StringBuilder => SỬA ĐƯỢC DỮ LIỆU
        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb.length());// Đếm kí tự
        System.out.println(sb.charAt(0));// Lấy kí tự thu 1 trong chuỗi
        // Cắt chuỗi
//        1. Lấy chuỗi từ vị trí 0 -> 4
        //Tham số 1: là Index bắt đầu
//        Tham số 2: Số kí tự muốn lấy
//        Nếu không truyền tham số 2 vào => Lây tất cả từ index thứ i và lấy hết
        System.out.println(sb.substring(0, 5));

//        In hoa, in thường => convert về String
        String str = sb.toString();
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

//        So sánh chuỗi => dùng equals (Phân biệt hoa và thường)
//        hoặc equalIgnoreCase (Không phân biệt)
        System.out.println(str.equalsIgnoreCase("hello world"));
        System.out.println(str.equals("hello world"));
//        Trong automancetest sẽ dùng nhiều
//        Dùng trong TH test nhiều data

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
        Tim_so_lon_thu2(arr2);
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
//        In Chữ Cái Đầu Của Mỗi Từ
//        Mô tả: Viết một hàm in ra chữ cái đầu tiên của mỗi từ trong một chuỗi.
//        Yêu cầu:
//        Hàm nhận vào một chuỗi.
//        Trả về chuỗi chứa các chữ cái đầu của mỗi từ
        System.out.println("Bai tạp 5: IN hoa chữ cái đầu của mỗi từ: ");
        System.out.println(In_chu_cai(str2));
//        Bài tập cấp độ 2
//        BT2:Kiểm Tra Chuỗi Đối Xứng
//  Mô tả: Viết một hàm kiểm tra xem một chuỗi có phải là chuỗi đối xứng (palindrome) không.
//  Yêu cầu:
//  Hàm nhận vào một chuỗi.
//  Trả về true nếu chuỗi là đối xứng, false nếu không.

    System.out.println("Bài tập cấp 2 bài 2: Kiểm tra chuỗi đối xứng");
    System.out.println(ChuoiDoiXung(str2));

    }
//    Hàm cho bài tập cấp độ 1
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
}