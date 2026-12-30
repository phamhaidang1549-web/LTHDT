package main.java.chuong2.bt_chuong2;

public class PhepTinh {
    int x;
    int y;

    // Constructor có tham số
    public PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Phương thức tính tổng
    int tinhTong() {
        return this.x + this.y;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Nhap x: ");
        int x = sc.nextInt();

        System.out.print("Nhap y: ");
        int y = sc.nextInt();

        // Tạo đối tượng và truyền x, y vào constructor
        PhepTinh pt = new PhepTinh(x, y);

        // Tính tổng và xuất kết quả
        System.out.println("Tong hai so la: " + pt.tinhTong());

        sc.close();
    }
}
