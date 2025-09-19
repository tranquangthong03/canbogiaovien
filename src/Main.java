import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc_141 = new Scanner(System.in);
        QuanLyCBGV qlcb_141 = new QuanLyCBGV();

        while (true) {
            System.out.println("\n===== MENU CÁN BỘ GIÁO VIÊN =====");
            System.out.println("1. Nhập danh sách cán bộ giáo viên");
            System.out.println("2. Hiển thị tất cả cán bộ giáo viên");
            System.out.println("3. Hiển thị cán bộ giáo viên có lương > 8 triệu");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_141 = sc_141.nextInt();
            sc_141.nextLine();

            switch (chon_141) {
                case 1 -> qlcb_141.nhapCBGV_141(sc_141);
                case 2 -> qlcb_141.hienThiTatCa_141();
                case 3 -> qlcb_141.hienThiLuongCao_141();
                case 4 -> {
                    System.out.println("Thoát chương trình.");
                    sc_141.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}
