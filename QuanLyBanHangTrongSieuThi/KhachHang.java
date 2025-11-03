package QuanLyBanHangTrongSieuThi;
import java.io.Serializable;
public class KhachHang implements Serializable {
    private static int idCounter = 10000;
    private int maKH;
    private String hoTen;
    private String diaChi;
    private String soDT;

    public KhachHang(String hoTen, String diaChi, String soDT){
        this.maKH = idCounter++;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.soDT = soDT;
    }

    public int getMaKH() {
        return maKH;
    }

    public void setMaKH(int maKH) {
        this.maKH = maKH;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    @Override
    public String toString(){
        return maKH + " - " +hoTen;
    }
}
