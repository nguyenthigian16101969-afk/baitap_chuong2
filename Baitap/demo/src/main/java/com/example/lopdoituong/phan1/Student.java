package com.example.lopdoituong.phan1;

public class Student {
    private final String ten;
    private final double diemToan;
    private final double diemHoa;

    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    public double tinhDiemTrungBinh() {
        return (diemToan + diemHoa) / 2.0;
    }

    public String getTen() {
        return ten;
    }
}
