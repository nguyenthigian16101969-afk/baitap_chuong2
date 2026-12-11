package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;
import com.example.lopdoituong.phan2.bai11.Bai11;
import java.util.Scanner;

public final class MainPhan2 {
    private MainPhan2() {
    }

    public static void run(Scanner scanner) {
        boolean running = true;
        while (running) {
            inMenu();
            int choice = ConsoleInput.readInt(scanner, "Chon bai (0 de quay lai): ");
            switch (choice) {
                case 0 -> running = false;
                case 6 -> Bai6SanPham.run(scanner);
                case 7 -> Bai7SanPham.run(scanner);
                case 8 -> Bai8SanPham.run(scanner);
                case 9 -> Bai9SanPham.run(scanner);
                case 10 -> Bai10SinhVien.run(scanner);
                case 11 -> Bai11.run(scanner);
                case 12 -> Bai12HinhChuNhat.run(scanner);
                case 13 -> Bai13NhanVien.run(scanner);
                case 14 -> ArrayListBai1.run(scanner);
                case 15 -> ArrayListBai2.run(scanner);
                case 16 -> ArrayListBai3.run(scanner);
                case 17 -> ArrayListBai4.run(scanner);
                case 18 -> ArrayListBai5.run(scanner);
                default -> System.out.println("Phan 2 chon Bai 6-13 hoac ArrayList Bai 1-5.");
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }

    private static void inMenu() {
        System.out.println("\n========== PHAN 2: CAC BAI CON LAI ==========");
        System.out.println("6. SanPham: nhap va xuat mot san pham");
        System.out.println("7. SanPham: nhap va xuat hai san pham");
        System.out.println("8. SanPham: constructor co va khong giam gia");
        System.out.println("9. SanPham: getter va setter");
        System.out.println("10. Quan ly sinh vien");
        System.out.println("11. Quan ly san pham ton kho");
        System.out.println("12. Hinh chu nhat");
        System.out.println("13. Quan ly nhan vien");
        System.out.println("14. ArrayList - Bai 1: so nguyen va kich thuoc");
        System.out.println("15. ArrayList - Bai 2: so thuc, tong va trung binh");
        System.out.println("16. ArrayList - Bai 3: danh sach ten sinh vien");
        System.out.println("17. ArrayList - Bai 4: sap xep tang/giam dan");
        System.out.println("18. ArrayList - Bai 5: quan ly danh sach ho ten");
        System.out.println("0. Quay lai chon phan");
    }
}
