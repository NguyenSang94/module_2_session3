package session03_Kha1;

import java.util.Scanner;

public class session03_kha1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Khách hàng: ");
        String customerName = sc.nextLine();
        System.out.println("Sản Phẩm: ");
        String productName = sc.nextLine();
        System.out.println("Giá Sản Phẩm: ");
        float priceProduct = Float.parseFloat(sc.nextLine());
        System.out.println("Số lượng mua: ");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.println("Thẻ thành viên: ");
        boolean member = sc.nextBoolean();

        double thanhTien = priceProduct * quantity;
        double giamGia = member ? thanhTien * 0.10 : 0;
        double vat = (thanhTien - giamGia) * 0.08;
        double tongThanhToan = thanhTien - giamGia + vat;
        System.out.printf(
                "Khách hàng: %s - Sản phẩm: %s - Số lượng: %d - Giá: %.2f - Thành tiền: %.2f - Giảm giá: %.2f - VAT(8%%): %.2f - Tổng thanh toán: %.2f\n",
                customerName, productName, quantity, priceProduct, thanhTien, giamGia, vat, tongThanhToan
        );


    }
}
