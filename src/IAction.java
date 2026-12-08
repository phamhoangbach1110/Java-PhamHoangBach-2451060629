// Giao diện các hành động mà mọi ngôn ngữ phải thực hiện
public interface IAction {

    String loaiNgonNgu();

    void hienThiThongTin();

    String doc(String noiDung);

    String ghi(String noiDung);

    String dich(String noiDung, NgonNgu dichSang);
}
