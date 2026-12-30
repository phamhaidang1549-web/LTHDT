package main.java.chuong2.bt_chuong2;

public class Employee {
    String hoTen;
    String cccd;

    // Constructor không tham số
    public Employee() {
        this.hoTen = "";
        this.cccd = "";
    }

    // Constructor có tham số
    public Employee(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    // Phương thức nhập
    void nhap() {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();

        System.out.print("Nhap can cuoc cong dan: ");
        this.cccd = sc.nextLine();
        // sc.close(); // Không nên đóng Scanner nếu bạn vẫn cần sử dụng System.in sau này
        sc.close();
    }

    // Phương thức xuất
    void xuat() {
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("Can cuoc cong dan: " + this.cccd);
    }

    public static void main(String[] args) {
        Employee nv = new Employee();

        nv.nhap();
        nv.xuat();
    }
}

