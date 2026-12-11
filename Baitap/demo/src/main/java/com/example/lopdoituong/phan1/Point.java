package com.example.lopdoituong.phan1;

public class Point {
    private int x;
    private int y;

    public Point() {
        this.x = 0;
        this.y = 0;
    }

    public void khoi_gan(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public void hien_thi() {
        System.out.println("Toa do (x, y) = (" + x + ", " + y + ")");
    }
}
