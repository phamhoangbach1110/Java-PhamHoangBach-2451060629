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
        System.out.println("===== QUẢN LÝ NGÔN NGỮ =====");
        System.out.println("1. Thêm ngôn ngữ");
        System.out.println("2. In danh sách");
        System.out.println("3. Xóa theo mã");
        System.out.println("4. Tìm theo mã");
        System.out.println("5. Ghi danh sách ra file");
        System.out.println("6. Tải danh sách từ file");
        System.out.println("0. Thoát");
    }

    public NgonNgu nhapNgonNgu() {
        System.out.print("Loại ngôn ngữ (1: nói, 2: lập trình): ");
        int loai = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Mã ngôn ngữ: ");
        String ma = scanner.nextLine().trim();
        System.out.print("Tên ngôn ngữ: ");
        String ten = scanner.nextLine().trim();
        System.out.print("Quốc gia: ");
        String quocGia = scanner.nextLine().trim();

        if (loai == 1) {
            System.out.print("Hệ chữ viết: ");
            String heChuViet = scanner.nextLine().trim();
            System.out.print("Số chữ cái: ");
            long soChuCai = Long.parseLong(scanner.nextLine().trim());
            System.out.print("Số thanh điệu: ");
            long soThanhDieu = Long.parseLong(scanner.nextLine().trim());
            System.out.print("Hướng viết: ");
            String huongViet = scanner.nextLine().trim();
            return new NgonNguNoi(ma, ten, quocGia, heChuViet, soChuCai, soThanhDieu, huongViet);
        }

        if (loai == 2) {
            System.out.print("Mô hình: ");
            String moHinh = scanner.nextLine().trim();
            System.out.print("Trình biên dịch: ");
            String trinhBienDich = scanner.nextLine().trim();
            System.out.print("Tác giả: ");
            String tacGia = scanner.nextLine().trim();
            return new NgonNguLapTrinh(ma, ten, quocGia, moHinh, trinhBienDich, tacGia);
        }

        throw new IllegalArgumentException("Loại ngôn ngữ chỉ được là 1 hoặc 2!");
    }

    public void xuLyLuaChon(int luaChon) {
        try {
            switch (luaChon) {
                case 1:
                    management.themPhanTu(nhapNgonNgu());
                    System.out.println("Đã thêm ngôn ngữ vào danh sách.");
                    break;
                case 2:
                    management.inDS();
                    break;
                case 3:
                    System.out.print("Mã ngôn ngữ cần xóa: ");
                    String maXoa = scanner.nextLine().trim();
                    if (management.xoaPhanTu(maXoa)) {
                        System.out.println("Đã xóa ngôn ngữ có mã " + maXoa);
                    } else {
                        System.out.println("Không tìm thấy mã " + maXoa);
                    }
                    break;
                case 4:
                    System.out.print("Mã ngôn ngữ cần tìm: ");
                    String maTim = scanner.nextLine().trim();
                    NgonNgu ketQua = management.timPhanTu(maTim);
                    if (ketQua != null) {
                        System.out.println(ketQua.hienThiThongTin());
                    } else {
                        System.out.println("Không tìm thấy mã " + maTim);
                    }
                    break;
                case 5:
                    System.out.print("Tên file cần ghi: ");
                    String fileGhi = scanner.nextLine().trim();
                    System.out.print("Định dạng (1: văn bản, 2: nhị phân): ");
                    boolean ghiVanBan = scanner.nextLine().trim().equals("1");
                    management.ghiDS(fileGhi, ghiVanBan);
                    System.out.println("Đã ghi danh sách ra file " + fileGhi);
                    break;
                case 6:
                    System.out.print("Tên file cần tải: ");
                    String fileTai = scanner.nextLine().trim();
                    System.out.print("Định dạng (1: văn bản, 2: nhị phân): ");
                    boolean taiVanBan = scanner.nextLine().trim().equals("1");
                    management.taiDS(fileTai, taiVanBan);
                    System.out.println("Đã tải danh sách từ file " + fileTai);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } catch (IOException e) {
            System.out.println("Lỗi file: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi dữ liệu: " + e.getMessage());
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
                System.out.print("Lựa chọn của bạn: ");
                luaChon = Integer.parseInt(console.scanner.nextLine().trim());
                console.xuLyLuaChon(luaChon);
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn phải là số!");
            } finally {
                System.out.println();
            }
        }

        console.scanner.close();
        System.out.println("Tạm biệt!");
    }
}
