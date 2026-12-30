package main.java.chuong2.bt_chuong2;

public class Sanpham3 {

    // B1: Khai bao thuoc tinh
    private String tenSp;
    private double donGia;
    private double giamGia;

    // B2: Tao ham tao / Constructor
    public Sanpham3(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // B3: Getter
    public String getTenSp() {
        return this.tenSp;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    // B4: Setter
    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Phuong thuc tinh thue nhap khau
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

        // Tao doi tuong
        Sanpham3 sp1 = new Sanpham3(
                "Laptop",
                20000000,
                1000000);

        // Su dung getter
        System.out.println("Ten san pham: "
                + sp1.getTenSp());

        // Su dung setter
        sp1.setGiamGia(1500000);

        // Xuat thong tin
        sp1.xuat();
    }
}