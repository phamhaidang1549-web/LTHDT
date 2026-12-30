package main.java.chuong2.bt_chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class BaiArrayList5 {
    static ArrayList<String> list =new ArrayList<>();
    static Scanner sc =new Scanner(System.in);
    // Nhap danh sach
    public static void nhap() {
        System.out.print("Nhap so luong ho ten: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten thu "+ (i + 1) + ": ");
            String hoTen = sc.nextLine();
            list.add(hoTen);
        }
    }

    // Xuat danh sach
    public static void xuat() {
        System.out.println("\nDanh sach:");
        for (String hoTen : list) {
            System.out.println(hoTen);
        }
    }

    // Ngau nhien
    public static void ngaunhien() {
        Collections.shuffle(list);
        System.out.println("\nDanh sach ngau nhien:");
        xuat();
    }
    // Sap xep giam dan
    public static void sapxep() {
        Collections.sort(list);
        Collections.reverse(list);
        System.out.println("\nDanh sach giam dan:");
        xuat();
    }

    // Tim va xoa
    public static void xoa() {
        sc.nextLine();
        System.out.print("Nhap ho ten can xoa: ");
        String tenCanXoa =sc.nextLine();
        boolean timThay = false;
        for (int i = 0;i < list.size();i++) {
            if (list.get(i).equalsIgnoreCase(tenCanXoa)) {
                list.remove(i);
                timThay = true;
                System.out.println("Da xoa!");
                break;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay");
        }
    }

    // Menu
    public static void menu() {
        int chon;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap danh sach");
            System.out.println("2. Xuat danh sach");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Ket thuc");
            System.out.print("Chon: ");
            chon = sc.nextInt();
            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    ngaunhien();
                    break;
                case 4:
                    sapxep();
                    break;
                case 5:
                    xoa();
                    break;
                case 6:
                    System.out.println("Ket thuc");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        } while (chon != 6);
    }

    public static void main(String[] args) {

        menu();
    }
}