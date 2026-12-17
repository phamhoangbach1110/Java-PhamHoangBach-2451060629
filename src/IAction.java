// Giao diện các hành động/khả năng mà mọi ngôn ngữ phải thực hiện.
public interface IAction {

    // Trả về nội dung thông tin để console hoặc giao diện đồ họa tự hiển thị
    String hienThiThongTin();

    // Các hành động nghiệp vụ của ngôn ngữ (thao tác trên NỘI DUNG, không liên quan đọc/ghi file)
    String docNoiDung(String noiDung);

    String ghiNoiDung(String noiDung);

    boolean kiemTraCuPhap(String noiDung);

    // Mã loại ổn định (NOI / LAPTRINH): dùng cho lưu trữ, CSDL, tạo lại đối tượng
    String maLoai();

    // Tên loại ngôn ngữ dùng để hiển thị
    String loaiNgonNgu();

    // Đóng gói TOÀN BỘ dữ liệu của riêng đối tượng này thành 1 bản ghi văn bản.
    // Management dùng bản ghi này để ghi ra file văn bản hoặc file nhị phân.
    String save();

    // Nạp dữ liệu của đối tượng này từ 1 bản ghi do save() tạo ra.
    // Management đọc bản ghi từ file rồi gọi load() cho từng đối tượng.
    void load(String goiTin);
}