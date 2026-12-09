public class Main {
    public static void main(String[] args) {

        // ===== 1. Tạo đối tượng hợp lệ và dùng qua giao diện IAction =====
        System.out.println("=== 1. Dữ liệu hợp lệ ===");
        try {
            NgonNguNoi vi = new NgonNguNoi("VI", "Tiếng Việt", "Việt Nam",
                    "Chữ Quốc ngữ (Latin)", 29, 6, "Trái sang phải");
            NgonNguLapTrinh java = new NgonNguLapTrinh("JV", "Java", "Mỹ",
                    "Hướng đối tượng", "javac", "James Gosling");

            IAction[] danhSach = { vi, java };
            for (IAction a : danhSach) {
                a.hienThiThongTin();
                System.out.println("Loại: " + a.loaiNgonNgu());
                System.out.println("Đọc: " + a.doc("Xin chào\nJava"));
                System.out.println("Ghi: " + a.ghi("Xin chào\nJava"));
                System.out.println("------------------------------");
            }

            System.out.println("Câu hợp lệ : " + vi.kiemTraCuPhap("Xin chào các bạn."));
            System.out.println("Câu sai    : " + vi.kiemTraCuPhap("xin chào các bạn"));
            System.out.println("Câu rỗng   : " + vi.kiemTraCuPhap("   "));
            System.out.println("Mã hợp lệ  : " + java.kiemTraCuPhap("int x = 5;"));
            System.out.println("Mã sai     : " + java.kiemTraCuPhap("if (x > 0) { x++; "));
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi dữ liệu: " + e.getMessage());
        } finally {
            System.out.println("[finally] Kết thúc phần 1.\n");
        }

        // ===== 2. Dữ liệu sai bị lớp cha / lớp con từ chối =====
        System.out.println("=== 2. Dữ liệu sai ===");
        try {
            new NgonNguNoi("", "Tiếng Việt", "Việt Nam",
                    "Latin", 29, 6, "Trái sang phải"); // mã rỗng -> lớp cha ném lỗi
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi dữ liệu: " + e.getMessage());
        }
        try {
            NgonNguNoi vi = new NgonNguNoi("VI", "Tiếng Việt", "Việt Nam",
                    "Latin", 29, 6, "Trái sang phải");
            vi.kiemTraCuPhap(null); // nội dung null -> lớp con ném lỗi
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi kiểm tra: " + e.getMessage());
        } finally {
            System.out.println("[finally] Kết thúc phần 2.\n");
        }

        // ===== 3. Lỗi phát sinh từ phương thức của lớp con =====
        System.out.println("=== 3. Lỗi khi đọc (lớp con) ===");
        try {
            NgonNguLapTrinh java = new NgonNguLapTrinh("JV", "Java", "Mỹ",
                    "Hướng đối tượng", "javac", "James Gosling");
            System.out.println(java.doc(null)); // nội dung null -> lỗi
        } catch (NullPointerException e) {
            System.out.println("Lỗi: Nội dung đọc không được để null!");
        } finally {
            System.out.println("[finally] Kết thúc phần 3.");
        }
    }
}
