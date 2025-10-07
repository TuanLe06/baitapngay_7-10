package thanhtoan;

public class ThanhToanThe implements PhuongThucThanhToan {
    @Override
    public void pay(double amount) {
        System.out.printf("Thanh toan qua THE TIN DUNG thanh cong. So tien: %, .0f%n", amount);
    }
}
