package sanpham;

public class SanPhamDienTu extends SanPham {
    private String imei;
    private int thoiGianBaoHanh;

    public SanPhamDienTu(String ten, double gia, String imei, int thoiGianBaoHanh) {
        super(ten, gia);
        this.imei = imei;
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    @Override
    public String toString() {
        return String.format("San pham dien tu: %s - Gia: %, .0f - IMEI: %s - BBao hanh: %d thang",
                             ten, gia, imei, thoiGianBaoHanh);
    }
}
