package main.java.chuong2;

public class sinhvien {
    int maSV;
    String hoTen;

    public sinhvien() {
        this.maSV = 123;
        this.hoTen = "Nguyen Van A";
    }

    public sinhvien(int maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    void hienthi() {
        System.out.println(" Ma sinh vien : " + this.maSV + "\n Ho ten : " + this.hoTen);
    }
    //phuong thuc nhap scanner
    void nhap() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print(" Nhap ma sinh vien : ");
        this.maSV = sc.nextInt();
        sc.nextLine(); // consume the newline character
        System.out.print(" Nhap ho ten sinh vien : ");
        this.hoTen = sc.nextLine();
    sc.close();
    }
    
    public static void main(String[] args) {
        sinhvien sv1 = new sinhvien();
        sinhvien sv2 = new sinhvien(456, "Tran Van B");
        sinhvien sv3 = new sinhvien();
        sv3.nhap();
        sv1.hienthi();
        sv2.hienthi();
        sv3.hienthi();
    }
}
