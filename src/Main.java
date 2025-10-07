import donhang.DonHang;
import sanpham.*;

public class Main {
    public static void main(String[] args) {
        DonHang dh = new DonHang("Nguyen Van A");
        dh.themSanPham(new SanPhamDienTu("Dien thoai", 15000000, "IMEI123", 12));
        dh.themSanPham(new SanPhamThucPham("BBanh ngot", 50000, "2025-12-31"));

        dh.chonPhuongThucThanhToan();
        dh.checkout();
    }
}
