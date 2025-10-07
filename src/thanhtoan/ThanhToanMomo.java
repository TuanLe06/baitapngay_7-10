package thanhtoan;

public class ThanhToanMomo implements PhuongThucThanhToan {
    @Override
    public void pay(double amount) {
        System.out.printf("Thanh toan qua Vi MOMO thanh cong. So tien: %, .0f%n", amount);
    }
}
