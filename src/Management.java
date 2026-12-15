import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class Management implements IManagement {

    private ArrayList<NgonNgu> danhSach;

    public Management() {
        danhSach = new ArrayList<>();
    }

    @Override
    public void taoDS() {
        danhSach = new ArrayList<>();
        System.out.println("Đã tạo danh sách mới (rỗng).");
    }

    @Override
    public void themPhanTu(NgonNgu ngonNgu) throws IllegalArgumentException {
        if (ngonNgu == null) {
            throw new IllegalArgumentException("Không thể thêm đối tượng null!");
        }
        for (NgonNgu n : danhSach) {
            if (n.getMaNgonNgu().equalsIgnoreCase(ngonNgu.getMaNgonNgu())) {
                throw new IllegalArgumentException("Mã ngôn ngữ đã tồn tại: " + ngonNgu.getMaNgonNgu());
            }
        }
        danhSach.add(ngonNgu);
    }

    @Override
    public boolean xoaPhanTu(String maNgonNgu) throws IllegalArgumentException {
        if (maNgonNgu == null || maNgonNgu.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã ngôn ngữ cần xóa không được để trống!");
        }
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaNgonNgu().equalsIgnoreCase(maNgonNgu)) {
                danhSach.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public NgonNgu timPhanTu(String maNgonNgu) {
        if (maNgonNgu == null) {
            return null;
        }
        for (NgonNgu n : danhSach) {
            if (n.getMaNgonNgu().equalsIgnoreCase(maNgonNgu)) {
                return n;
            }
        }
        return null;
    }

    @Override
    public void inDS() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.println("\n===== DANH SÁCH NGÔN NGỮ (" + danhSach.size() + ") =====");
        for (NgonNgu n : danhSach) {
            System.out.println(n.hienThiThongTin());
            System.out.println("Loại: " + n.loaiNgonNgu());
            System.out.println("------------------------------");
        }
    }

    @Override
    public void ghiDS(String file, boolean isVanBan) throws IOException {
        if (file == null || file.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên file không được để trống!");
        }

        if (isVanBan) {
            try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(
                    new FileOutputStream(file), StandardCharsets.UTF_8))) {
                for (NgonNgu n : danhSach) {
                    pw.println(n.save());
                }
                if (pw.checkError()) {
                    throw new IOException("Có lỗi khi ghi file!");
                }
            }
        } else {
            try (DataOutputStream os = new DataOutputStream(new FileOutputStream(file))) {
                os.writeInt(danhSach.size());
                for (NgonNgu n : danhSach) {
                    os.writeUTF(n.save());
                }
            }
        }
    }

    @Override
    public void taiDS(String file, boolean isVanBan) throws IOException {
        if (file == null || file.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên file không được để trống!");
        }

        ArrayList<NgonNgu> tam = new ArrayList<>();

        if (isVanBan) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(
                    new FileInputStream(file), StandardCharsets.UTF_8))) {
                String dong;
                int soDong = 0;
                while ((dong = br.readLine()) != null) {
                    soDong++;
                    if (dong.trim().isEmpty()) {
                        continue;
                    }
                    tam.add(docMotBanGhi(dong, "Dòng " + soDong));
                }
            }
        } else {
            try (DataInputStream is = new DataInputStream(new FileInputStream(file))) {
                int soLuong = is.readInt();
                if (soLuong < 0) {
                    throw new IOException("Số lượng phần tử trong file không hợp lệ!");
                }
                for (int i = 0; i < soLuong; i++) {
                    tam.add(docMotBanGhi(is.readUTF(), "Bản ghi thứ " + (i + 1)));
                }
            }
        }

        danhSach = tam;
    }

    // Tạo đối tượng con tương ứng từ bản ghi rồi nạp dữ liệu vào đối tượng đó
    private NgonNgu docMotBanGhi(String goiTin, String viTri) {
        try {
            NgonNgu n = NgonNgu.taoTuDong(goiTin);
            n.load(goiTin);
            return n;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(viTri + " không hợp lệ: " + e.getMessage());
        }
    }
}
