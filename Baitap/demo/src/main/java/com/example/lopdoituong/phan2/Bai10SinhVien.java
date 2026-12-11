package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

final class Bai10SinhVien {
    private Bai10SinhVien() {
    }

    static void run(Scanner scanner) {
        String ma = ConsoleInput.readText(scanner, "Nhap ma sinh vien: ");
        String hoTen = ConsoleInput.readText(scanner, "Nhap ho ten: ");
        int tuoi = ConsoleInput.readInt(scanner, "Nhap tuoi (18-100): ");
        double diem = ConsoleInput.readDouble(scanner, "Nhap diem trung binh (0-10): ");
        SinhVien sinhVien = new SinhVien(ma, hoTen, tuoi, diem);
        sinhVien.hienThiThongTin();
    }
}
