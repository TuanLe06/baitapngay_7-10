package sanpham;

public class SanPhamThucPham extends SanPham {
    private String hanSuDung;

    public SanPhamThucPham(String ten, double gia, String hanSuDung) {
        super(ten, gia);
        this.hanSuDung = hanSuDung;
    }

    @Override
    public String toString() {
        return String.format("San pham thuc pham: %s - Gia: %, .0f - HHan su dung: %s",
                             ten, gia, hanSuDung);
    }
}
