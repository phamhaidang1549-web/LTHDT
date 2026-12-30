package main.java.chuong2.bt_chuong2;

public class Sanpham4 {

    // B1: Khai bao thuoc tinh
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    // B2: Tao ham tao / Constructor
    public Sanpham4(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.setDonGia(donGia);
        this.setSoLuongTonKho(soLuongTonKho);
    }

    // B3: Getter
    public String getMaSanPham() {
        return this.maSanPham;
    }

    public String getTenSanPham() {
        return this.tenSanPham;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public int getSoLuongTonKho() {
        return this.soLuongTonKho;
    }

    // B4: Setter
    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia phai lon hon 0");
        }
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("So luong ton kho khong duoc nho hon 0");
        }
    }

    // Tinh tong gia tri ton kho
    double tinhTongGiaTriTonKho() {
        return this.donGia * this.soLuongTonKho;
    }

    // Ban hang
    void banHang(int soLuongBan) {

        if (soLuongBan <= this.soLuongTonKho) {
            this.soLuongTonKho = this.soLuongTonKho - soLuongBan;
            System.out.println("Ban hang thanh cong");
        } else {
            System.out.println("Khong du hang");
        }
    }

    // Hien thi
    void hienThi() {
        System.out.println("Ma san pham: " + this.maSanPham);
        System.out.println("Ten san pham: " + this.tenSanPham);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("So luong ton kho: " + this.soLuongTonKho);
        System.out.println("Tong gia tri ton kho: " + this.tinhTongGiaTriTonKho());
    }

    // Ham main
    public static void main(String[] args) {

        Sanpham4 sp1 = new Sanpham4(
                "SP01",
                "Laptop",
                20000000,
                10);
        sp1.hienThi();
        System.out.println("=== BAN HANG ===");
        sp1.banHang(3);
        sp1.hienThi();
    }
}