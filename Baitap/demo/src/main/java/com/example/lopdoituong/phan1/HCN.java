package com.example.lopdoituong.phan1;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

public class HCN {
    private int dai;
    private int rong;

    public HCN() {
        this(0, 0);
    }

    public HCN(int dai, int rong) {
        this.dai = dai;
        this.rong = rong;
    }

    public void nhap_hcn(Scanner scanner) {
        this.dai = ConsoleInput.readInt(scanner, "Nhap chieu dai: ");
        this.rong = ConsoleInput.readInt(scanner, "Nhap chieu rong: ");
    }

    public int dien_tich() {
        return dai * rong;
    }

    public void isSquare() {
        if (dai == rong) {
            System.out.println("Ban vua nhap hinh vuong.");
        } else {
            System.out.println("Ban vua nhap hinh chu nhat.");
        }
    }

    public int getDai() {
        return dai;
    }

    public int getRong() {
        return rong;
    }
}
