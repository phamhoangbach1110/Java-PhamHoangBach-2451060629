import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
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
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {

    private IManagement management = new Management();

    private JTextField txtMa = new JTextField();
    private JTextField txtTen = new JTextField();
    private JTextField txtQuocGia = new JTextField();
    private JTextField txtHeChuViet = new JTextField();
    private JTextField txtSoChuCai = new JTextField();
    private JTextField txtSoThanhDieu = new JTextField();
    private JTextField txtHuongViet = new JTextField();
    private JTextField txtMoHinh = new JTextField();
    private JTextField txtTrinhBienDich = new JTextField();
    private JTextField txtTacGia = new JTextField();
    private JComboBox<String> cbLoai = new JComboBox<>(new String[]{"Ngôn ngữ nói", "Ngôn ngữ lập trình"});

    private JTable table;
    private DefaultTableModel model;

    public MainFrame() {
        setTitle("Quản Lý Ngôn Ngữ");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        JPanel phanTren = new JPanel(new BorderLayout(5, 5));

        //Tiêu đề
        JLabel tieuDe = new JLabel("Chương Trình Quản Lý Ngôn Ngữ", SwingConstants.CENTER);
        tieuDe.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel header = new JPanel(new BorderLayout(5, 5));
        header.add(tieuDe, BorderLayout.NORTH);
        
        //Nhập thông tin
        JPanel formInput = new JPanel(new BorderLayout(0, 8));

        JPanel formInput1 = new JPanel(new GridLayout(0, 4, 8, 8));
        formInput1.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE, 2), "Thông tin ngôn ngữ"));

        formInput1.add(new JLabel("Mã ngôn ngữ: "));
        formInput1.add(txtMa);
        
        formInput1.add(new JLabel("Tên ngôn ngữ: "));
        formInput1.add(txtTen);
        
        formInput1.add(new JLabel("Quốc gia: "));
        formInput1.add(txtQuocGia);
        
        formInput1.add(new JLabel("Loại ngôn ngữ: "));
        formInput1.add(cbLoai);
        
        JPanel formInput2 = new JPanel(new GridLayout(0, 4, 8, 8));
        formInput2.setBorder((BorderFactory.createLineBorder(Color.red, 2)));
        
        formInput2.add(new JLabel("Hệ chữ viết: "));
        formInput2.add(txtHeChuViet);
        
        formInput2.add(new JLabel("Mô hình: "));
        formInput2.add(txtMoHinh);
        
        formInput2.add(new JLabel("Số chữ cái: "));
        formInput2.add(txtSoChuCai);
        
        formInput2.add(new JLabel("Trình biên dịch: "));
        formInput2.add(txtTrinhBienDich);
        
        formInput2.add(new JLabel("Số thanh điệu: "));
        formInput2.add(txtSoThanhDieu);
        
        formInput2.add(new JLabel("Tác giả: "));
        formInput2.add(txtTacGia);
        
        formInput2.add(new JLabel("Hướng viết: "));
        formInput2.add(txtHuongViet);

        formInput.add(formInput1, BorderLayout.NORTH);
        formInput.add(formInput2, BorderLayout.CENTER);

        //Phần nút 1    
        JPanel IManagementNut = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        
        JButton themNgonNgu = new JButton("Thêm ngôn ngữ");
        themNgonNgu.addActionListener(e->themNgonNgu());
        IManagementNut.add(themNgonNgu);
        
        JButton xoaNgonNgu = new JButton("Xóa ngôn ngữ");
        xoaNgonNgu.addActionListener(e->xoaNgonNgu());
        IManagementNut.add(xoaNgonNgu);
        
        JButton hienThiDS = new JButton("Hiển thị danh sách");
        hienThiDS.addActionListener(e->hienThiDS());
        IManagementNut.add(hienThiDS);
        
        JButton timMa = new JButton("Tìm theo mã");
        timMa.addActionListener(e->timMa());
        IManagementNut.add(timMa);
        
        JButton ghiFile = new JButton("Ghi file");
        ghiFile.addActionListener(e->ghiFile());
        IManagementNut.add(ghiFile);
        
        JButton taiFile = new JButton("Tải file");
        taiFile.addActionListener(e->taiFile());
        IManagementNut.add(taiFile);
        
        String[] cot = {"Mã", "Tên", "Quốc gia", "Loại", "Thông tin khác"};
        model = new DefaultTableModel(cot, 0);
        table = new JTable(model);

        add(phanTren, BorderLayout.NORTH);
        phanTren.add(header, BorderLayout.NORTH);
        phanTren.add(formInput, BorderLayout.CENTER);
        add(IManagementNut, BorderLayout.SOUTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(140);
        table.getColumnModel().getColumn(4).setPreferredWidth(350);
        
        capNhatBang();

        cbLoai.addActionListener(e -> capNhatLoai());
        capNhatLoai();
    }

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

    private void lamMoi() {
        txtMa.setText("");
        txtTen.setText("");
        txtQuocGia.setText("");
        txtHeChuViet.setText("");
        txtSoChuCai.setText("");
        txtSoThanhDieu.setText("");
        txtHuongViet.setText("");
        txtMoHinh.setText("");
        txtTrinhBienDich.setText("");
        txtTacGia.setText("");
        
        cbLoai.setSelectedIndex(0);
        capNhatLoai();
        table.clearSelection();
    }

    private void themNgonNgu() {
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        String quocGia = txtQuocGia.getText().trim();
        if (ma.isEmpty() || ten.isEmpty() || quocGia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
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
                    JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                n = new NgonNguNoi(ma, ten, quocGia, heChuViet, Long.parseLong(chuCai), Long.parseLong(thanhDieu), huongViet);
            } else {
                String moHinh = txtMoHinh.getText().trim();
                String trinhBienDich = txtTrinhBienDich.getText().trim();
                String tacGia = txtTacGia.getText().trim();
                
                if (moHinh.isEmpty() || trinhBienDich.isEmpty() || tacGia.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                n = new NgonNguLapTrinh(ma, ten, quocGia, moHinh, trinhBienDich, tacGia);
            }

            management.themPhanTu(n);
            lamMoi();
            JOptionPane.showMessageDialog(this, "Thêm ngôn ngữ thành công!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số chữ cái và số thanh điệu phải là số nguyên", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaNgonNgu() {
        int dong = table.getSelectedRow();
        String ma = dong >=0 ? (model.getValueAt(dong, 0).toString()) : ("");
        
        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập hoặc chọn mã cần xóa", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            if (management.xoaPhanTu(ma)) {
//                capNhatBang();
                lamMoi();
                JOptionPane.showMessageDialog(this, "Xóa ngôn ngữ thành công");
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy mã: " + ma, "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void timMa() {
        try{
            String ma = JOptionPane.showInputDialog(this, "Nhập mã cần tìm: ");

            if (ma.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập hoặc chọn mã cần tìm", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            NgonNgu n = management.timPhanTu(ma);

            if (n == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy mã: " + ma, "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            model.setRowCount(0);
            model.addRow(new Object[]{
                n.getMaNgonNgu(),
                n.getTenNgonNgu(),
                n.getQuocGia(),
                thongTinRieng(n)
            });

            JOptionPane.showMessageDialog(this, "Tìm thấy: " + n.getTenNgonNgu() + " (" + n.loaiNgonNgu() + ")");
        }
        catch(NullPointerException e){
            return;
        }
    }

    private void hienThiDS() {
//        management.inDS();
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
            JOptionPane.showMessageDialog(this, "Đã ghi danh sách ra file");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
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
            lamMoi();
            JOptionPane.showMessageDialog(this, "Đã tải danh sách từ file");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private Boolean chonDinhDang() {
        String[] luaChon = {"Văn bản", "Nhị phân"};
        int k = JOptionPane.showOptionDialog(this, "Chọn định dạng file:", "Định dạng",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, luaChon, luaChon[0]);
        return k == JOptionPane.CLOSED_OPTION ? null : k == 0;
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
        if (n instanceof NgonNguNoi x) {
            return "Hệ chữ viết: " + x.getHeChuViet()
                    + "; Số chữ cái: " + x.getSoChuCai()
                    + "; Số thanh điệu: " + x.getSoThanhDieu()
                    + "; Hướng viết: " + x.getHuongViet();
        }
        
        if (n instanceof NgonNguLapTrinh x){
            return "Mô hình: " + x.getMoHinh()
                    + "; Trình biên dịch: " + x.getTrinhBienDich()
                    + "; Tác giả: " + x.getTacGia();
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}