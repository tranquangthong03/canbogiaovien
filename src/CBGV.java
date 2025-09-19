public class CBGV {
    private Nguoi nguoi_141;
    private double luongCung_141;
    private double thuong_141;
    private double phat_141;

    public CBGV(Nguoi nguoi_141, double luongCung_141, double thuong_141, double phat_141) {
        this.nguoi_141 = nguoi_141;
        this.luongCung_141 = luongCung_141;
        this.thuong_141 = thuong_141;
        this.phat_141 = phat_141;
    }

    public double tinhLuongThucLinh_141() {
        return luongCung_141 + thuong_141 - phat_141;
    }

    public void hienThiThongTin_141() {
        nguoi_141.hienThiThongTin_141();
        System.out.printf("Lương cứng: %.2f, Thưởng: %.2f, Phạt: %.2f, Lương thực lĩnh: %.2f%n",
                luongCung_141, thuong_141, phat_141, tinhLuongThucLinh_141());
    }
}
