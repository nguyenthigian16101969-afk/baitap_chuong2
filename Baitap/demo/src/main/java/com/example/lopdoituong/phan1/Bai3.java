package com.example.lopdoituong.phan1;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

final class Bai3 {
    private Bai3() {
    }

    static void run(Scanner scanner) {
        int x = ConsoleInput.readInt(scanner, "Nhap x: ");
        int y = ConsoleInput.readInt(scanner, "Nhap y: ");
        PhepTinh phepTinh = new PhepTinh(x, y);
        System.out.println("Tong hai so: " + phepTinh.tinhTong());
    }
}
