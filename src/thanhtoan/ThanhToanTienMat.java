package thanhtoan;

public class ThanhToanTienMat implements PhuongThucThanhToan {
    @Override
    public void pay(double amount) {
        System.out.printf("Thanh toan bang Tien Mat thanh cong. So tien: %, .0f%n", amount);
    }
}
