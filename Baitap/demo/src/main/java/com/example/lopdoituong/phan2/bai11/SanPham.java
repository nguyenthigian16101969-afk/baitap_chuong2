package com.example.lopdoituong.phan2.bai11;

public class SanPham {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    public SanPham() {
        this("", "", 1.0, 0);
    }

    public SanPham(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Loi: don gia phai lon hon 0.");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("Loi: so luong ton kho khong duoc am.");
        }
    }

    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }

    public boolean banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("So luong ban phai lon hon 0.");
            return false;
        }
        if (soLuongBan > soLuongTonKho) {
            System.out.println("Het hang: khong du so luong trong kho.");
            return false;
        }
        soLuongTonKho -= soLuongBan;
        System.out.println("Ban hang thanh cong.");
        return true;
    }

    public void hienThiThongTin() {
        System.out.println("Ma san pham: " + maSanPham);
        System.out.println("Ten san pham: " + tenSanPham);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong ton kho: " + soLuongTonKho);
        System.out.println("Tong gia tri ton kho: " + tinhTongGiaTriTonKho());
    }
}
