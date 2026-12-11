package com.example.lopdoituong.phan2;

import java.util.Scanner;

final class Bai6SanPham {
    private Bai6SanPham() {
    }

    static void run(Scanner scanner) {
        SanPham sanPham = new SanPham();
        sanPham.nhap(scanner);
        sanPham.xuat();
    }
}
