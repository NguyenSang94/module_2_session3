package session03_Kha2;

import java.util.ArrayList;
import java.util.Scanner;

public class session03_kha2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> danhSachDiem = new ArrayList<>();

        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát chương trình");
            System.out.print("Mời bạn chọn chức năng: ");
            int choice = sc.nextInt();

            switch (choice) {

                // ===========================
                //     CHỨC NĂNG 1
                // ===========================
                case 1:
                    System.out.println("\n=== Nhập điểm học viên (Nhập -1 để dừng) ===");

                    while (true) {
                        System.out.print("Nhập điểm: ");
                        double diem = sc.nextDouble();

                        // Dừng nhập
                        if (diem == -1) {
                            System.out.println("👉 Kết thúc nhập điểm.");
                            break;
                        }

                        // Kiểm tra lỗi
                        if (diem < 0 || diem > 10) {
                            System.out.println("❌ Điểm không hợp lệ! Vui lòng nhập từ 0-10 hoặc -1 để dừng.");
                            continue; // QUAY LẠI NHẬP
                        }

                        // Thêm điểm hợp lệ
                        danhSachDiem.add(diem);

                        // Xếp loại
                        System.out.print("→ Xếp loại: ");
                        if (diem < 5) {
                            System.out.println("Yếu");
                        } else if (diem < 7) {
                            System.out.println("Trung Bình");
                        } else if (diem < 8) {
                            System.out.println("Khá");
                        } else if (diem < 9) {
                            System.out.println("Giỏi");
                        } else {
                            System.out.println("Xuất sắc");
                        }
                    }
                    break;

                // ===========================
                //     CHỨC NĂNG 2
                // ===========================
                case 2:
                    System.out.println("\n=== Thống kê điểm ===");

                    if (danhSachDiem.isEmpty()) {
                        System.out.println("❗ Chưa có dữ liệu");
                    } else {
                        int tongHV = danhSachDiem.size();
                        double tong = 0;
                        double max = danhSachDiem.get(0);
                        double min = danhSachDiem.get(0);

                        for (double d : danhSachDiem) {
                            tong += d;
                            if (d > max) max = d;
                            if (d < min) min = d;
                        }

                        double diemTB = tong / tongHV;

                        System.out.println("Số học viên đã nhập: " + tongHV);
                        System.out.println("Điểm trung bình: " + diemTB);
                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

                // ===========================
                //     CHỨC NĂNG 3
                // ===========================
                case 3:
                    System.out.println("🔚 Chương trình kết thúc. Tạm biệt!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Lựa chọn không hợp lệ! Vui lòng chọn từ 1 đến 3.");
            }
        }
    }
}
