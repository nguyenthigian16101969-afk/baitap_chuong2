package com.example.lopdoituong.phan2;

public class SinhVien {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    public SinhVien() {
        this.maSinhVien = "";
        this.hoTen = "";
        this.tuoi = 18;
        this.diemTrungBinh = 0.0;
    }

    public SinhVien(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this();
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Loi: tuoi phai nam trong khoang tu 18 den 100.");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Loi: diem trung binh phai nam trong khoang tu 0 den 10.");
        }
    }

    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8.0) {
            return "Gioi";
        }
        if (diemTrungBinh >= 6.5) {
            return "Kha";
        }
        if (diemTrungBinh >= 5.0) {
            return "Trung binh";
        }
        return "Yeu";
    }

    public void hienThiThongTin() {
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem trung binh: " + diemTrungBinh);
        System.out.println("Hoc luc: " + xepLoaiHocLuc());
    }
}
