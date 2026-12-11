package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

final class ArrayListBai5 {
    private ArrayListBai5() {
    }

    static void run(Scanner scanner) {
        ArrayList<String> names = new ArrayList<>();
        boolean running = true;
        while (running) {
            System.out.println("\n--- Quan ly danh sach ho ten ---");
            System.out.println("1. Nhap danh sach ho ten");
            System.out.println("2. Xuat danh sach");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Quay lai menu bai tap");
            int choice = ConsoleInput.readInt(scanner, "Chon chuc nang: ");

            switch (choice) {
                case 1 -> nhapDanhSach(scanner, names);
                case 2 -> xuatDanhSach(names);
                case 3 -> {
                    Collections.shuffle(names);
                    xuatDanhSach(names);
                }
                case 4 -> {
                    Collections.sort(names);
                    Collections.reverse(names);
                    xuatDanhSach(names);
                }
                case 5 -> timVaXoa(scanner, names);
                case 6 -> running = false;
                default -> System.out.println("Chuc nang khong hop le.");
            }
        }
    }

    private static void nhapDanhSach(Scanner scanner, ArrayList<String> names) {
        names.clear();
        int n = ConsoleInput.readNonNegativeInt(scanner, "Nhap so luong ho ten: ");
        for (int i = 0; i < n; i++) {
            names.add(ConsoleInput.readText(scanner, "Nhap ho ten thu " + (i + 1) + ": "));
        }
    }

    private static void xuatDanhSach(ArrayList<String> names) {
        if (names.isEmpty()) {
            System.out.println("Danh sach dang rong.");
            return;
        }
        for (int i = 0; i < names.size(); i++) {
            System.out.println((i + 1) + ". " + names.get(i));
        }
    }

    private static void timVaXoa(Scanner scanner, ArrayList<String> names) {
        String target = ConsoleInput.readText(scanner, "Nhap ho ten can tim va xoa: ");
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).equalsIgnoreCase(target)) {
                names.remove(i);
                System.out.println("Da xoa ho ten: " + target);
                return;
            }
        }
        System.out.println("Khong tim thay ho ten trong danh sach.");
    }
}
