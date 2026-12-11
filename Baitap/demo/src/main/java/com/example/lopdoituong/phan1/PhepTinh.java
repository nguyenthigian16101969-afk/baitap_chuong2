package com.example.lopdoituong.phan1;

public class PhepTinh {
    private final int x;
    private final int y;

    public PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int tinhTong() {
        return x + y;
    }
}
