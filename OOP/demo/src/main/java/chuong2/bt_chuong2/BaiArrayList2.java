package main.java.chuong2.bt_chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class BaiArrayList2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> list = new ArrayList<>();
        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");

            double x = sc.nextDouble();

            list.add(x);
        }

        double tong = 0;
        for (double x : list) {
            tong += x;
        }

        double trungBinh = tong / list.size();
        System.out.println("Danh sach: " + list);
        System.out.println("Tong = " + tong);
        System.out.println("Trung binh cong = " + trungBinh);
    }
}