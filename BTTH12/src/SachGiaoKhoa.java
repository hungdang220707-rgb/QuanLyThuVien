public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if ("cu".equalsIgnoreCase(tinhTrang)) {
            return soLuong * donGia * 0.5;
        }
        return soLuong * donGia;
    }

    @Override
    public String toString() {
        return "[Sách giáo khoa] " + super.toString() + ", Tình trạng: " + tinhTrang;
    }
}