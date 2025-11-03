package QuanLyBanHangTrongSieuThi;

import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import java.util.ArrayList;
import java.util.List;

public class KhachHangPane extends VBox {
    private ObservableList<KhachHang> data;

    public KhachHangPane() {
        setSpacing(10);
        setPadding(new Insets(10));

        TextField tenField = new TextField();
        tenField.setPromptText("Họ và tên");
        TextField diaChiField = new TextField();
        diaChiField.setPromptText("Địa chỉ");
        TextField sdtField = new TextField();
        sdtField.setPromptText("10 chữ số");
        Button addBtn = new Button("Thêm");

        HBox form = new HBox(10, new Label("Họ tên:"), tenField,
                new Label("Địa chỉ:"), diaChiField,
                new Label("SĐT:"), sdtField,
                addBtn);
        form.setAlignment(Pos.CENTER_LEFT);

        TableView<KhachHang> table = new TableView<>();
        TableColumn<KhachHang, Integer> colMa = new TableColumn<>("Mã KH");
        colMa.setCellValueFactory(new PropertyValueFactory<>("maKH"));
        TableColumn<KhachHang, String> colTen = new TableColumn<>("Họ tên");
        colTen.setCellValueFactory(new PropertyValueFactory<>("hoTen"));
        TableColumn<KhachHang, String> colDiaChi = new TableColumn<>("Địa chỉ");
        colDiaChi.setCellValueFactory(new PropertyValueFactory<>("diaChi"));
        TableColumn<KhachHang, String> colSDT = new TableColumn<>("SĐT");
        colSDT.setCellValueFactory(new PropertyValueFactory<>("soDT"));

        table.getColumns().addAll(colMa, colTen, colDiaChi, colSDT);

        List<KhachHang> listFromFile = IOFile.read("KH.TXT");
        KhachHang.updateIdCounter(listFromFile);
        data = FXCollections.observableArrayList(listFromFile);
        table.setItems(data);

        addBtn.setOnAction(e -> {
            try {
                String ten = tenField.getText().trim();
                String diaChi = diaChiField.getText().trim();
                String sdt = sdtField.getText().trim();
                if (ten.isEmpty() || diaChi.isEmpty()) {
                    throw new IllegalArgumentException("Thông tin không được để trống!");
                }
                if (!sdt.matches("\\d{10}")) {
                    throw new IllegalArgumentException("Số điện thoại phải là 10 chữ số!");
                }

                KhachHang kh = new KhachHang(ten, diaChi, sdt);
                data.add(kh);
                IOFile.write("KH.TXT", new ArrayList<>(data));

                tenField.clear();
                diaChiField.clear();
                sdtField.clear();

            } catch (IllegalArgumentException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(form, table);
    }
}