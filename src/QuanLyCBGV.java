import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyCBGV {
    private ArrayList<CBGV> danhSach_141 = new ArrayList<>();

    public void nhapCBGV_141(Scanner sc_141) {
        System.out.print("Nhập số cán bộ giáo viên: ");
        int n_141 = sc_141.nextInt();
        sc_141.nextLine();

        for (int i_141 = 0; i_141 < n_141; i_141++) {
            System.out.println("\nCán bộ giáo viên thứ " + (i_141 + 1));
            System.out.print("Họ tên: ");
            String hoTen_141 = sc_141.nextLine();
            System.out.print("Ngày sinh: ");
            String ngaySinh_141 = sc_141.nextLine();
            System.out.print("Quê quán: ");
            String queQuan_141 = sc_141.nextLine();

            System.out.print("Lương cứng: ");
            double luongCung_141 = sc_141.nextDouble();
            System.out.print("Thưởng: ");
            double thuong_141 = sc_141.nextDouble();
            System.out.print("Phạt: ");
            double phat_141 = sc_141.nextDouble();
            sc_141.nextLine();

            Nguoi nguoi_141 = new Nguoi(hoTen_141, ngaySinh_141, queQuan_141);
            danhSach_141.add(new CBGV(nguoi_141, luongCung_141, thuong_141, phat_141));
        }
    }

    public void hienThiTatCa_141() {
        for (CBGV gv_141 : danhSach_141) {
            gv_141.hienThiThongTin_141();
            System.out.println("-----------------");
        }
    }

    // Danh sách giáo viên có lương > 8 triệu
    public void hienThiLuongCao_141() {
        for (CBGV gv_141 : danhSach_141) {
            if (gv_141.tinhLuongThucLinh_141() > 8000000) {
                gv_141.hienThiThongTin_141();
                System.out.println("-----------------");
            }
        }
    }
}
