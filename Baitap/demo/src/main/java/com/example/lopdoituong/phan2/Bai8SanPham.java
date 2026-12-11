package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

final class Bai8SanPham {
    private Bai8SanPham() {
    }

    static void run(Scanner scanner) {
        String tenCoGiamGia = ConsoleInput.readText(scanner, "Nhap ten san pham co giam gia: ");
        double giaCoGiamGia = ConsoleInput.readDouble(scanner, "Nhap don gia: ");
        double giamGia = ConsoleInput.readDouble(scanner, "Nhap giam gia: ");
        SanPham coGiamGia = new SanPham(tenCoGiamGia, giaCoGiamGia, giamGia);

        String tenKhongGiamGia = ConsoleInput.readText(scanner, "Nhap ten san pham khong giam gia: ");
        double giaKhongGiamGia = ConsoleInput.readDouble(scanner, "Nhap don gia: ");
        SanPham khongGiamGia = new SanPham(tenKhongGiamGia, giaKhongGiamGia);

        System.out.println("San pham co giam gia:");
        coGiamGia.xuat();
        System.out.println("San pham khong giam gia:");
        khongGiamGia.xuat();
    }
}
