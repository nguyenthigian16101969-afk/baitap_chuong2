package com.example.lopdoituong.phan1;

import java.util.Scanner;

final class Bai1 {
    private Bai1() {
    }

    static void run(Scanner scanner) {
        Point point = new Point();
        point.hien_thi();
        point.khoi_gan(3, 5);
        point.hien_thi();
        point.di_chuyen(2, 5);
        point.hien_thi();
    }
}
