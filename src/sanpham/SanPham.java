package sanpham;

public abstract class SanPham {
    protected String ten;
    protected double gia;

    public SanPham(String ten, double gia) {
        this.ten = ten;
        this.gia = gia;
    }

    public double getGia() { return gia; }

    public abstract String toString();
}
