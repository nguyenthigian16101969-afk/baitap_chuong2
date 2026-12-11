package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.ArrayList;
import java.util.Scanner;

final class ArrayListBai1 {
    private ArrayListBai1() {
    }

    static void run(Scanner scanner) {
        int n = ConsoleInput.readNonNegativeInt(scanner, "Nhap so luong so nguyen: ");
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(ConsoleInput.readInt(scanner, "Nhap so thu " + (i + 1) + ": "));
        }
        System.out.println("Danh sach: " + numbers);
        System.out.println("So phan tu: " + numbers.size());
    }
}
