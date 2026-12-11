package com.example.lopdoituong.phan1;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

public class Employee {
    private String hoTen;
    private String soCanCuoc;

    public Employee() {
        this("", "");
    }

    public Employee(String hoTen, String soCanCuoc) {
        this.hoTen = hoTen;
        this.soCanCuoc = soCanCuoc;
    }

    public void nhap(Scanner scanner) {
        this.hoTen = ConsoleInput.readText(scanner, "Nhap ho ten: ");
        this.soCanCuoc = ConsoleInput.readText(scanner, "Nhap so can cuoc cong dan: ");
    }

    public void xuat() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("So can cuoc cong dan: " + soCanCuoc);
    }
}
