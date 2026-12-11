package com.example.lopdoituong;

import com.example.lopdoituong.phan1.MainPhan1;
import com.example.lopdoituong.phan2.MainPhan2;
import java.util.Scanner;

public class Main {
    private Main() {
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                inMenuChinh();
                int choice = ConsoleInput.readInt(scanner, "Chon phan (0 de thoat): ");
                switch (choice) {
                    case 0 -> running = false;
                    case 1 -> MainPhan1.run(scanner);
                    case 2 -> MainPhan2.run(scanner);
                    default -> System.out.println("Lua chon khong hop le. Vui long chon 1, 2 hoac 0.");
                }
            }
        }
        System.out.println("Da ket thuc chuong trinh.");
    }

    private static void inMenuChinh() {
        System.out.println("\n========== BAI TAP LOP VA DOI TUONG ==========");
        System.out.println("1. PHAN 1 - Bai 1 den Bai 5");
        System.out.println("2. PHAN 2 - Bai 6 den Bai 13 va ArrayList Bai 1 den Bai 5");
        System.out.println("0. Thoat");
    }
}
