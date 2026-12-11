package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

final class Bai9SanPham {
    private Bai9SanPham() {
    }

    static void run(Scanner scanner) {
        SanPham sanPham = new SanPham();
        sanPham.setTenSp(ConsoleInput.readText(scanner, "Nhap ten san pham: "));
        sanPham.setDonGia(ConsoleInput.readDouble(scanner, "Nhap don gia: "));
        sanPham.setGiamGia(ConsoleInput.readDouble(scanner, "Nhap giam gia: "));
        System.out.println("Ten san pham (getter): " + sanPham.getTenSp());
        System.out.println("Don gia (getter): " + sanPham.getDonGia());
        System.out.println("Giam gia (getter): " + sanPham.getGiamGia());
        sanPham.xuat();
    }
}
