package com.example.lopdoituong.phan2;

public class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    public HinhChuNhat() {
        this(1.0, 1.0);
    }

    public HinhChuNhat(double chieuDai, double chieuRong) {
        this.chieuDai = 1.0;
        this.chieuRong = 1.0;
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("Loi: chieu dai phai lon hon 0.");
        }
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("Loi: chieu rong phai lon hon 0.");
        }
    }

    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    public boolean kiemTraHinhVuong() {
        return Double.compare(chieuDai, chieuRong) == 0;
    }
}
