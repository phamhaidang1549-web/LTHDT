package main.java.chuong2.bt_chuong2;

public class HinhChuNhat {

    // B1: Khai bao thuoc tinh
    private double chieuDai;
    private double chieuRong;

    // B2: Tao ham tao khong tham so
    public HinhChuNhat() {
        this.chieuDai = 1.0;
        this.chieuRong = 1.0;
    }

    // Ham tao co tham so
    public HinhChuNhat(double chieuDai, double chieuRong) {
        this.setChieuDai(chieuDai);
        this.setChieuRong(chieuRong);
    }

    // B3: Getter
    public double getChieuDai() {
        return this.chieuDai;
    }

    public double getChieuRong() {
        return this.chieuRong;
    }

    // B4: Setter
    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("Chieu dai phai lon hon 0");
        }
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("Chieu rong phai lon hon 0");
        }
    }

    // Tinh chu vi
    double tinhChuVi() {
        return (this.chieuDai + this.chieuRong) * 2;
    }

    // Tinh dien tich
    double tinhDienTich() {
        return this.chieuDai * this.chieuRong;
    }

    // Kiem tra hinh vuong
    boolean kiemTraHinhVuong() {
        return this.chieuDai == this.chieuRong;
    }

    // Ham main
    public static void main(String[] args) {
        HinhChuNhat hcn1 = new HinhChuNhat(5, 5);
        System.out.println("Chieu dai: " + hcn1.getChieuDai());
        System.out.println("Chieu rong: " + hcn1.getChieuRong());
        System.out.println("Chu vi: " + hcn1.tinhChuVi());
        System.out.println("Dien tich: " + hcn1.tinhDienTich());

        if (hcn1.kiemTraHinhVuong()) {
            System.out.println("Day la hinh vuong");
        } else {
            System.out.println("Day la hinh chu nhat");
        }
    }
}