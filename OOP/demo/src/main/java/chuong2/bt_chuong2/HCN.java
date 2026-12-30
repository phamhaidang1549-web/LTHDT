
package main.java.chuong2.bt_chuong2;

public class HCN {
    int Dai;
    int Rong;

    // Constructor khong tham so
    public HCN() {
        this.Dai = 0;
        this.Rong = 0;
    }

    // Constructor co 2 tham so
    public HCN(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }

    // Phuong thuc nhap HCN
    void nhap_hcn() {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        this.Dai = sc.nextInt();

        System.out.print("Nhap chieu rong: ");
        this.Rong = sc.nextInt();

        sc.close();
    }

    // Phuong thuc tinh dien tich
    int dien_tich() {
        return this.Dai * this.Rong;
    }

    // Phuong thuc kiem tra hinh vuong
    void isSquare() {
        if (this.Dai == this.Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    public static void main(String[] args) {

        // Tao doi tuong
        HCN hcn = new HCN();

        // Nhap kich thuoc
        hcn.nhap_hcn();

        // Xuat dien tich
        System.out.println("Dien tich HCN: " + hcn.dien_tich());

        // Kiem tra hinh vuong
        hcn.isSquare();
    }
}
