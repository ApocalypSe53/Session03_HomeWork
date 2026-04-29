import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========= NHẬP THÔNG TIN HÓA ĐƠN =====");

        System.out.print("Nhập tên khách hàng: ");
        String tenKhachHang = sc.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        String tenSanPham = sc.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        double giaSanPham = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số lượng mua: ");
        int soLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Khách có thẻ thành viên? (true/false): ");
        boolean theThanhVien = sc.nextBoolean();

        double thanhTien = giaSanPham * soLuong;

        double giamGia = theThanhVien ? (thanhTien * 0.10) : 0;

        double tienVAT = thanhTien * 0.08;

        double tongThanhToan = thanhTien - giamGia + tienVAT;

        System.out.println("================ HÓA ĐƠN ================");
        System.out.println("Khách hàng: " + tenKhachHang);
        System.out.println("Sản phẩm  : " + tenSanPham);
        System.out.println("Số lượng  : " + soLuong);

        System.out.printf("Đơn giá   : %,.2f VND\n", giaSanPham);
        System.out.printf("Thành tiền: %,.2f VND\n", thanhTien);

        if (theThanhVien) {
            System.out.printf("Giảm giá thành viên (10%%): %,.2f VND\n", giamGia);
        } else {
            System.out.printf("Giảm giá (0%%): %,.2f VND\n", giamGia);
        }

        System.out.printf("Tiền VAT (8%%): %,.2f VND\n", tienVAT);
        System.out.printf("Tổng thanh toán: %,.2f VND\n", tongThanhToan);
        System.out.println("=========================================");

        sc.close();
    }
}