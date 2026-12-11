package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.ArrayList;
import java.util.Scanner;

final class ArrayListBai2 {
    private ArrayListBai2() {
    }

    static void run(Scanner scanner) {
        int n = ConsoleInput.readNonNegativeInt(scanner, "Nhap so luong so thuc: ");
        ArrayList<Double> numbers = new ArrayList<>();
        double sum = 0.0;
        for (int i = 0; i < n; i++) {
            double number = ConsoleInput.readDouble(scanner, "Nhap so thu " + (i + 1) + ": ");
            numbers.add(number);
            sum += number;
        }
        double average = numbers.isEmpty() ? 0.0 : sum / numbers.size();
        System.out.println("Danh sach: " + numbers);
        System.out.println("Tong: " + sum);
        System.out.println("Trung binh cong: " + average);
    }
}
