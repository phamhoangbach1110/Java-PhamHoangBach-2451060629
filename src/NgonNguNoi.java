public class NgonNguNoi extends NgonNgu {

    private String heChuViet;
    private long soChuCai;
    private long soThanhDieu;
    private String huongViet;

    public NgonNguNoi() {

    }

    public NgonNguNoi(String id, String name, String country, String heChuViet, long soChuCai, long soThanhDieu, String huongViet) {
        super(id, name, country);
        this.heChuViet = heChuViet;
        this.soChuCai = soChuCai;
        this.soThanhDieu = soThanhDieu;
        this.huongViet = huongViet;
    }

    public String getHeChuViet() {
        return heChuViet;
    }

    public void setHeChuViet(String heChuViet) {
        this.heChuViet = heChuViet;
    }

    public long getSoChuCai() {
        return soChuCai;
    }

    public void setSoChuCai(long soChuCai) {
        this.soChuCai = soChuCai;
    }

    public String getHuongViet() {
        return huongViet;
    }

    public void setHuongViet(String huongViet) {
        this.huongViet = huongViet;
    }

    public long getSoThanhDieu() {
        return soThanhDieu;
    }

    public void setSoThanhDieu(long soThanhDieu) {
        this.soThanhDieu = soThanhDieu;
    }

    @Override
    public String loaiNgonNgu(){
        return "Ngôn ngữ nói";
    }

    @Override
    public String maLoai() {
        return "NOI";
    }

    @Override
    public String doc(String noiDung){
        int soDong = noiDung.trim().split("\\R").length;
        return "Đọc văn bản " + getTenNgonNgu() + ": " + soDong + " dòng.";
    }

    @Override
    public String ghi(String noiDung){
        int soDong = noiDung.trim().split("\\R").length;
        return "Ghi văn bản " + getTenNgonNgu() + ": " + soDong + " dòng";
    }

    // Câu hợp lệ: bắt đầu bằng chữ hoa và kết thúc bằng . ! ?
    // Nội dung rỗng vẫn được phép (trả về false), chỉ không được null
    @Override
    public boolean kiemTraCuPhap(String noiDung){
        if (noiDung == null) {
            throw new IllegalArgumentException("Nội dung kiểm tra không được để null!");
        }
        String s = noiDung.trim();
        if (s.isEmpty()) {
            return false;
        }
        char cuoi = s.charAt(s.length() - 1);
        return Character.isUpperCase(s.charAt(0)) && (s.endsWith(".") || s.endsWith("!") || s.endsWith("?"));
    }

    // In phần chung của lớp cha rồi nối thêm phần riêng
    @Override
    public String hienThiThongTin() {
        return super.hienThiThongTin() + "\n"
                + "Hệ chữ viết: " + heChuViet + "\n"
                + "Số chữ cái: " + soChuCai + "\n"
                + "Số thanh điệu: " + soThanhDieu + "\n"
                + "Hướng viết: " + huongViet;
    }

    // ===== Phần dữ liệu riêng dùng cho save()/load() =====
    @Override
    protected String xuatDuLieuRieng() {
        return heChuViet + "|" + soChuCai + "|" + soThanhDieu + "|" + huongViet;
    }

    @Override
    protected void docDuLieuRieng(String[] cot) {
        if (cot.length != 8) {
            throw new IllegalArgumentException("Bản ghi ngôn ngữ nói phải có 8 cột, hiện có " + cot.length);
        }
        heChuViet = cot[4];
        try {
            soChuCai = Long.parseLong(cot[5].trim());
            soThanhDieu = Long.parseLong(cot[6].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Số chữ cái / số thanh điệu không hợp lệ!");
        }
        huongViet = cot[7];
    }
}
