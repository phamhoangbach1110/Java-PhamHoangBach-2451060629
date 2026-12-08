public abstract class NgonNgu implements IAction {

    //Cac thuoc tinh
    private String maNgonNgu;
    private String tenNgonNgu;
    private String quocGia;

    //Constructor Mac dinh
    public NgonNgu() {
        this.maNgonNgu = "";
        this.tenNgonNgu = "";
        this.quocGia = "";
    }

    //Constructor voi 3 tham so
    public NgonNgu(String id, String name, String country){
        setMaNgonNgu(id);
        setTenNgonNgu(name);
        setQuocGia(country);
    }

    //get/set
    public void setMaNgonNgu(String maNgonNgu) {
        if (maNgonNgu == null || maNgonNgu.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã ngôn ngữ không được để trống!");
        }
        this.maNgonNgu = maNgonNgu;
    }

    public String getMaNgonNgu() {
        return this.maNgonNgu;
    }

    public void setTenNgonNgu(String tenNgonNgu) {
        if (tenNgonNgu == null || tenNgonNgu.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên ngôn ngữ không được để trống!");
        }
        this.tenNgonNgu = tenNgonNgu;
    }

    public String getTenNgonNgu() {
        return this.tenNgonNgu;
    }

    public void setQuocGia(String quocGia) {
        if (quocGia == null || quocGia.trim().isEmpty()) {
            throw new IllegalArgumentException("Quốc gia không được để trống!");
        }
        this.quocGia = quocGia;
    }

    public String getQuocGia() {
        return this.quocGia;
    }

    public void hienThiThongTin(){
        System.out.println("\n---THÔNG TIN NGÔN NGỮ---");
        System.out.println("Mã ngôn ngữ: " + this.maNgonNgu);
        System.out.println("Tên ngôn ngữ: " + this.tenNgonNgu);
        System.out.println("Quốc gia: " + this.quocGia);
    }

    public abstract String loaiNgonNgu();

    public abstract String doc(String noiDung);

    public abstract String ghi(String noiDung);

    public abstract String dich(String noiDung, NgonNgu dichSang);
}
