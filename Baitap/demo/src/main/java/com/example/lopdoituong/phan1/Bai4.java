package com.example.lopdoituong.phan1;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

final class Bai4 {
    private Bai4() {
    }

    static void run(Scanner scanner) {
        String ten = ConsoleInput.readText(scanner, "Nhap ten sinh vien: ");
        double diemToan = ConsoleInput.readDouble(scanner, "Nhap diem Toan: ");
        double diemHoa = ConsoleInput.readDouble(scanner, "Nhap diem Hoa: ");
        Student student = new Student(ten, diemToan, diemHoa);
        System.out.printf("Sinh vien: %s%nDiem trung binh: %.2f%n",
                student.getTen(), student.tinhDiemTrungBinh());
    }
}
