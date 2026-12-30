
package main.java.chuong2.bt_chuong2;

public class Student {
    String ten;
    double diemToan;
    double diemHoa;

    // Constructor co 3 tham so
    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    // Phuong thuc tinh diem trung binh
    double tinhDiemTB() {
        return (this.diemToan + this.diemHoa) / 2;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Nhap ten sinh vien: ");
        String ten = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        double diemToan = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        double diemHoa = sc.nextDouble();

        sc.close();

        // Tao doi tuong Student
        Student sv = new Student(ten, diemToan, diemHoa);

        // Xuat ket qua
        System.out.println("Ten sinh vien: " + sv.ten);
        System.out.println("Diem Toan: " + sv.diemToan);
        System.out.println("Diem Hoa: " + sv.diemHoa);
        System.out.println("Diem trung binh: " + sv.tinhDiemTB());
    }
}
