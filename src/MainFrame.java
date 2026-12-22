import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {

    private final IManagement management = new Management();

    private final JTextField txtMa = new JTextField();
    private final JTextField txtTen = new JTextField();
    private final JTextField txtQuocGia = new JTextField();
    private final JTextField txtHeChuViet = new JTextField();
    private final JTextField txtSoChuCai = new JTextField();
    private final JTextField txtSoThanhDieu = new JTextField();
    private final JTextField txtHuongViet = new JTextField();
    private final JTextField txtMoHinh = new JTextField();
    private final JTextField txtTrinhBienDich = new JTextField();
    private final JTextField txtTacGia = new JTextField();
    private final JComboBox<String> cbLoai = new JComboBox<>(new String[]{"Ngôn ngữ nói", "Ngôn ngữ lập trình"});

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Mã", "Tên", "Quốc gia", "Loại", "Thông tin khác"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    public MainFrame() {
        setTitle("Quản Lý Ngôn Ngữ");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel tieuDe = new JLabel("Chương Trình Quản Lý Ngôn Ngữ", SwingConstants.CENTER);
        tieuDe.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel phanTren = new JPanel(new BorderLayout(5, 5));
        phanTren.add(tieuDe, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(0, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Thông tin ngôn ngữ"));

        themDong(form, "Mã ngôn ngữ:", txtMa);
        themDong(form, "Tên ngôn ngữ:", txtTen);
        themDong(form, "Quốc gia:", txtQuocGia);
        themDong(form, "Loại ngôn ngữ:", cbLoai);
        themDong(form, "Hệ chữ viết:", txtHeChuViet);
        themDong(form, "Mô hình:", txtMoHinh);
        themDong(form, "Số chữ cái:", txtSoChuCai);
        themDong(form, "Trình biên dịch:", txtTrinhBienDich);
        themDong(form, "Số thanh điệu:", txtSoThanhDieu);
        themDong(form, "Tác giả:", txtTacGia);
        themDong(form, "Hướng viết:", txtHuongViet);

        phanTren.add(form, BorderLayout.CENTER);

        JPanel panelNut = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        themNut(panelNut, "Làm mới", this::lamMoi);
        themNut(panelNut, "Thêm ngôn ngữ", this::them);
        themNut(panelNut, "Xóa ngôn ngữ", this::xoa);
        themNut(panelNut, "Hiển thị danh sách", this::hienThiDS);
        themNut(panelNut, "Tìm theo mã", this::tim);
        themNut(panelNut, "Ghi file", this::ghiFile);
        themNut(panelNut, "Tải file", this::taiFile);
        phanTren.add(panelNut, BorderLayout.SOUTH);

        add(phanTren, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        int[] rong = {80, 150, 100, 140, 350};
        for (int i = 0; i < rong.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(rong[i]);
        }

        capNhatBang();

        // Mỗi lần đổi loại ngôn ngữ thì cập nhật trạng thái bật/tắt các ô nhập riêng
        cbLoai.addActionListener(e -> capNhatLoai());
        capNhatLoai();
    }

    // Bật/tắt ô nhập theo loại ngôn ngữ đang chọn:
    // - Chọn "Ngôn ngữ nói": bật 4 ô của NgonNguNoi, khóa 3 ô của NgonNguLapTrinh
    // - Chọn "Ngôn ngữ lập trình": bật 3 ô của NgonNguLapTrinh, khóa 4 ô của NgonNguNoi
    private void capNhatLoai() {
        boolean laNgonNguNoi = cbLoai.getSelectedIndex() == 0;

        txtHeChuViet.setVisible(laNgonNguNoi);
        txtSoChuCai.setVisible(laNgonNguNoi);
        txtSoThanhDieu.setVisible(laNgonNguNoi);
        txtHuongViet.setVisible(laNgonNguNoi);

        txtMoHinh.setVisible(!laNgonNguNoi);
        txtTrinhBienDich.setVisible(!laNgonNguNoi);
        txtTacGia.setVisible(!laNgonNguNoi);
    }

    private void themDong(JPanel form, String nhan, JComponent o) {
        form.add(new JLabel(nhan));
        form.add(o);
    }

    private void themNut(JPanel panel, String ten, Runnable viec) {
        JButton nut = new JButton(ten);
        nut.addActionListener(e -> viec.run());
        panel.add(nut);
    }

    private void lamMoi() {
        for (JTextField o : new JTextField[]{txtMa, txtTen, txtQuocGia, txtHeChuViet, txtSoChuCai,
            txtSoThanhDieu, txtHuongViet, txtMoHinh, txtTrinhBienDich, txtTacGia}) {
            o.setText("");
        }
        cbLoai.setSelectedIndex(0);
        capNhatLoai();
        table.clearSelection();
    }

    private void them() {
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        String quocGia = txtQuocGia.getText().trim();
        if (ma.isEmpty() || ten.isEmpty() || quocGia.isEmpty()) {
            thongBao("Vui lòng nhập đầy đủ thông tin");
            return;
        }

        try {
            NgonNgu n;
            if (cbLoai.getSelectedIndex() == 0) {
                String heChuViet = txtHeChuViet.getText().trim();
                String chuCai = txtSoChuCai.getText().trim();
                String thanhDieu = txtSoThanhDieu.getText().trim();
                String huongViet = txtHuongViet.getText().trim();
                if (heChuViet.isEmpty() || chuCai.isEmpty() || thanhDieu.isEmpty() || huongViet.isEmpty()) {
                    thongBao("Vui lòng nhập đầy đủ thông tin");
                    return;
                }
                n = new NgonNguNoi(ma, ten, quocGia, heChuViet,
                        Long.parseLong(chuCai), Long.parseLong(thanhDieu), huongViet);
            } else {
                String moHinh = txtMoHinh.getText().trim();
                String trinhBienDich = txtTrinhBienDich.getText().trim();
                String tacGia = txtTacGia.getText().trim();
                if (moHinh.isEmpty() || trinhBienDich.isEmpty() || tacGia.isEmpty()) {
                    thongBao("Vui lòng nhập đầy đủ thông tin");
                    return;
                }
                n = new NgonNguLapTrinh(ma, ten, quocGia, moHinh, trinhBienDich, tacGia);
            }

            management.themPhanTu(n);
            capNhatBang();
            lamMoi();
            thongBao("Thêm ngôn ngữ thành công");
        } catch (NumberFormatException e) {
            thongBao("Số chữ cái và số thanh điệu phải là số nguyên");
        } catch (IllegalArgumentException e) {
            thongBao(e.getMessage());
        }
    }

    private void xoa() {
        String ma = maNhap();
        if (ma.isEmpty()) {
            thongBao("Vui lòng nhập hoặc chọn mã cần xóa");
            return;
        }
        try {
            if (management.xoaPhanTu(ma)) {
                capNhatBang();
                lamMoi();
                thongBao("Xóa ngôn ngữ thành công");
            } else {
                thongBao("Không tìm thấy mã: " + ma);
            }
        } catch (IllegalArgumentException e) {
            thongBao(e.getMessage());
        }
    }

    private void tim() {
        String ma = maNhap();
        if (ma.isEmpty()) {
            thongBao("Vui lòng nhập hoặc chọn mã cần tìm");
            return;
        }
        NgonNgu n = management.timPhanTu(ma);
        if (n == null) {
            thongBao("Không tìm thấy mã: " + ma);
            return;
        }
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equalsIgnoreCase(ma)) {
                table.setRowSelectionInterval(i, i);
                break;
            }
        }
        thongBao("Tìm thấy: " + n.getTenNgonNgu() + " (" + n.loaiNgonNgu() + ")");
    }

    private void hienThiDS() {
        management.inDS();
        capNhatBang();
    }

    private void ghiFile() {
        JFileChooser fc = new JFileChooser();
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Boolean vanBan = chonDinhDang();
        if (vanBan == null) {
            return;
        }
        try {
            management.ghiDS(fc.getSelectedFile().getAbsolutePath(), vanBan);
            thongBao("Đã ghi danh sách ra file");
        } catch (Exception e) {
            thongBao(e.getMessage());
        }
    }

    private void taiFile() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Boolean vanBan = chonDinhDang();
        if (vanBan == null) {
            return;
        }
        try {
            management.taiDS(fc.getSelectedFile().getAbsolutePath(), vanBan);
            capNhatBang();
            lamMoi();
            thongBao("Đã tải danh sách từ file");
        } catch (Exception e) {
            thongBao(e.getMessage());
        }
    }

    private Boolean chonDinhDang() {
        String[] luaChon = {"Văn bản", "Nhị phân"};
        int k = JOptionPane.showOptionDialog(this, "Chọn định dạng file:", "Định dạng",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, luaChon, luaChon[0]);
        return k == JOptionPane.CLOSED_OPTION ? null : k == 0;
    }

    private String maNhap() {
        String ma = txtMa.getText().trim();
        if (!ma.isEmpty()) {
            return ma;
        }
        int dong = table.getSelectedRow();
        return dong >= 0 ? model.getValueAt(dong, 0).toString() : "";
    }

    private void capNhatBang() {
        model.setRowCount(0);
        for (NgonNgu n : management.layDanhSach()) {
            model.addRow(new Object[]{
                n.getMaNgonNgu(),
                n.getTenNgonNgu(),
                n.getQuocGia(),
                n.loaiNgonNgu(),
                thongTinRieng(n)
            });
        }
    }

    private String thongTinRieng(NgonNgu n) {
        if (n instanceof NgonNguNoi) {
            NgonNguNoi x = (NgonNguNoi) n;
            return "Hệ chữ viết: " + x.getHeChuViet()
                    + "; Số chữ cái: " + x.getSoChuCai()
                    + "; Số thanh điệu: " + x.getSoThanhDieu()
                    + "; Hướng viết: " + x.getHuongViet();
        }
        NgonNguLapTrinh x = (NgonNguLapTrinh) n;
        return "Mô hình: " + x.getMoHinh()
                + "; Trình biên dịch: " + x.getTrinhBienDich()
                + "; Tác giả: " + x.getTacGia();
    }

    private void thongBao(String noiDung) {
        JOptionPane.showMessageDialog(this, noiDung == null ? "Có lỗi xảy ra" : noiDung);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
