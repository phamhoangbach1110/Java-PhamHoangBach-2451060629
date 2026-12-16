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
    public ArrayList<NgonNgu> layDanhSach() {
        // Tra ban sao: GUI khong the sua truc tiep danh sach ben trong
        return new ArrayList<>(danhSach);
    }

    @Override
    public void taoDS() {
        danhSach = new ArrayList<>();
        System.out.println("Đa tao danh sach mới (rong).");
    }

    @Override
    public void themPhanTu(NgonNgu ngonNgu) throws IllegalArgumentException {
        if (ngonNgu == null) {
            throw new IllegalArgumentException("Khong the them đoi tuợng null!");
        }
        for (NgonNgu n : danhSach) {
            if (n.getMaNgonNgu().equalsIgnoreCase(ngonNgu.getMaNgonNgu())) {
                throw new IllegalArgumentException("Ma ngon ngu đa ton tai: " + ngonNgu.getMaNgonNgu());
            }
        }
        danhSach.add(ngonNgu);
    }

    @Override
    public boolean xoaPhanTu(String maNgonNgu) throws IllegalArgumentException {
        if (maNgonNgu == null || maNgonNgu.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma ngon ngu can xoa khong đuợc đe trong!");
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
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.println("\n===== DANH SÁCH NGÔN NGỮ (" + danhSach.size() + ") =====");
        for (NgonNgu n : danhSach) {
            System.out.println(n.hienThiThongTin());
            System.out.println("Loai: " + n.loaiNgonNgu());
            System.out.println("------------------------------");
        }
    }

    @Override
    public void ghiDS(String file, boolean isVanBan) throws IOException {
        if (file == null || file.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten file khong đuợc đe trong!");
        }

        if (isVanBan) {
            try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(
                    new FileOutputStream(file), StandardCharsets.UTF_8))) {
                for (NgonNgu n : danhSach) {
                    pw.println(n.save());
                }
                if (pw.checkError()) {
                    throw new IOException("Co loi khi ghi file!");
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
            throw new IllegalArgumentException("Ten file khong đuợc đe trong!");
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
                    tam.add(docMotBanGhi(dong, "Dong " + soDong));
                }
            }
        } else {
            try (DataInputStream is = new DataInputStream(new FileInputStream(file))) {
                int soLuong = is.readInt();
                if (soLuong < 0) {
                    throw new IOException("So luợng phan tu trong file khong hợp le!");
                }
                for (int i = 0; i < soLuong; i++) {
                    tam.add(docMotBanGhi(is.readUTF(), "Ban ghi thu " + (i + 1)));
                }
            }
        }

        danhSach = tam;
    }

    // Tao đoi tuợng con tuơng ung tu ban ghi roi nap du lieu vao đoi tuợng đo
    private NgonNgu docMotBanGhi(String goiTin, String viTri) {
        try {
            NgonNgu n = NgonNgu.taoTuDong(goiTin);
            n.load(goiTin);
            return n;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(viTri + " khong hợp le: " + e.getMessage());
        }
    }
}
