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
            throw new IllegalArgumentException("Ma ngon ngu khong đuoc đe trong!");
        }
        this.maNgonNgu = maNgonNgu;
    }

    public String getMaNgonNgu() {
        return this.maNgonNgu;
    }

    public void setTenNgonNgu(String tenNgonNgu) {
        if (tenNgonNgu == null || tenNgonNgu.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten ngon ngu khong đuoc đe trong!");
        }
        this.tenNgonNgu = tenNgonNgu;
    }

    public String getTenNgonNgu() {
        return this.tenNgonNgu;
    }

    public void setQuocGia(String quocGia) {
        if (quocGia == null || quocGia.trim().isEmpty()) {
            throw new IllegalArgumentException("Quoc gia khong đuoc đe trong!");
        }
        this.quocGia = quocGia;
    }

    public String getQuocGia() {
        return this.quocGia;
    }

    // Tra ve chuoi thong tin chung; lop con noi them phan rieng cua minh
    @Override
    public String hienThiThongTin() {
        return "---THONG TIN NGON NGU---\n"
                + "Ma ngon ngu: " + this.maNgonNgu + "\n"
                + "Ten ngon ngu: " + this.tenNgonNgu + "\n"
                + "Quoc gia: " + this.quocGia;
    }

    // ===== Đong goi / nap du lieu theo mau (template method) =====
    // Ban ghi: maLoai|maNgonNgu|tenNgonNgu|quocGia|<du lieu rieng cua lop con>
    @Override
    public final String save() {
        return maLoai() + "|" + maNgonNgu + "|" + tenNgonNgu + "|" + quocGia + "|" + xuatDuLieuRieng();
    }

    @Override
    public final void load(String goiTin) {
        String[] cot = tachCot(goiTin);
        if (cot.length < 4) {
            throw new IllegalArgumentException("Ban ghi khong đu cot!");
        }
        if (!maLoai().equals(cot[0])) {
            throw new IllegalArgumentException("Loai ngon ngu khong khop: " + cot[0]);
        }
        setMaNgonNgu(cot[1]);
        setTenNgonNgu(cot[2]);
        setQuocGia(cot[3]);
        docDuLieuRieng(cot);
    }

    // Lop con cung cap phan du lieu rieng (cac cot sau 4 cot chung)
    protected abstract String xuatDuLieuRieng();

    protected abstract void docDuLieuRieng(String[] cot);

    // Tao đoi tuong con tuong ung voi ma loai o cot đau tien
    public static NgonNgu taoTuDong(String goiTin) {
        String[] cot = tachCot(goiTin);
        switch (cot[0]) {
            case "NOI":
                return new NgonNguNoi();
            case "LAPTRINH":
                return new NgonNguLapTrinh();
            default:
                throw new IllegalArgumentException("Ma loai ngon ngu khong hop le: " + cot[0]);
        }
    }

    // Tach ban ghi thanh tung cot, giu ca cot rong o cuoi
    protected static String[] tachCot(String goiTin) {
        if (goiTin == null) {
            throw new IllegalArgumentException("Ban ghi khong đuoc đe null!");
        }
        if (goiTin.trim().isEmpty()) {
            throw new IllegalArgumentException("Ban ghi khong đuoc đe trong!");
        }
        return goiTin.split("\\|", -1);
    }

    @Override
    public abstract String loaiNgonNgu();

    @Override
    public abstract String maLoai();

    @Override
    public abstract String docNoiDung(String noiDung);

    @Override
    public abstract String ghiNoiDung(String noiDung);

    @Override
    public abstract boolean kiemTraCuPhap(String noiDung);
}
