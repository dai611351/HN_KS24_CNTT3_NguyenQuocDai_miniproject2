import java.util.Scanner;

public class StudentManager {
    private Student[] students = new Student[100];
    private int count = 0;
    private Scanner sc = new Scanner(System.in);

    // FR1 – Thêm sinh viên
    public void themSinhVien() {
        System.out.print("Mã SV: ");
        String ma = sc.nextLine();
        if (timTheoMa(ma) != -1) {
            System.out.println(" Mã sinh viên đã tồn tại!");
            return;
        }

        System.out.print("Họ tên: ");
        String ten = sc.nextLine();

        System.out.print("Tuổi: ");
        int tuoi = Integer.parseInt(sc.nextLine());
        if (tuoi < 18 || tuoi > 30) {
            System.out.println(" Tuổi không hợp lệ!");
            return;
        }

        System.out.print("Giới tính: ");
        String gt = sc.nextLine();

        System.out.print("Điểm Toán: ");
        double toan = Double.parseDouble(sc.nextLine());
        System.out.print("Điểm Lý: ");
        double ly = Double.parseDouble(sc.nextLine());
        System.out.print("Điểm Hóa: ");
        double hoa = Double.parseDouble(sc.nextLine());

        if (!kiemTraDiem(toan, ly, hoa)) {
            System.out.println(" Điểm phải từ 0–10!");
            return;
        }

        students[count++] = new Student(ma, ten, tuoi, gt, toan, ly, hoa);
        System.out.println(" Thêm sinh viên thành công!");
    }

    // FR2 – Hiển thị
    public void hienThiDanhSach() {
        System.out.printf("%-10s %-20s %-5s %-8s %-6s %-6s%n",
                "MaSV", "HoTen", "Tuoi", "GT", "DTB", "XepLoai");
        for (int i = 0; i < count; i++) {
            students[i].hienThi();
        }
    }

    // FR3 – Tìm kiếm
    public void timSinhVien() {
        System.out.print("Nhập mã SV cần tìm: ");
        String ma = sc.nextLine();
        int idx = timTheoMa(ma);
        if (idx == -1) {
            System.out.println(" Không tìm thấy!");
        } else {
            students[idx].hienThi();
        }
    }

    // FR4 – Cập nhật
    public void capNhatSinhVien() {
        System.out.print("Nhập mã SV cần cập nhật: ");
        String ma = sc.nextLine();
        int idx = timTheoMa(ma);
        if (idx == -1) {
            System.out.println(" Không tìm thấy!");
            return;
        }

        System.out.print("Họ tên mới: ");
        students[idx].setHoTen(sc.nextLine());

        System.out.print("Tuổi mới: ");
        students[idx].setTuoi(Integer.parseInt(sc.nextLine()));

        System.out.print("Điểm Toán mới: ");
        students[idx].setDiemToan(Double.parseDouble(sc.nextLine()));
        System.out.print("Điểm Lý mới: ");
        students[idx].setDiemLy(Double.parseDouble(sc.nextLine()));
        System.out.print("Điểm Hóa mới: ");
        students[idx].setDiemHoa(Double.parseDouble(sc.nextLine()));

        System.out.println(" Cập nhật thành công!");
    }

    // FR5 – Xóa
    public void xoaSinhVien() {
        System.out.print("Nhập mã SV cần xóa: ");
        String ma = sc.nextLine();
        int idx = timTheoMa(ma);
        if (idx == -1) {
            System.out.println("Không tìm thấy!");
            return;
        }

        for (int i = idx; i < count - 1; i++) {
            students[i] = students[i + 1];
        }
        count--;
        System.out.println("Đã xóa sinh viên!");
    }

    // ===== HÀM PHỤ =====
    private int timTheoMa(String ma) {
        for (int i = 0; i < count; i++) {
            if (students[i].getMaSV().equalsIgnoreCase(ma)) return i;
        }
        return -1;
    }

    private boolean kiemTraDiem(double... ds) {
        for (double d : ds) {
            if (d < 0 || d > 10) return false;
        }
        return true;
    }
}
