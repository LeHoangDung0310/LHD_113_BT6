import java.util.Scanner;

public class Nguoi {
    protected String hoTen;
    protected String ngaySinh;
    protected String soCMND;

    // Constructor mac dinh
    public Nguoi() {
        this.hoTen = "";
        this.ngaySinh = "";
        this.soCMND = "";
    }

    // Constructor co tham so
    public Nguoi(String hoTen, String ngaySinh, String soCMND) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.soCMND = soCMND;
    }

    // Phuong thuc nhap thong tin
    public void nhapThongTin() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ho va ten: ");
        this.hoTen = scanner.nextLine();

        System.out.print("Nhap ngay sinh (dd/mm/yyyy): ");
        this.ngaySinh = scanner.nextLine();

        System.out.print("Nhap so CMND: ");
        this.soCMND = scanner.nextLine();
    }

    // Phuong thuc hien thi thong tin
    public void hienThiThongTin() {
        System.out.println("Ho va ten: " + hoTen);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("So CMND: " + soCMND);
    }

    // Cac getter
    public String getHoTen() {
        return hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public String getSoCMND() {
        return soCMND;
    }

    // Cac setter
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public void setSoCMND(String soCMND) {
        this.soCMND = soCMND;
    }
}