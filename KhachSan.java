import java.util.Scanner;

/**
 * Lop KhachSan ke thua tu lop Nguoi va quan ly thong tin khach tro
 */
public class KhachSan extends Nguoi {
    private int soNgayTro;
    private String loaiPhong;
    private double giaPhong;

    // Constructor mac dinh
    public KhachSan() {
        super();
        this.soNgayTro = 0;
        this.loaiPhong = "";
        this.giaPhong = 0.0;
    }

    // Constructor co tham so
    public KhachSan(String hoTen, String ngaySinh, String soCMND,
            int soNgayTro, String loaiPhong, double giaPhong) {
        super(hoTen, ngaySinh, soCMND);
        this.soNgayTro = soNgayTro;
        this.loaiPhong = loaiPhong;
        this.giaPhong = giaPhong;
    }

    // Phuong thuc nhap thong tin khach tro
    @Override
    public void nhapThongTin() {
        Scanner scanner = new Scanner(System.in);

        // Nhap thong tin ca nhan
        super.nhapThongTin();

        // Nhap thong tin phong tro
        System.out.print("Nhap so ngay tro: ");
        this.soNgayTro = scanner.nextInt();
        scanner.nextLine(); // Doc bo ky tu xuong dong

        System.out.print("Nhap loai phong (VIP/Thuong/Don): ");
        this.loaiPhong = scanner.nextLine();

        System.out.print("Nhap gia phong moi ngay: ");
        this.giaPhong = scanner.nextDouble();
    }

    // Phuong thuc hien thi thong tin khach tro
    @Override
    public void hienThiThongTin() {
        System.out.println("=== THONG TIN KHACH TRO ===");
        super.hienThiThongTin();
        System.out.println("So ngay tro: " + soNgayTro);
        System.out.println("Loai phong: " + loaiPhong);
        System.out.println("Gia phong/ngay: " + giaPhong + " VND");
        System.out.println("Tong tien can tra: " + tinhTongTien() + " VND");
        System.out.println("==========================");
    }

    // Phuong thuc tinh tong tien can tra
    public double tinhTongTien() {
        return soNgayTro * giaPhong;
    }

    // Cac getter
    public int getSoNgayTro() {
        return soNgayTro;
    }

    public String getLoaiPhong() {
        return loaiPhong;
    }

    public double getGiaPhong() {
        return giaPhong;
    }

    // Cac setter
    public void setSoNgayTro(int soNgayTro) {
        this.soNgayTro = soNgayTro;
    }

    public void setLoaiPhong(String loaiPhong) {
        this.loaiPhong = loaiPhong;
    }

    public void setGiaPhong(double giaPhong) {
        this.giaPhong = giaPhong;
    }
}