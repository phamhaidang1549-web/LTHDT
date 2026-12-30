package main.java.chuong2.bt_chuong2;

public class Sanpham {
    String tensp;
    double dongia;
    double giamgia;
    // Constructor khong co tham so
    public Sanpham() {
        this.tensp = "";
        this.dongia = 0;
        this.giamgia = 0;
    }
    // Constructor co 3 tham so
    public Sanpham(String tensp, double dongia, double giamgia) {
        this.tensp = tensp;
        this.dongia = dongia;
        this.giamgia = giamgia;
    }
    // phuong thuc tinh thue nhap khau
    double getThueNhapKhau() {
        return this.dongia * 0.1;
    }
    // phuong thuc nhap thong tin san pham
    void nhap() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Nhap ten san pham: ");
        this.tensp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        this.dongia = sc.nextDouble();
        System.out.print("Nhap giam gia: ");
        this.giamgia = sc.nextDouble();
        sc.close();
    }
    // phuong thuc xuat thong tin san pham
    void xuat() {
        System.out.println("Ten san pham: " + this.tensp);
        System.out.println("Don gia: " + this.dongia);
        System.out.println("Giam gia: " + this.giamgia);
        System.out.println("Thue nhap khau: " + this.getThueNhapKhau());
    }
    public static void main(String[] args) {
        Sanpham sp = new Sanpham();
        sp.nhap();
        sp.xuat();
    }
}