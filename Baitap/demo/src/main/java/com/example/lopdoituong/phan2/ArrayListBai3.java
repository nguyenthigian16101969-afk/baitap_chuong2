package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.ArrayList;
import java.util.Scanner;

final class ArrayListBai3 {
    private ArrayListBai3() {
    }

    static void run(Scanner scanner) {
        int n = ConsoleInput.readNonNegativeInt(scanner, "Nhap so luong sinh vien: ");
        ArrayList<String> names = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            names.add(ConsoleInput.readText(scanner, "Nhap ho ten sinh vien " + (i + 1) + ": "));
        }
        System.out.println("Danh sach sinh vien:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println((i + 1) + ". " + names.get(i));
        }
        System.out.println("Tong so sinh vien: " + names.size());
    }
}
