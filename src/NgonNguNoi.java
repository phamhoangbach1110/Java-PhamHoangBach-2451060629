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
        return "Ngon ngu noi";
    }

    @Override
    public String maLoai() {
        return "NOI";
    }

    @Override
    public String docNoiDung(String noiDung){
        int soDong = noiDung.trim().split("\\R").length;
        return "Đoc van ban " + getTenNgonNgu() + ": " + soDong + " dong.";
    }

    @Override
    public String ghiNoiDung(String noiDung){
        int soDong = noiDung.trim().split("\\R").length;
        return "Ghi van ban " + getTenNgonNgu() + ": " + soDong + " dong";
    }

    // Cau hop le: bat đau bang chu hoa va ket thuc bang . ! ?
    // Noi dung rong van đuoc phep (tra ve false), chi khong đuoc null
    @Override
    public boolean kiemTraCuPhap(String noiDung){
        if (noiDung == null) {
            throw new IllegalArgumentException("Noi dung kiểm tra khong đuoc để null!");
        }
        String s = noiDung.trim();
        if (s.isEmpty()) {
            return false;
        }
        char cuoi = s.charAt(s.length() - 1);
        return Character.isUpperCase(s.charAt(0)) && (s.endsWith(".") || s.endsWith("!") || s.endsWith("?"));
    }

    // In phan chung cua lop cha roi noi them phan rieng
    @Override
    public String hienThiThongTin() {
        return super.hienThiThongTin() + "\n"
                + "He chu viet: " + heChuViet + "\n"
                + "So chu cai: " + soChuCai + "\n"
                + "So thanh đieu: " + soThanhDieu + "\n"
                + "Huong viet: " + huongViet;
    }

    // ===== Phan du lieu rieng dung cho save()/load() =====
    @Override
    protected String xuatDuLieuRieng() {
        return heChuViet + "|" + soChuCai + "|" + soThanhDieu + "|" + huongViet;
    }

    @Override
    protected void docDuLieuRieng(String[] cot) {
        if (cot.length != 8) {
            throw new IllegalArgumentException("Ban ghi ngon ngu noi phai co 8 cot, hien co " + cot.length);
        }
        heChuViet = cot[4];
        try {
            soChuCai = Long.parseLong(cot[5].trim());
            soThanhDieu = Long.parseLong(cot[6].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("So chu cai / so thanh đieu khong hop le!");
        }
        huongViet = cot[7];
    }
}
