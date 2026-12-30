package main.java.chuong2.bt_chuong2;

public class Sanpham2 {

    // B1: Khai bao thuoc tinh
    String tenSp;
    double donGia;
    double giamGia;

    // B2: Tao ham tao / Constructor
    public Sanpham2(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Constructor 2 tham so
    public Sanpham2(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // B3: Phuong thuc tinh thue nhap khau
    private double getThueNhapKhau() {
        return this.donGia * 0.10;
    }

    // Phuong thuc xuat
    public void xuat() {
        System.out.println("Ten san pham: " + this.tenSp);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("Giam gia: " + this.giamGia);
        System.out.println("Thue nhap khau: " + this.getThueNhapKhau());
    }

    // Ham main
    public static void main(String[] args) {

        // Tao san pham co giam gia
        Sanpham2 sp1 = new Sanpham2(
                "Laptop",
                20000000,
                1000000);

        // Tao san pham khong giam gia
        Sanpham2 sp2 = new Sanpham2(
                "Chuot",
                500000);

        // Xuat san pham 1
        System.out.println("=== SAN PHAM 1 ===");
        sp1.xuat();

        // Xuat san pham 2
        System.out.println("=== SAN PHAM 2 ===");
        sp2.xuat();
    }
}