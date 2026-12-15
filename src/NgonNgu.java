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

    // Trả về chuỗi thông tin chung; lớp con nối thêm phần riêng của mình
    @Override
    public String hienThiThongTin() {
        return "---THÔNG TIN NGÔN NGỮ---\n"
                + "Mã ngôn ngữ: " + this.maNgonNgu + "\n"
                + "Tên ngôn ngữ: " + this.tenNgonNgu + "\n"
                + "Quốc gia: " + this.quocGia;
    }

    // ===== Đóng gói / nạp dữ liệu theo mẫu (template method) =====
    // Bản ghi: maLoai|maNgonNgu|tenNgonNgu|quocGia|<du lieu rieng cua lop con>
    @Override
    public final String save() {
        return maLoai() + "|" + maNgonNgu + "|" + tenNgonNgu + "|" + quocGia + "|" + xuatDuLieuRieng();
    }

    @Override
    public final void load(String goiTin) {
        String[] cot = tachCot(goiTin);
        if (cot.length < 4) {
            throw new IllegalArgumentException("Bản ghi không đủ cột!");
        }
        if (!maLoai().equals(cot[0])) {
            throw new IllegalArgumentException("Loại ngôn ngữ không khớp: " + cot[0]);
        }
        setMaNgonNgu(cot[1]);
        setTenNgonNgu(cot[2]);
        setQuocGia(cot[3]);
        docDuLieuRieng(cot);
    }

    // Lớp con cung cấp phần dữ liệu riêng (các cột sau 4 cột chung)
    protected abstract String xuatDuLieuRieng();

    protected abstract void docDuLieuRieng(String[] cot);

    // Tạo đối tượng con tương ứng với mã loại ở cột đầu tiên
    public static NgonNgu taoTuDong(String goiTin) {
        String[] cot = tachCot(goiTin);
        switch (cot[0]) {
            case "NOI":
                return new NgonNguNoi();
            case "LAPTRINH":
                return new NgonNguLapTrinh();
            default:
                throw new IllegalArgumentException("Mã loại ngôn ngữ không hợp lệ: " + cot[0]);
        }
    }

    // Tách bản ghi thành từng cột, giữ cả cột rỗng ở cuối
    protected static String[] tachCot(String goiTin) {
        if (goiTin == null) {
            throw new IllegalArgumentException("Bản ghi không được để null!");
        }
        if (goiTin.trim().isEmpty()) {
            throw new IllegalArgumentException("Bản ghi không được để trống!");
        }
        return goiTin.split("\\|", -1);
    }

    @Override
    public abstract String loaiNgonNgu();

    @Override
    public abstract String maLoai();

    @Override
    public abstract String doc(String noiDung);

    @Override
    public abstract String ghi(String noiDung);

    @Override
    public abstract boolean kiemTraCuPhap(String noiDung);
}
