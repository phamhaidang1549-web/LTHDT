package main.java.chuong2.bt_chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class BaiArrayList1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            list.add(x);
        }

        System.out.println("Danh sach: " + list);
        System.out.println("So luong phan tu: " + list.size());
    }
}