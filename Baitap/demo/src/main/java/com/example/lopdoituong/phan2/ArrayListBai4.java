package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

final class ArrayListBai4 {
    private ArrayListBai4() {
    }

    static void run(Scanner scanner) {
        int n = ConsoleInput.readNonNegativeInt(scanner, "Nhap so luong so nguyen: ");
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(ConsoleInput.readInt(scanner, "Nhap so thu " + (i + 1) + ": "));
        }

        Collections.sort(numbers);
        System.out.println("Tang dan: " + numbers);
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Giam dan: " + numbers);
    }
}
