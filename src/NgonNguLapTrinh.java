public class NgonNguLapTrinh extends NgonNgu {

    private String moHinh;
    private String trinhBienDich;
    private String tacGia;

    public NgonNguLapTrinh(){
        super();
        moHinh = "Unknown";
        trinhBienDich = "Unknown";
        tacGia = "Unknown";
    }

    public NgonNguLapTrinh(String id, String name, String country, String model, String compiler, String author){
        super(id, name, country);
        this.moHinh = model;
        this.trinhBienDich = compiler;
        this.tacGia = author;
    }

    public String getMoHinh() {
        return moHinh;
    }

    public String getTacGia() {
        return tacGia;
    }

    public String getTrinhBienDich() {
        return trinhBienDich;
    }

    public void setMoHinh(String moHinh) {
        this.moHinh = moHinh;
    }

    public void setTrinhBienDich(String trinhBienDich) {
        this.trinhBienDich = trinhBienDich;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    @Override
    public String hienThiThongTin() {
        return super.hienThiThongTin() + "\n"
                + "Mô hình: " + moHinh + "\n"
                + "Trình biên dịch: " + trinhBienDich + "\n"
                + "Tác giả: " + tacGia + "\n"
                + "Loại ngôn ngữ: Ngôn ngữ lập trình";
    }

    @Override
    public String loaiNgonNgu(){
        return "Ngôn ngữ lập trình";
    }

    @Override
    public String maLoai() {
        return "LAPTRINH";
    }

    @Override
    public String doc(String noiDung){
        int soDong = noiDung.trim().split("\n").length;
        return "Đọc mã " + getTenNgonNgu() + ": " + soDong + " dòng.";
    }

    @Override
    public String ghi(String noiDung){
        int soDong = noiDung.trim().split("\n").length;
        return "Ghi mã " + getTenNgonNgu() + ": " + soDong + " dòng";
    }

    // Mã hợp lệ: kết thúc bằng ; và các ngoặc {} cân bằng
    @Override
    public boolean kiemTraCuPhap(String noiDung){
        if (noiDung == null || noiDung.trim().isEmpty()) {
            throw new IllegalArgumentException("Nội dung kiểm tra không được để trống!");
        }
        String s = noiDung.trim();
        if (!s.endsWith(";")) {
            return false;
        }
        int moNgoac = 0;
        for (char c : s.toCharArray()) {
            if (c == '{') moNgoac++;
            if (c == '}') moNgoac--;
            if (moNgoac < 0) return false;
        }
        return moNgoac == 0;
    }

    // ===== Phần dữ liệu riêng dùng cho save()/load() =====
    @Override
    protected String xuatDuLieuRieng() {
        return moHinh + "|" + trinhBienDich + "|" + tacGia;
    }

    @Override
    protected void docDuLieuRieng(String[] cot) {
        if (cot.length != 7) {
            throw new IllegalArgumentException("Bản ghi ngôn ngữ lập trình phải có 7 cột, hiện có " + cot.length);
        }
        moHinh = cot[4];
        trinhBienDich = cot[5];
        tacGia = cot[6];
    }
}
