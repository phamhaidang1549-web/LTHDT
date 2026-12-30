package main.java.chuong2.bt_chuong2;

public class NhanVien {

    // B1: Khai bao thuoc tinh
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    // B2: Tao ham tao
    public NhanVien() {
        this.maNhanVien = "";
        this.hoTen = "";
        this.luongCoBan = 0;
        this.soNgayCong = 0;
    }

    public NhanVien(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        this.setLuongCoBan(luongCoBan);
        this.setSoNgayCong(soNgayCong);
    }

    // B3: Getter
    public String getMaNhanVien() {
        return this.maNhanVien;
    }

    public String getHoTen() {
        return this.hoTen;
    }

    public double getLuongCoBan() {
        return this.luongCoBan;
    }

    public int getSoNgayCong() {
        return this.soNgayCong;
    }

    // B4: Setter
    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Luong co ban phai lon hon 0");
        }
    }

    public void setSoNgayCong(int soNgayCong) {

        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("So ngay cong chi tu 0 den 31");
        }
    }

    // Tinh luong thuc linh
    double tinhLuongThucLinh() {
        return this.luongCoBan * this.soNgayCong / 26;
    }

    // Hien thi
    void hienthi() {
        System.out.println("Ma nhan vien: " + this.maNhanVien);
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("Luong co ban: " + this.luongCoBan);
        System.out.println("So ngay cong: " + this.soNgayCong);
        System.out.println("Luong thuc linh: " + this.tinhLuongThucLinh());
    }

    // Ham main
    public static void main(String[] args) {
        NhanVien nv1 = new NhanVien(
                "NV01",
                "Nguyen Van An",
                10000000,
                26);

        nv1.hienthi();
    }
}