import java.io.IOException;

// Giao diện quản lý danh sách ngôn ngữ
public interface IManagement {

    void taoDS();

    void themPhanTu(NgonNgu ngonNgu) throws IllegalArgumentException;

    boolean xoaPhanTu(String maNgonNgu) throws IllegalArgumentException;

    NgonNgu timPhanTu(String maNgonNgu);

    void inDS();

    // isVanBan = true: ghi dạng văn bản, false: ghi dạng nhị phân
    void ghiDS(String file, boolean isVanBan) throws IOException;

    void taiDS(String file, boolean isVanBan) throws IOException;
}
