public class NgonNguLapTrinh extends NgonNgu{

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
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("Mô hình: " + moHinh);
        System.out.println("Trình biên dịch: " + trinhBienDich);
        System.out.println("Tác giả: " + tacGia);
        System.out.println("Loại ngôn ngữ: Ngôn ngữ lập trình");
    }

    @Override
    public String loaiNgonNgu(){
        return "Ngôn ngữ lập trình";
    }

    @Override
    public String doc(String noiDung){
        int soDong = noiDung.trim().split("\\R").length;
        return "Đọc mã " + getTenNgonNgu() + ": " + soDong + " dòng.";
    }

    @Override
    public String ghi(String noiDung){
        int soDong = noiDung.trim().split("\\R").length;
        return "Ghi mã " + getTenNgonNgu() + ": " + soDong + " dòng";
    }

    @Override
    public String dich(String noiDung, NgonNgu dichSang){
        if (noiDung == null || noiDung.trim().isEmpty()) {
            throw new IllegalArgumentException("Nội dung cần dịch không được để trống!");
        }
        if (dichSang == null) {
            throw new IllegalArgumentException("Ngôn ngữ đích không được để null!");
        }
        if (!(dichSang instanceof NgonNguLapTrinh)) {
            throw new IllegalArgumentException("Ngôn ngữ lập trình chỉ dịch được sang ngôn ngữ lập trình!");
        }
        return "[" + getTenNgonNgu() + " -> " + dichSang.getTenNgonNgu() + "] " + noiDung.trim();
    }
}
