package com.example.lopdoituong.phan2;

public class NhanVien {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public NhanVien() {
        this.maNhanVien = "";
        this.hoTen = "";
        this.luongCoBan = 1.0;
        this.soNgayCong = 0;
    }

    public NhanVien(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        this();
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Loi: luong co ban phai lon hon 0.");
        }
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("Loi: so ngay cong phai tu 0 den 31.");
        }
    }

    public double tinhLuongThucLinh() {
        return luongCoBan * soNgayCong / 26.0;
    }

    public void hienThi() {
        System.out.println("Ma nhan vien: " + maNhanVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Luong co ban: " + luongCoBan);
        System.out.println("So ngay cong: " + soNgayCong);
        System.out.println("Luong thuc linh: " + tinhLuongThucLinh());
    }
}
