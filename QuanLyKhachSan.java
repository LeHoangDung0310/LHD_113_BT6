import java.util.ArrayList;
import java.util.Scanner;

/**
 * Lop QuanLyKhachSan quan ly danh sach cac khach tro
 */
public class QuanLyKhachSan {
    private ArrayList<KhachSan> danhSachKhachTro;
    private Scanner scanner;

    // Constructor
    public QuanLyKhachSan() {
        this.danhSachKhachTro = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    // Phuong thuc nhap danh sach khach tro
    public void nhapDanhSachKhachTro() {
        System.out.print("Nhap so luong khach tro: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Doc bo ky tu xuong dong

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- NHAP THONG TIN KHACH TRO THU " + (i + 1) + " ---");
            KhachSan khach = new KhachSan();
            khach.nhapThongTin();
            danhSachKhachTro.add(khach);
        }

        System.out.println("\nDa nhap thanh cong " + n + " khach tro!");
    }

    // Phuong thuc hien thi danh sach tat ca khach tro
    public void hienThiDanhSachKhachTro() {
        if (danhSachKhachTro.isEmpty()) {
            System.out.println("Khong co khach tro nao trong khach san!");
            return;
        }

        System.out.println("\n=== DANH SACH TAT CA KHACH TRO ===");
        for (int i = 0; i < danhSachKhachTro.size(); i++) {
            System.out.println("\nKhach tro so " + (i + 1) + ":");
            danhSachKhachTro.get(i).hienThiThongTin();
        }
    }

    // Phuong thuc tim khach tro theo so CMND
    public KhachSan timKhachTroTheoCMND(String soCMND) {
        for (KhachSan khach : danhSachKhachTro) {
            if (khach.getSoCMND().equals(soCMND)) {
                return khach;
            }
        }
        return null;
    }

    // Phuong thuc tinh tien va tra phong
    public void tinhTienTraPhong() {
        System.out.print("Nhap so CMND cua khach can tra phong: ");
        String soCMND = scanner.nextLine();

        KhachSan khach = timKhachTroTheoCMND(soCMND);

        if (khach != null) {
            System.out.println("\n=== THONG TIN KHACH TRA PHONG ===");
            khach.hienThiThongTin();

            double tongTien = khach.tinhTongTien();
            System.out.println("\nSo tien can tra: " + tongTien + " VND");

            System.out.print("Ban co muon xoa khach nay khoi danh sach? (y/n): ");
            String luaChon = scanner.nextLine();

            if (luaChon.equalsIgnoreCase("y")) {
                danhSachKhachTro.remove(khach);
                System.out.println("Da xoa khach tro khoi danh sach!");
            }
        } else {
            System.out.println("Khong tim thay khach tro voi so CMND: " + soCMND);
        }
    }

    // Phuong thuc xoa khach tro theo so CMND
    public void xoaKhachTro() {
        System.out.print("Nhap so CMND cua khach can xoa: ");
        String soCMND = scanner.nextLine();

        KhachSan khach = timKhachTroTheoCMND(soCMND);

        if (khach != null) {
            System.out.println("\nThong tin khach can xoa:");
            khach.hienThiThongTin();

            System.out.print("Ban co chac chan muon xoa khach nay? (y/n): ");
            String xacNhan = scanner.nextLine();

            if (xacNhan.equalsIgnoreCase("y")) {
                danhSachKhachTro.remove(khach);
                System.out.println("Da xoa khach tro thanh cong!");
            } else {
                System.out.println("Huy bo thao tac xoa!");
            }
        } else {
            System.out.println("Khong tim thay khach tro voi so CMND: " + soCMND);
        }
    }

    // Phuong thuc hien thi menu
    public void hienThiMenu() {
        System.out.println("\n=== QUAN LY KHACH SAN ===");
        System.out.println("1. Nhap danh sach khach tro");
        System.out.println("2. Hien thi tat ca khach tro");
        System.out.println("3. Tinh tien tra phong");
        System.out.println("4. Xoa khach tro");
        System.out.println("5. Thoat");
        System.out.print("Chon chuc nang (1-5): ");
    }

    // Phuong thuc chay chuong trinh chinh
    public void chayQuanLy() {
        int luaChon;

        do {
            hienThiMenu();
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Doc bo ky tu xuong dong

            switch (luaChon) {
                case 1:
                    nhapDanhSachKhachTro();
                    break;
                case 2:
                    hienThiDanhSachKhachTro();
                    break;
                case 3:
                    tinhTienTraPhong();
                    break;
                case 4:
                    xoaKhachTro();
                    break;
                case 5:
                    System.out.println("Cam on ban da su dung chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }
        } while (luaChon != 5);
    }

    // Getter cho danh sach khach tro
    public ArrayList<KhachSan> getDanhSachKhachTro() {
        return danhSachKhachTro;
    }
}