package com.example.lopdoituong.phan1;

import java.util.Scanner;

final class Bai5 {
    private Bai5() {
    }

    static void run(Scanner scanner) {
        HCN hcn = new HCN();
        hcn.nhap_hcn(scanner);
        System.out.println("Dien tich: " + hcn.dien_tich());
        hcn.isSquare();
    }
}
