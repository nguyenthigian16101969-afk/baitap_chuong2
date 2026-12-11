package com.example.lopdoituong.phan1;

import java.util.Scanner;

final class Bai2 {
    private Bai2() {
    }

    static void run(Scanner scanner) {
        Employee employee = new Employee();
        employee.nhap(scanner);
        employee.xuat();
    }
}
