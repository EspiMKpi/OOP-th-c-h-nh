package QuanLyBanHangTrongSieuThi;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import java.util.ArrayList;
import java.util.Comparator;

public class MuaHangPane extends VBox {
    private ObservableList<MuaHang> data;

    public MuaHangPane() {
        setSpacing(10);
        setPadding(new Insets(10));

        ObservableList<KhachHang> dsKH = FXCollections.observableArrayList(IOFile.read("KH.TXT"));
        ObservableList<MatHang> dsMH = FXCollections.observableArrayList(IOFile.read("MH.TXT"));
        data = FXCollections.observableArrayList(IOFile.read("QLBH.TXT"));

        ComboBox<KhachHang> khBox = new ComboBox<>(dsKH);
        ComboBox<MatHang> mhBox = new ComboBox<>(dsMH);
        TextField slField = new TextField();
        slField.setPromptText("Số lượng");
        Button addBtn = new Button("Thêm");

        HBox form = new HBox(10, new Label("Khách:"), khBox,
                new Label("Mặt hàng:"), mhBox,
                new Label("Số lượng:"), slField,
                addBtn);
        form.setAlignment(Pos.CENTER_LEFT);

        TableView<MuaHang> table = new TableView<>();
        TableColumn<MuaHang, String> colKH = new TableColumn<>("Khách hàng");
        colKH.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getKhachHang().getHoTen()));
        TableColumn<MuaHang, String> colMH = new TableColumn<>("Mặt hàng");
        colMH.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getMatHang().getTenHang()));
        TableColumn<MuaHang, Integer> colSL = new TableColumn<>("Số lượng");
        colSL.setCellValueFactory(new PropertyValueFactory<>("soLuong"));

        table.getColumns().addAll(colKH, colMH, colSL);
        table.setItems(data);

        addBtn.setOnAction(e -> {
            try {
                KhachHang kh = khBox.getValue();
                MatHang mh = mhBox.getValue();
                if (kh == null || mh == null) {
                    throw new IllegalArgumentException("Vui lòng chọn khách hàng và mặt hàng.");
                }
                int sl = Integer.parseInt(slField.getText());
                if (sl <= 0) {
                    throw new IllegalArgumentException("Số lượng phải lớn hơn 0.");
                }

                for (MuaHang m : data) {
                    if (m.getKhachHang().getMaKH() == kh.getMaKH() &&
                            m.getMatHang().getMaHang() == mh.getMaHang()) {
                        throw new Exception("Khách hàng đã mua mặt hàng này rồi!");
                    }
                }

                long count = data.stream()
                        .filter(m -> m.getKhachHang().getMaKH() == kh.getMaKH())
                        .count();
                if (count >= 10) {
                    throw new Exception("Một khách hàng không được mua quá 10 loại mặt hàng.");
                }

                MuaHang mua = new MuaHang(kh, mh, sl);
                data.add(mua);
                IOFile.write("QLBH.TXT", new ArrayList<>(data));

                slField.clear();

            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Số lượng phải là một số nguyên!").show();
            } catch (IllegalArgumentException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        Button sortByNameKH = new Button("Sắp xếp theo Tên KH");
        Button sortByTenMH = new Button("Sắp xếp theo Tên Mặt Hàng");

        sortByNameKH.setOnAction(e -> {
            data.sort(Comparator.comparing(m -> m.getKhachHang().getHoTen()));
        });

        sortByTenMH.setOnAction(e -> {
            data.sort(Comparator.comparing(m -> m.getMatHang().getTenHang()));
        });

        HBox sortPane = new HBox(10, sortByNameKH, sortByTenMH);
        sortPane.setAlignment(Pos.CENTER_LEFT);

        getChildren().addAll(form, table, sortPane);
    }
}