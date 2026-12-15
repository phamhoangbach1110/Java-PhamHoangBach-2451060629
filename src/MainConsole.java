import java.io.IOException;
import java.util.Scanner;

public class MainConsole {

    private Management management;
    private Scanner scanner;

    public MainConsole() {
        management = new Management();
        scanner = new Scanner(System.in);
    }

    public void hienMenu() {
        System.out.println("===== QUAN LY NGON NGU =====");
        System.out.println("1. Them ngon ngu");
        System.out.println("2. In danh sach");
        System.out.println("3. Xoa theo ma");
        System.out.println("4. Tim theo ma");
        System.out.println("5. Ghi danh sach ra file");
        System.out.println("6. Tai danh sach tu file");
        System.out.println("0. Thoat");
    }

    public NgonNgu nhapNgonNgu() {
        System.out.print("Loai ngon ngu (1: noi, 2: lap trinh): ");
        int loai = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Ma ngon ngu: ");
        String ma = scanner.nextLine().trim();
        System.out.print("Ten ngon ngu: ");
        String ten = scanner.nextLine().trim();
        System.out.print("Quoc gia: ");
        String quocGia = scanner.nextLine().trim();

        if (loai == 1) {
            System.out.print("He chu viet: ");
            String heChuViet = scanner.nextLine().trim();
            System.out.print("So chu cai: ");
            long soChuCai = Long.parseLong(scanner.nextLine().trim());
            System.out.print("So thanh đieu: ");
            long soThanhDieu = Long.parseLong(scanner.nextLine().trim());
            System.out.print("Huong viet: ");
            String huongViet = scanner.nextLine().trim();
            return new NgonNguNoi(ma, ten, quocGia, heChuViet, soChuCai, soThanhDieu, huongViet);
        }

        if (loai == 2) {
            System.out.print("Mo hinh: ");
            String moHinh = scanner.nextLine().trim();
            System.out.print("Trinh bien dich: ");
            String trinhBienDich = scanner.nextLine().trim();
            System.out.print("Tac gia: ");
            String tacGia = scanner.nextLine().trim();
            return new NgonNguLapTrinh(ma, ten, quocGia, moHinh, trinhBienDich, tacGia);
        }

        throw new IllegalArgumentException("Loai ngon ngu chi đuoc la 1 hoặc 2!");
    }

    public void xuLyLuaChon(int luaChon) {
        try {
            switch (luaChon) {
                case 1:
                    management.themPhanTu(nhapNgonNgu());
                    System.out.println("Đa them ngon ngu vao danh sach.");
                    break;
                case 2:
                    management.inDS();
                    break;
                case 3:
                    System.out.print("Ma ngon ngu can xoa: ");
                    String maXoa = scanner.nextLine().trim();
                    if (management.xoaPhanTu(maXoa)) {
                        System.out.println("Đa xoa ngon ngu co ma " + maXoa);
                    } else {
                        System.out.println("Khong tim thay ma " + maXoa);
                    }
                    break;
                case 4:
                    System.out.print("Ma ngon ngu can tim: ");
                    String maTim = scanner.nextLine().trim();
                    NgonNgu ketQua = management.timPhanTu(maTim);
                    if (ketQua != null) {
                        System.out.println(ketQua.hienThiThongTin());
                    } else {
                        System.out.println("Khong tim thay ma " + maTim);
                    }
                    break;
                case 5:
                    System.out.print("Ten file can ghi: ");
                    String fileGhi = scanner.nextLine().trim();
                    System.out.print("Đinh dang (1: văn ban, 2: nhi phan): ");
                    boolean ghiVanBan = scanner.nextLine().trim().equals("1");
                    management.ghiDS(fileGhi, ghiVanBan);
                    System.out.println("Đa ghi danh sach ra file " + fileGhi);
                    break;
                case 6:
                    System.out.print("Ten file can tai: ");
                    String fileTai = scanner.nextLine().trim();
                    System.out.print("Đinh dang (1: văn ban, 2: nhi phan): ");
                    boolean taiVanBan = scanner.nextLine().trim().equals("1");
                    management.taiDS(fileTai, taiVanBan);
                    System.out.println("Đa tai danh sach tu file " + fileTai);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } catch (IOException e) {
            System.out.println("Loi file: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Loi du lieu: " + e.getMessage());
        } finally {
            System.out.println("--------------------------------");
        }
    }

    public static void main(String[] args) {
        MainConsole console = new MainConsole();
        int luaChon = -1;

        while (luaChon != 0) {
            console.hienMenu();
            try {
                System.out.print("Lua chon cua ban: ");
                luaChon = Integer.parseInt(console.scanner.nextLine().trim());
                console.xuLyLuaChon(luaChon);
            } catch (NumberFormatException e) {
                System.out.println("Lua chon phai la so!");
            } finally {
                System.out.println();
            }
        }

        console.scanner.close();
        System.out.println("Tam biet!");
    }
}
