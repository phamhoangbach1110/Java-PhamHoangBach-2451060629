public class NgonNguNoi extends NgonNgu{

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
        return Character.isUpperCase(s.charAt(0))
                && (cuoi == '.' || cuoi == '!' || cuoi == '?');
    }

    //Ghi đè: In phần chung của lớp cha rồi in thêm pần riêng
    @Override
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("Hệ chữ viết: " + heChuViet);
        System.out.println("Số chữ cái: " + soChuCai);
        System.out.println("Số thanh điệu: " + soThanhDieu);
        System.out.println("Hướng viết: " + huongViet);
    }
}
