/**
 * Lop Main de chay chuong trinh quan ly khach san
 * 
 * Chuong trinh nay bao gom:
 * - Lop Nguoi: Quan ly thong tin ca nhan (ho ten, ngay sinh, so CMND)
 * - Lop KhachSan: Ke thua tu Nguoi, them thong tin ve phong tro
 * - Lop QuanLyKhachSan: Quan ly danh sach khach tro va cac chuc nang
 * 
 * Cac chuc nang chinh:
 * 1. Nhap danh sach khach tro
 * 2. Hien thi tat ca khach tro
 * 3. Tinh tien tra phong theo so CMND
 * 4. Xoa khach tro
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("===== CHUONG TRINH QUAN LY KHACH SAN =====");
        System.out.println("Tac gia: [Ten cua ban]");
        System.out.println("Ngay tao: 19/09/2025");
        System.out.println("==========================================");

        // Tao doi tuong quan ly khach san
        QuanLyKhachSan quanLy = new QuanLyKhachSan();

        // Chay chuong trinh quan ly
        quanLy.chayQuanLy();
    }
}