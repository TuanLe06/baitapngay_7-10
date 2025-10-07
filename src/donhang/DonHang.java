package donhang;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import sanpham.SanPham;
import thanhtoan.*;

public class DonHang {
    private String tenKhachHang;
    private List<SanPham> danhSachSanPham = new ArrayList<>();
    private double tongTien;
    private PhuongThucThanhToan phuongThucThanhToan;

    public DonHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    public void themSanPham(SanPham sp) {
        danhSachSanPham.add(sp);
    }

    public void tinhTongTien() {
        tongTien = 0;
        for (SanPham sp : danhSachSanPham) {
            tongTien += sp.getGia();
        }
    }

    public void chonPhuongThucThanhToan() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chon phuong thuc thanh toan:");
        System.out.println("1. Tien mat");
        System.out.println("2. The tin dung");
        System.out.println("3. Vi Momo");
        System.out.print("Nhap lua chon: ");
        int chon = sc.nextInt();

        switch (chon) {
            case 1 -> phuongThucThanhToan = new ThanhToanTienMat();
            case 2 -> phuongThucThanhToan = new ThanhToanThe();
            case 3 -> phuongThucThanhToan = new ThanhToanMomo();
            default -> {
                System.out.println("Lua chon khong hop le!");
                
            }
        }
    }

    public void checkout() {
        tinhTongTien();
        System.out.println("\n----------------------------");
        System.out.println("Khach hang: " + tenKhachHang);
        for (SanPham sp : danhSachSanPham) {
            System.out.println(sp);
        }
        System.out.printf("Tong tien: %, .0f%n", tongTien);

        if (phuongThucThanhToan != null) {
            phuongThucThanhToan.pay(tongTien);
        } else {
            System.out.println("Chua chon phuong thuc thanh toan!");
        }
    }
}
