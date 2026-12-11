package com.example.lopdoituong.phan2;

import java.util.Scanner;

final class Bai7SanPham {
    private Bai7SanPham() {
    }

    static void run(Scanner scanner) {
        SanPham[] sanPhams = {new SanPham(), new SanPham()};
        for (int i = 0; i < sanPhams.length; i++) {
            System.out.println("Nhap san pham " + (i + 1) + ":");
            sanPhams[i].nhap(scanner);
        }
        for (int i = 0; i < sanPhams.length; i++) {
            System.out.println("Thong tin san pham " + (i + 1) + ":");
            sanPhams[i].xuat();
        }
    }
}
