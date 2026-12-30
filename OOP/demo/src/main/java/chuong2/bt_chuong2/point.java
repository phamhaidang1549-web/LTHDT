//Xây dựng lớp Point trong hình học không gian hai chiều (2D) bao gồm các thuộc tính và phương thức sau:
//- Thuộc tính: tung độ x, hoành độ y
//- Phương thức:
//+ Constructor: Khởi tạo giá trị ban đầu cho tung độ và hoành độ bằng 0
//+ Khởi gán: gán giá trị cho tung độ và hoành độ thông qua tham số
//+ Di chuyển: Di chuyển tung độ và hoành độ đến vị trí mới bằng cách cộng thêm giá trị của tham số
//+ Hiển thị: Hiển thị giá trị tung độ và hoành độ lên màn hình console
package main.java.chuong2.bt_chuong2;

public class point {
    int x,y;
    public point() {
        this.x = 0;
        this.y = 0;
    }
    public void khoiGan(int a, int b) {
        this.x = a;
        this.y = b;
    }
    public void diChuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
    public void hienThi() {
        System.out.println("Tung do: " + this.x + ", Hoanh do: " + this.y);
    }
    void hien_thi() {
        System.out.print("Toa do: ");
        System.out.print("(x, y) = (" + x + "," + y + ")\n");
    }
    public static void main(String[] args) {
        point p1 = new point();
        p1.hienThi();
        p1.khoiGan(3, 5);
        p1.hienThi();
        p1.diChuyen(2, 5);
        p1.hienThi();

        p1.hien_thi();
        p1.khoiGan(3, 5);
        p1.hien_thi();
        p1.diChuyen(2, 5);
        p1.hien_thi();
    }
}
