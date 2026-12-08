import java.util.ArrayList;
import java.util.List;

interface IThanhtien {
    double tinhThanhTien();
}

public class Main {
    public static void main(String[] args) {
        List<Sach> dsSach = new ArrayList<>();

        dsSach.add(new SachGiaoKhoa("SGK01", "Toán 12", 25000, 10, "moi"));
        dsSach.add(new SachGiaoKhoa("SGK02", "Vật Lý 12", 20000, 5, "cu"));
        dsSach.add(new SachThamKhao("STK01", "Lập trình Java", 120000, 3, 0.08));

        double tongTien = 0;
        for (Sach s : dsSach) {
            System.out.println(s);
            tongTien += s.tinhThanhTien();
        }

        System.out.println("Tổng thành tiền toàn bộ sách: " + tongTien);
    }
}