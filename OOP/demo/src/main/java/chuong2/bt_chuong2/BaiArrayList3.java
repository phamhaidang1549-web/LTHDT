package main.java.chuong2.bt_chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class BaiArrayList3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> danhSach = new ArrayList<>();
        System.out.print("Nhap so luong sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten sinh vien thu " + (i + 1) + ": ");
            String ten = sc.nextLine();
            danhSach.add(ten);
        }
        System.out.println("\nDanh sach sinh vien:");
        for (String ten : danhSach) {
            System.out.println(ten);
        }
        System.out.println("Tong so sinh vien: " + danhSach.size());
    }
}