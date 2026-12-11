package com.example;

public class SinhVien {
    private int maSV;
    private String hoTen;

    public SinhVien() {
    }

    public SinhVien(int maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    public int getMaSV() {
        return maSV;
    }

    public void setMaSV(int maSV) {
        this.maSV = maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void hienThi() {
        System.out.println("Ma sinh vien: " + maSV);
        System.out.println("Ho ten: " + hoTen);
    }
}
