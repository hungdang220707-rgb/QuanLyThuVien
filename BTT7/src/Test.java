public class BTTH7 {
    public static void main(String[] args) {
        Sach Toan = new Sach();
        Toan.masach = "001";
        Toan.tensach = "Toan Cao Cap";
        Toan.soluong = 5;

        Sach Hoa = new Sach();
        Hoa.masach = "002";
        Hoa.tensach = "Hoa Dai Cuong";
        Hoa.soluong = 10;

        Sach Ly = new Sach();
        Ly.masach = "003";
        Ly.tensach = "Vat Ly Dai Cuong";
        Ly.soluong = 8;

        Toan.inthongtinsach();
        Hoa.inthongtinsach();
        Ly.inthongtinsach();
    }
}