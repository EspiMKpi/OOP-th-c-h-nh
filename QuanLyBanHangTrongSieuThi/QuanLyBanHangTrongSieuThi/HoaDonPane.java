package QuanLyBanHangTrongSieuThi;

import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HoaDonPane extends VBox {
    public HoaDonPane() {
        setSpacing(10);
        setPadding(new Insets(10));

        TextArea area = new TextArea();
        area.setPrefHeight(500);
        area.setEditable(false);
        area.setFont(javafx.scene.text.Font.font("Monospaced", 12));

        Button showBtn = new Button("Lập Tất Cả Hóa Đơn");

        showBtn.setOnAction(e -> {
            List<MuaHang> dsMuaHang = IOFile.read("QLBH.TXT");
            if (dsMuaHang.isEmpty()) {
                area.setText("Chưa có thông tin mua hàng nào.");
                return;
            }

            Map<KhachHang, List<MuaHang>> hoaDonTheoKH = dsMuaHang.stream()
                    .collect(Collectors.groupingBy(MuaHang::getKhachHang));

            StringBuilder sb = new StringBuilder();

            for (Map.Entry<KhachHang, List<MuaHang>> entry : hoaDonTheoKH.entrySet()) {
                KhachHang kh = entry.getKey();
                List<MuaHang> items = entry.getValue();
                double tongTien = 0;

                sb.append("------------------------------------------------------------------\n");
                sb.append("                      HOÁ ĐƠN BÁN LẺ\n");
                sb.append("------------------------------------------------------------------\n");
                sb.append("Khách hàng: ").append(kh.getHoTen()).append(" (Mã KH: ").append(kh.getMaKH()).append(")\n");
                sb.append("Địa chỉ: ").append(kh.getDiaChi()).append("\n");
                sb.append("------------------------------------------------------------------\n");
                sb.append(String.format("%-25s | %-10s | %-15s | %-15s\n",
                        "Tên Hàng", "Số Lượng", "Đơn Giá", "Thành Tiền"));
                sb.append("------------------------------------------------------------------\n");

                for (MuaHang item : items) {
                    double thanhTien = item.getThanhTien();
                    tongTien += thanhTien;

                    sb.append(String.format("%-25s | %-10d | %-15.0f | %-15.0f\n",
                            item.getMatHang().getTenHang(),
                            item.getSoLuong(),
                            item.getMatHang().getGiaBan(),
                            thanhTien));
                }
                sb.append("------------------------------------------------------------------\n");
                sb.append(String.format("TỔNG CỘNG: %,.0f VND\n\n\n", tongTien));
            }
            area.setText(sb.toString());
        });

        getChildren().addAll(showBtn, area);
    }
}