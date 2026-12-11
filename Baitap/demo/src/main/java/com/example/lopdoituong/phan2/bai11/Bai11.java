package com.example.lopdoituong.phan2.bai11;

import com.example.lopdoituong.ConsoleInput;
import java.util.Scanner;

public final class Bai11 {
    private Bai11() {
    }

    public static void run(Scanner scanner) {
        String ma = ConsoleInput.readText(scanner, "Nhap ma san pham: ");
        String ten = ConsoleInput.readText(scanner, "Nhap ten san pham: ");
        double gia = ConsoleInput.readDouble(scanner, "Nhap don gia (> 0): ");
        int tonKho = ConsoleInput.readNonNegativeInt(scanner, "Nhap so luong ton kho: ");
        SanPham sanPham = new SanPham(ma, ten, gia, tonKho);
        sanPham.hienThiThongTin();

        int soLuongBan = ConsoleInput.readInt(scanner, "Nhap so luong can ban: ");
        sanPham.banHang(soLuongBan);
        sanPham.hienThiThongTin();
    }
}
