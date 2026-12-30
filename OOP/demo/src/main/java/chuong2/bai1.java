package main.java.chuong2;

public class bai1 {
    //khai bao thuoc tinh
    int x,y;
    //constructor/ham khoi tao khong co tham so
    public bai1() {
        this.x = 10;
        this.y = 20;
    }
    //khai bao phuong thuc/ham
    void hienthi() {
        //System.out.println(" Ho ten : Nguyen Van A " + " tuoi : 20 ");
        System.out.println(" so x la " + this.x + " so y la " + this.y);
    }
    String hoten;
    public static void main(String[] args) {
        bai1 b1 = new bai1();
        b1.hienthi();

    }
}
