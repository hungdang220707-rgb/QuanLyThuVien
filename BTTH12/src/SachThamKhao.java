public class SachThamKhao extends Sach {
    private double thue; // Ví dụ: 0.1 cho 10%

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia * (1 + thue);
    }

    @Override
    public String toString() {
        return "[Sách tham khảo] " + super.toString() + ", Thuế: " + (thue * 100) + "%";
    }
}