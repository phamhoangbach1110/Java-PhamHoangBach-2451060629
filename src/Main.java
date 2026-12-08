public class Main {
    public static void main(String[] args) {

        // ===== 1. Tạo đối tượng hợp lệ và dùng qua giao diện IAction =====
        System.out.println("=== 1. Dữ liệu hợp lệ ===");
        try {
            NgonNguNoi vi = new NgonNguNoi("VI", "Tiếng Việt", "Việt Nam",
                    "Chữ Quốc ngữ (Latin)", 29, 6, "Trái sang phải");
            NgonNguNoi en = new NgonNguNoi("EN", "Tiếng Anh", "Anh",
                    "Latin", 26, 0, "Trái sang phải");
            NgonNguLapTrinh java = new NgonNguLapTrinh("JV", "Java", "Mỹ",
                    "Hướng đối tượng", "javac", "James Gosling");
            NgonNguLapTrinh python = new NgonNguLapTrinh("PY", "Python", "Hà Lan",
                    "Đa mô hình", "CPython", "Guido van Rossum");

            IAction[] danhSach = { vi, java };
            for (IAction a : danhSach) {
                a.hienThiThongTin();
                System.out.println("Loại: " + a.loaiNgonNgu());
                System.out.println("Đọc: " + a.doc("Xin chào\nJava"));
                System.out.println("Ghi: " + a.ghi("Xin chào\nJava"));
                System.out.println("------------------------------");
            }

            // Dịch đúng cặp: nói -> nói, lập trình -> lập trình
            System.out.println("Dịch: " + vi.dich("Xin chào các bạn.", en));
            System.out.println("Dịch: " + java.dich("print(x);", python));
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
            NgonNguLapTrinh java = new NgonNguLapTrinh("JV", "Java", "Mỹ",
                    "Hướng đối tượng", "javac", "James Gosling");
            System.out.println(vi.dich("Xin chào.", java)); // nói -> lập trình -> lớp con ném lỗi
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi khi dịch: " + e.getMessage());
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
