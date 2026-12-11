package com.example.lopdoituong.phan2;

import com.example.lopdoituong.ConsoleInput;

import java.util.Scanner;

public class SanPham {
    private String tenSp;
    private double donGia;
    private double giamGia;

    public SanPham() {
        this("", 0.0, 0.0);
    }

    public SanPham(String tenSp, double donGia) {
        this(tenSp, donGia, 0.0);
    }

    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public void nhap(Scanner scanner) {
        this.tenSp = ConsoleInput.readText(scanner, "Nhap ten san pham: ");
        this.donGia = ConsoleInput.readDouble(scanner, "Nhap don gia: ");
        this.giamGia = ConsoleInput.readDouble(scanner, "Nhap giam gia: ");
    }

    private double getThueNhapKhau() {
        return donGia * 0.10;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.printf("Don gia: %.2f%nGiam gia: %.2f%nThue nhap khau: %.2f%n",
                donGia, giamGia, getThueNhapKhau());
    }

    public String getTenSp() {
        return tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }
}
