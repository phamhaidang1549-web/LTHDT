package main.java.chuong2.bt_chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class BaiArrayList4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {

            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            list.add(x);
        }sc.close();

        // Tang dan
        Collections.sort(list);
        System.out.println("Sap xep tang dan:");
        System.out.println(list);

        // Giam dan
        Collections.reverse(list);
        System.out.println("Sap xep giam dan:");
        System.out.println(list);
    }
}