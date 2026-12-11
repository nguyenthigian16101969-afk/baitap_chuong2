package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

final class Bai12HinhChuNhat {
    private Bai12HinhChuNhat() {
    }

    static void run(Scanner scanner) {
        double dai = ConsoleInput.readDouble(scanner, "Nhap chieu dai (> 0): ");
        double rong = ConsoleInput.readDouble(scanner, "Nhap chieu rong (> 0): ");
        HinhChuNhat hinh = new HinhChuNhat(dai, rong);
        System.out.println("Chu vi: " + hinh.tinhChuVi());
        System.out.println("Dien tich: " + hinh.tinhDienTich());
        System.out.println("La hinh vuong: " + hinh.kiemTraHinhVuong());
    }
}
