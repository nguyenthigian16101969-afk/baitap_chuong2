package com.example.lopdoituong.phan1;

import com.example.lopdoituong.ConsoleInput;
import java.util.Scanner;

public final class MainPhan1 {
    private MainPhan1() {
    }

    public static void run(Scanner scanner) {
        boolean running = true;
        while (running) {
            inMenu();
            int choice = ConsoleInput.readInt(scanner, "Chon bai (0 de quay lai): ");
            switch (choice) {
                case 0 -> running = false;
                case 1 -> Bai1.run(scanner);
                case 2 -> Bai2.run(scanner);
                case 3 -> Bai3.run(scanner);
                case 4 -> Bai4.run(scanner);
                case 5 -> Bai5.run(scanner);
                default -> System.out.println("Phan 1 chi co Bai 1 den Bai 5.");
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }

    private static void inMenu() {
        System.out.println("\n========== PHAN 1: BAI 1 DEN BAI 5 ==========");
        System.out.println("1. Bai1 - Point");
        System.out.println("2. Bai2 - Employee");
        System.out.println("3. Bai3 - Tinh tong hai so");
        System.out.println("4. Bai4 - Student va diem trung binh");
        System.out.println("5. Bai5 - HCN");
        System.out.println("0. Quay lai chon phan");
    }
}
