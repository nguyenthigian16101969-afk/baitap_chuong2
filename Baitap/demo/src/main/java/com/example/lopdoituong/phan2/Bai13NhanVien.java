package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

final class Bai13NhanVien {
    private Bai13NhanVien() {
    }

    static void run(Scanner scanner) {
        String ma = ConsoleInput.readText(scanner, "Nhap ma nhan vien: ");
        String hoTen = ConsoleInput.readText(scanner, "Nhap ho ten: ");
        double luong = ConsoleInput.readDouble(scanner, "Nhap luong co ban (> 0): ");
        int ngayCong = ConsoleInput.readInt(scanner, "Nhap so ngay cong (0-31): ");
        NhanVien nhanVien = new NhanVien(ma, hoTen, luong, ngayCong);
        nhanVien.hienThi();
    }
}
