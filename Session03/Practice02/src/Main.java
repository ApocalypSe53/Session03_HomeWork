import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Double> danhSachDiem = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int luaChon = 0;

        do {
            System.out.println("\n====== QUẢN LÝ ĐIỂM HỌC VIÊN ======");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát chương trình");
            System.out.print("Vui lòng chọn chức năng (1-3): ");

            if (!sc.hasNextInt()) {
                System.out.println("Lựa chọn không hợp lệ!");
                sc.next();
                continue;
            }
            luaChon = sc.nextInt();

            switch (luaChon) {
                case 1:
                    System.out.println("\n--- 1. NHẬP ĐIỂM HỌC VIÊN ---");
                    System.out.println("(Nhập -1 để kết thúc quá trình nhập)");

                    while (true) {
                        System.out.print("Nhập điểm: ");
                        if (!sc.hasNextDouble()) {
                            System.out.println("Dữ liệu không hợp lệ. Vui lòng nhập số thực!");
                            sc.next();
                            continue;
                        }

                        double diem = sc.nextDouble();

                        if (diem == -1) {
                            System.out.println("Hoàn tất quá trình nhập điểm.");
                            break;
                        }

                        if (diem < 0 || diem > 10) {
                            System.out.println("Cảnh báo: Điểm không hợp lệ (phải từ 0-10). Vui lòng nhập lại!");
                            continue;
                        }

                        danhSachDiem.add(diem);

                        String xepLoai = "";
                        if (diem < 5) {
                            xepLoai = "Yếu";
                        } else if (diem < 7) {
                            xepLoai = "Trung Bình";
                        } else if (diem < 8) {
                            xepLoai = "Khá";
                        } else if (diem < 9) {
                            xepLoai = "Giỏi";
                        } else {
                            xepLoai = "Xuất sắc";
                        }
                        System.out.println("-> Xếp loại: " + xepLoai);
                    }
                    break;

                case 2:
                    System.out.println("\n--- 2. THỐNG KÊ DỮ LIỆU ---");

                    if (danhSachDiem.isEmpty()) {
                        System.out.println("Chưa có dữ liệu. Vui lòng nhập điểm trước!");
                    } else {
                        int soHocVien = danhSachDiem.size();
                        double tongDiem = 0;
                        double diemCaoNhat = danhSachDiem.get(0);
                        double diemThapNhat = danhSachDiem.get(0);

                        for (int i = 0; i < soHocVien; i++) {
                            double diem = danhSachDiem.get(i);
                            tongDiem += diem;

                            if (diem > diemCaoNhat) {
                                diemCaoNhat = diem;
                            }
                            if (diem < diemThapNhat) {
                                diemThapNhat = diem;
                            }
                        }

                        double diemTrungBinh = tongDiem / soHocVien;

                        System.out.print("Danh sách điểm đã nhập: ");
                        for (Double d : danhSachDiem) {
                            System.out.print(d + "  ");
                        }
                        System.out.println();

                        System.out.println("Số học viên đã nhập: " + soHocVien);
                        System.out.printf("Điểm trung bình    : %.2f\n", diemTrungBinh);
                        System.out.println("Điểm cao nhất      : " + diemCaoNhat);
                        System.out.println("Điểm thấp nhất     : " + diemThapNhat);
                    }
                    break;

                case 3:
                    System.out.println("Đã kết thúc chương trình. Tạm biệt!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 3.");
            }
        } while (true);
    }
}