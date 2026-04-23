import java.sql.SQLOutput;
import java.text.DecimalFormat;
import java.util.Scanner;

public class SuperMarketCaculation {
    static void main() {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,###");
        String hoten,tensp;
        double giasp;
        int soluong;
        boolean is_member;


        System.out.print("Tên khách hàng: ");
        hoten = sc.nextLine();
        System.out.print("Sản phẩm: ");
        tensp = sc.nextLine();
        System.out.print("Giá: ");
        giasp = sc.nextDouble();
        System.out.print("Số lượng: ");
        soluong = sc.nextInt();
        System.out.print("Thẻ thành viên: ");
        is_member = sc.nextBoolean();

        double thanhtien = (giasp * soluong);
        double giamgia = thanhtien * 0.1;
        double VAT = thanhtien *0.08;
        System.out.println("Khách hàng: " + hoten);
        System.out.println("Sản phẩm: " + tensp);
        System.out.println("Giá: " + giasp);
        System.out.println("Số lượng: " + soluong);
        System.out.println("Thành tiền: " + df.format(thanhtien).replace(',','.') + "VND");
        if (is_member)
            System.out.println("Giảm giá: " + df.format(giamgia).replace(',','.') + "VND");
        else {
            System.out.println("Giảm giá: 0");
            giamgia = 0;
        }
        System.out.println("Tiền VAT: " + df.format(VAT).replace(',','.')+ "VND");
        System.out.println("Tổng tiền thanh toán = " + df.format(thanhtien-giamgia+VAT).replace(',','.')+"VND");
    }
}
