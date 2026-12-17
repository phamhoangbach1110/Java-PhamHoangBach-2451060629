public class Main {
    public static void main(String[] args) {

        // ===== 1. Tạo đối tượng hợp lệ và dùng qua giao diện IAction =====
        System.out.println("=== 1. Dữ liệu hợp lệ ===");
        try {
            NgonNguNoi vi = new NgonNguNoi("VI", "Tieng Viet", "Viet Nam", "Latin", 29, 6, "Trai sang phai");
            NgonNguLapTrinh java = new NgonNguLapTrinh("JV", "Java", "My", "Hưong đoi tưong", "javac", "James Gosling");

            IAction[] danhSach = { vi, java };
            for (IAction a : danhSach) {
                System.out.println(a.hienThiThongTin());
                System.out.println("Loai: " + a.loaiNgonNgu());
                System.out.println("Đoc: " + a.docNoiDung("Xin chao\nJava"));
                System.out.println("Ghi: " + a.ghiNoiDung("Xin chao\nJava"));
                System.out.println("------------------------------");
            }

            System.out.println("Cau hop le : " + vi.kiemTraCuPhap("Xin chao cac ban."));
            System.out.println("Cau sai    : " + vi.kiemTraCuPhap("xin chao cac ban"));
            System.out.println("Cau rong   : " + vi.kiemTraCuPhap("   "));
            System.out.println("Ma hop le  : " + java.kiemTraCuPhap("int x = 5;"));
            System.out.println("Ma sai     : " + java.kiemTraCuPhap("if (x > 0) { x++; "));
        } catch (IllegalArgumentException e) {
            System.out.println("Loi du lieu: " + e.getMessage());
        } finally {
            System.out.println("[finally] Ket thuc phan 1.\n");
        }

        // ===== 2. Dữ liệu sai bị lớp cha / lớp con từ chối =====
        System.out.println("=== 2. Dữ liệu sai ===");
        try {
            new NgonNguNoi("", "Tieng Viet", "Viet Nam", "Latin", 29, 6, "Trai sang phai"); // mã rỗng -> lớp cha ném lỗi
        } catch (IllegalArgumentException e) {
            System.out.println("Loi du lieu: " + e.getMessage());
        }
        try {
            NgonNguNoi vi = new NgonNguNoi("VI", "Tieng Viet", "Viet Nam", "Latin", 29, 6, "Trai sang phai");vi.kiemTraCuPhap(null); // nội dung null -> lớp con ném lỗi
        } catch (IllegalArgumentException e) {
            System.out.println("Loi kiem tra: " + e.getMessage());
        } finally {
            System.out.println("[finally] Ket thuc phan 2.\n");
        }

        // ===== 3. Lỗi phát sinh từ phương thức của lớp con =====
        System.out.println("=== 3. Loi khi đoc (lớp con) ===");
        try {
            NgonNguLapTrinh java = new NgonNguLapTrinh("JV", "Java", "My", "Huong đoi tưong", "javac", "James Gosling");
            System.out.println(java.docNoiDung(null)); // nội dung null -> lỗi
        } catch (NullPointerException e) {
            System.out.println("Loi: Noi dung đoc khong đuoc đe null!");
        } finally {
            System.out.println("[finally] Ket thuc phan 3.");
        }
    }
}
