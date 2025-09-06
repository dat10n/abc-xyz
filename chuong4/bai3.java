import java.util.Scanner;

class  Persion {
    private int Masinhvien;
    private double Diemtoan;
    private double Diemly;
    private double Diemhoa;

    // Hàm nhập dữ liệu: dạng "1;9;9;9"
    public void Input(String s) {
        String[] parts = s.split(";");
        if (parts.length == 4) {
            Masinhvien = Integer.parseInt(parts[0]);
            Diemtoan = Double.parseDouble(parts[1]);
            Diemly = Double.parseDouble(parts[2]);
            Diemhoa = Double.parseDouble(parts[3]);
        } else {
            System.out.println("Du lieu khong hop le !");
        }
    }

    // Hàm hiển thị
    public void Display() {
        System.out.println("Sinh vien co ma la: " + Masinhvien +
                " duoc " + Diemtoan + " toan, " +
                Diemly + " ly, " +
                Diemhoa + " hoa.");
    }
}

public class   bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Persion sv = new Persion();

        System.out.print("Nhap thong tin (dang: Masv;Toan;Ly;Hoa): ");
        String input = sc.nextLine();

        sv.Input(input);
        sv.Display();
    }
}
