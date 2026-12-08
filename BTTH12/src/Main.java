import java.util.ArrayList;
import java.util.List;

public class Main {
    public static double tinhTongTien(List<Sach> dsSach) {
        double tong = 0;
        for (Sach s : dsSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public static void main(String[] args) {
        List<Sach> dsSach = new ArrayList<>();

        dsSach.add(new SachGiaoKhoa("SGK01", "Toán 12", 25000, 10, "moi"));      // 250,000
        dsSach.add(new SachGiaoKhoa("SGK02", "Vật Lý 12", 20000, 5, "cu"));     // 50,000
        dsSach.add(new SachThamKhao("STK01", "Lập trình Java", 120000, 3, 0.08)); // 388,800

        double tongSGK = 0;
        double tongSTK = 0;

        for (Sach s : dsSach) {
            System.out.println(s);
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }

        double tongTatCa = tinhTongTien(dsSach);

        System.out.println("--------------------------------------------------");
        System.out.println("Tổng tiền Sách giáo khoa: " + tongSGK);
        System.out.println("Tổng tiền Sách tham khảo: " + tongSTK);
        System.out.println("Tổng tiền TẤT CẢ sách trong thư viện: " + tongTatCa);
    }
}