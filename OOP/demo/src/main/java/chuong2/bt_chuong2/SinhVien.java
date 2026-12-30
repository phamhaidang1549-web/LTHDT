package main.java.chuong2.bt_chuong2;

public class SinhVien {

    // B1: Khai bao thuoc tinh
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    // B2: Tao ham tao khong tham so
    public SinhVien() {
        this.maSinhVien = "";
        this.hoTen = "";
        this.tuoi = 18;
        this.diemTrungBinh = 0;
    }

    // Ham tao day du tham so
    public SinhVien(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.setTuoi(tuoi);
        this.setDiemTrungBinh(diemTrungBinh);
    }

    // B3: Getter
    public String getMaSinhVien() {
        return this.maSinhVien;
    }

    public String getHoTen() {
        return this.hoTen;
    }

    public int getTuoi() {
        return this.tuoi;
    }

    public double getDiemTrungBinh() {
        return this.diemTrungBinh;
    }

    // B4: Setter
    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setTuoi(int tuoi) {

        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Tuoi chi hop le tu 18 den 100");
        }
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0 && diemTrungBinh <= 10) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Diem chi hop le tu 0 den 10");
        }
    }

    // Phuong thuc xep loai hoc luc
    String xepLoaiHocLuc() {
        if (this.diemTrungBinh >= 8) {
            return "Gioi";

        } else if (this.diemTrungBinh >= 6.5) {
            return "Kha";

        } else if (this.diemTrungBinh >= 5) {
            return "Trung binh";

        } else {
            return "Yeu";
        }
    }

    // Phuong thuc hien thi thong tin
    void hienThiThongTin() {

        System.out.println("Ma sinh vien: " + this.maSinhVien);

        System.out.println("Ho ten: " + this.hoTen);

        System.out.println("Tuoi: " + this.tuoi);

        System.out.println("Diem trung binh: " + this.diemTrungBinh);

        System.out.println("Hoc luc: " + this.xepLoaiHocLuc());
    }

    public static void main(String[] args) {

        // Tao doi tuong sinh vien
        SinhVien sv1 = new SinhVien(
                "SV01",
                "Nguyen Van An",
                18,
                8.5);

        // Hien thi
        sv1.hienThiThongTin();

        // Kiem tra setter
        sv1.setDiemTrungBinh(11);
    }
}