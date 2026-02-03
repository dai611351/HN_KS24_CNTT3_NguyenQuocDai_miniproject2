public class Student {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private String gioiTinh;
    private double diemToan;
    private double diemLy;
    private double diemHoa;

    public Student(String maSV, String hoTen, int tuoi, String gioiTinh,
                   double diemToan, double diemLy, double diemHoa) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
        this.diemToan = diemToan;
        this.diemLy = diemLy;
        this.diemHoa = diemHoa;
    }

    // Getter
    public String getMaSV() { return maSV; }
    public String getHoTen() { return hoTen; }
    public int getTuoi() { return tuoi; }
    public String getGioiTinh() { return gioiTinh; }
    public double getDiemToan() { return diemToan; }
    public double getDiemLy() { return diemLy; }
    public double getDiemHoa() { return diemHoa; }

    // Setter (KHÔNG có setter cho maSV)
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public void setTuoi(int tuoi) { this.tuoi = tuoi; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    public void setDiemToan(double diemToan) { this.diemToan = diemToan; }
    public void setDiemLy(double diemLy) { this.diemLy = diemLy; }
    public void setDiemHoa(double diemHoa) { this.diemHoa = diemHoa; }

    public double tinhDiemTB() {
        return (diemToan + diemLy + diemHoa) / 3;
    }

    public String xepLoai() {
        double tb = tinhDiemTB();
        if (tb >= 8 && diemToan >= 5 && diemLy >= 5 && diemHoa >= 5) return "Giỏi";
        if (tb >= 6.5) return "Khá";
        if (tb >= 5) return "Trung bình";
        return "Yếu";
    }

    public void hienThi() {
        System.out.printf("%-10s %-20s %-5d %-8s %-6.2f %-6.2f%n",
                maSV, hoTen, tuoi, gioiTinh, tinhDiemTB(), xepLoai());
    }
}
