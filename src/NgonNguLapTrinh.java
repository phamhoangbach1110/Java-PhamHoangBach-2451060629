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
                + "Mo hinh: " + moHinh + "\n"
                + "Trinh bien dich: " + trinhBienDich + "\n"
                + "Tac gia: " + tacGia + "\n"
                + "Loai ngon ngu: Ngon ngu lap trinh";
    }

    @Override
    public String loaiNgonNgu(){
        return "Ngon ngu lap trinh";
    }

    @Override
    public String maLoai() {
        return "LAPTRINH";
    }

    @Override
    public String docNoiDung(String noiDung){
        int soDong = noiDung.trim().split("\n").length;
        return "Đoc ma " + getTenNgonNgu() + ": " + soDong + " dong.";
    }

    @Override
    public String ghiNoiDung(String noiDung){
        int soDong = noiDung.trim().split("\n").length;
        return "Ghi ma " + getTenNgonNgu() + ": " + soDong + " dong";
    }

    // Mã hợp lệ: kết thúc bằng ; và các ngoặc {} cân bằng
    @Override
    public boolean kiemTraCuPhap(String noiDung){
        if (noiDung == null || noiDung.trim().isEmpty()) {
            throw new IllegalArgumentException("Noi dung kiem tra khong được đe trong!");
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
            throw new IllegalArgumentException("Ban ghi ngon ngu lap trinh phai co 7 cot, hien co " + cot.length);
        }
        moHinh = cot[4];
        trinhBienDich = cot[5];
        tacGia = cot[6];
    }
}
