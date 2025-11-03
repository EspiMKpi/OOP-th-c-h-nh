package QuanLyBanHangTrongSieuThi;

import java.io.Serializable;

public class MuaHang implements Serializable {
    private KhachHang khachHang;
    private MatHang matHang;
    private int soLuong;

    public MuaHang(KhachHang khachHang, MatHang matHang, int soLuong){
        this.khachHang = khachHang;
        this.matHang = matHang;
        this.soLuong = soLuong;
    }

    public double getThanhTien() {
        return matHang.getGiaBan() * soLuong;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public MatHang getMatHang() {
        return matHang;
    }

    public void setMatHang(MatHang matHang) {
        this.matHang = matHang;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    @Override
    public String toString(){
        return khachHang.getHoTen()+" mua "+matHang.getTenHang()+" x "+soLuong;
    }
}
