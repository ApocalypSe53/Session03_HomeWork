import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> danhSachLuong = new ArrayList<>();
        int luaChon = 0;

        do {
            System.out.println("\n========== QUẢN LÝ LƯƠNG NHÂN VIÊN ==========");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng");
            System.out.println("4. Thoát chương trình");
            System.out.print("Chọn chức năng (1-4): ");

            if (!sc.hasNextInt()) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên từ 1 đến 4.");
                sc.next();
                continue;
            }
            luaChon = sc.nextInt();

            switch (luaChon) {
                case 1:
                    System.out.println("\n--- NHẬP LƯƠNG NHÂN VIÊN ---");
                    System.out.println("(Nhập -1 để dừng)");
                    while (true) {
                        System.out.print("Nhập mức lương (VNĐ): ");
                        if (!sc.hasNextDouble()) {
                            System.out.println("Lỗi: Lương phải là một con số.");
                            sc.next();
                            continue;
                        }

                        double luong = sc.nextDouble();

                        if (luong == -1) {
                            break;
                        }

                        if (luong < 0 || luong > 500000000) {
                            System.out.println("Cảnh báo: Lương phải từ 0 đến 500.000.000 VNĐ.");
                            continue;
                        }

                        danhSachLuong.add(luong);

                        String phanLoai = "";
                        if (luong < 5000000) {
                            phanLoai = "Thu nhập thấp";
                        } else if (luong <= 15000000) {
                            phanLoai = "Thu nhập trung bình";
                        } else if (luong <= 50000000) {
                            phanLoai = "Thu nhập khá";
                        } else {
                            phanLoai = "Thu nhập cao";
                        }
                        System.out.println("-> Phân loại: " + phanLoai);
                    }
                    break;

                case 2:
                    System.out.println("\n--- THỐNG KÊ LƯƠNG ---");
                    if (danhSachLuong.isEmpty()) {
                        System.out.println("Chưa có dữ liệu.");
                    } else {
                        double tongLuong = 0;
                        double max = danhSachLuong.get(0);
                        double min = danhSachLuong.get(0);

                        for (int i = 0; i < danhSachLuong.size(); i++) {
                            double l = danhSachLuong.get(i);
                            tongLuong += l;
                            if (l > max) max = l;
                            if (l < min) min = l;
                        }

                        System.out.println("Số nhân viên đã nhập: " + danhSachLuong.size());
                        System.out.printf("Lương trung bình: %,.0f VNĐ\n", (tongLuong / danhSachLuong.size()));
                        System.out.printf("Lương cao nhất  : %,.0f VNĐ\n", max);
                        System.out.printf("Lương thấp nhất : %,.0f VNĐ\n", min);
                        System.out.printf("Tổng tiền lương : %,.0f VNĐ\n", tongLuong);
                    }
                    break;

                case 3:
                    System.out.println("\n--- TỔNG TIỀN THƯỞNG ---");
                    if (danhSachLuong.isEmpty()) {
                        System.out.println("Chưa có dữ liệu.");
                    } else {
                        double tongTienThuong = 0;
                        for (Double luongNV : danhSachLuong) {
                            double thuong = 0;
                            if (luongNV < 5000000) {
                                thuong = luongNV * 0.05;
                            } else if (luongNV <= 15000000) {
                                thuong = luongNV * 0.10;
                            } else if (luongNV <= 50000000) {
                                thuong = luongNV * 0.15;
                            } else if (luongNV <= 100000000) {
                                thuong = luongNV * 0.20;
                            } else {
                                thuong = luongNV * 0.25;
                            }
                            tongTienThuong += thuong;
                        }
                        System.out.printf("Tổng tiền thưởng cho toàn bộ nhân viên: %,.0f VNĐ\n", tongTienThuong);
                    }
                    break;

                case 4:
                    System.out.println("Chương trình đã kết thúc.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ (1-4).");
            }
        } while (true);
    }
}