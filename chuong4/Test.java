import java.util.*;
class Persion {
    private int Masinhvien;
    private double Diemtoan;
    private double Diemly;
    private double Diemhoa;

    // Constructor
    public Persion(int masv, double toan, double ly, double hoa) {
        this.Masinhvien = masv;
        this.Diemtoan = toan;
        this.Diemly = ly;
        this.Diemhoa = hoa;
    }

    // Hàm nhập (static): dữ liệu dạng "1;9;9;9"
    public static Persion Input(String s) {
        String[] parts = s.split(";");
        if (parts.length == 4) {
            int masv = Integer.parseInt(parts[0]);
            double toan = Double.parseDouble(parts[1]);
            double ly = Double.parseDouble(parts[2]);
            double hoa = Double.parseDouble(parts[3]);
            return new Persion(masv, toan, ly, hoa);
        } else {
            System.out.println("Dữ liệu không hợp lệ!");
            return null;
        }
    }

    // Hiển thị
    public void Display() {
        System.out.println("Sinh vien co ma la: " + Masinhvien +
                " duoc " + Diemtoan + " toan, " +
                Diemly + " ly, " +
                Diemhoa + " hoa.");
    }

    // Getter
    public int getMasinhvien() {
        return Masinhvien;
    }
}

// Lớp Test
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Persion> list = new ArrayList<>();
        Map<Integer, Persion> map = new HashMap<>();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhap 5 sinh vien vao ArrayList");
            System.out.println("2. Nhap 5 sinh vien vao Map");
            System.out.println("3. Tim kiem sinh vien theo ma");
            System.out.println("4. Hien thi danh sach 10 sinh vien");
            System.out.println("5. Thoat");
            System.out.print("Chon: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.println("Nhap 5 sinh vien (dang: Masv;Toan;Ly;Hoa):");
                    for (int i = 0; i < 5; i++) {
                        String s = sc.nextLine();
                        Persion sv = Persion.Input(s);
                        if (sv != null) list.add(sv);
                    }
                    break;

                case 2:
                    System.out.println("Nhap 5 sinh vien (dang: Masv;Toan;Ly;Hoa):");
                    for (int i = 0; i < 5; i++) {
                        String s = sc.nextLine();
                        Persion sv = Persion.Input(s);
                        if (sv != null) map.put(sv.getMasinhvien(), sv);
                    }
                    break;

                case 3:
                    System.out.print("Nhap ma sinh vien can tim: ");
                    int masv = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;
                    for (Persion sv : list) {
                        if (sv.getMasinhvien() == masv) {
                            sv.Display();
                            found = true;
                            break;
                        }
                    }
                    if (!found && map.containsKey(masv)) {
                        map.get(masv).Display();
                        found = true;
                    }
                    if (!found) System.out.println("Khong tim thay sinh vien!");
                    break;

                case 4:
                    System.out.println("Danh sach sinh vien trong Array1List:");
                    for (Persion sv : list) {
                        sv.Display();
                    }
                    System.out.println("Danh sach sinh vien trong Map:");
                    for (Persion sv : map.values()) {
                        sv.Display();
                    }
                    break;

                case 5:
                    System.out.println("Ket thuc chuong trinh.");
                    return;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
