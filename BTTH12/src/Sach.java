public abstract class Sach implements IThanhtien {
    protected String maSach;
    protected String tenSach;
    protected double donGia;
    protected int soLuong;

    public Sach(String maSach, String tenSach, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    @Override
    public String toString() {
        return "Mã: " + maSach +
                ", Tên: " + tenSach +
                ", Đơn giá: " + donGia +
                ", Số lượng: " + soLuong +
                ", Thành tiền: " + tinhThanhTien();
    }
}