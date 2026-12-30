
package main.java.chuong2.bt_chuong2;

public class Sanpham1 {
    String tenSp;
    double donGia;
    double giamGia;

    // Constructor khong tham so
    public Sanpham1() {
        this.tenSp = "";
        this.donGia = 0;
        this.giamGia = 0;
    }

    // Constructor co 3 tham so
    public Sanpham1(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Phuong thuc tinh thue nhap khau
    double getThueNhapKhau() {
        return this.donGia * 0.1;
    }

    // Phuong thuc nhap
    void nhap() {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        this.tenSp = sc.nextLine();

        System.out.print("Nhap don gia: ");
        this.donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap giam gia: ");
        this.giamGia = Double.parseDouble(sc.nextLine());

        sc.close();
    }

    // Phuong thuc xuat
    void xuat() {
        System.out.println("Ten san pham: " + this.tenSp);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("Giam gia: " + this.giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {

        // Tao 2 doi tuong san pham
        Sanpham1 sp1 = new Sanpham1();
        Sanpham1 sp2 = new Sanpham1();

        // Nhap thong tin
        System.out.println("===== NHAP SAN PHAM 1 =====");
        sp1.nhap();

        System.out.println("\n===== NHAP SAN PHAM 2 =====");
        sp2.nhap();

        // Xuat thong tin
        System.out.println("\n===== THONG TIN SAN PHAM 1 =====");
        sp1.xuat();

        System.out.println("\n===== THONG TIN SAN PHAM 2 =====");
        sp2.xuat();
    }
}
