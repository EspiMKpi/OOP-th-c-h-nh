package QuanLyBanHangTrongSieuThi;

import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import java.util.ArrayList;
import java.util.List;

public class MatHangPane extends VBox {
    private ObservableList<MatHang> data;

    public MatHangPane() {
        setSpacing(10);
        setPadding(new Insets(10));

        TextField tenField = new TextField();
        tenField.setPromptText("Tên mặt hàng");
        ComboBox<String> nhomBox = new ComboBox<>();
        nhomBox.getItems().addAll("Hàng thời trang", "Hàng tiêu dùng", "Hàng điện máy", "Hàng gia dụng");
        nhomBox.setPromptText("Chọn nhóm hàng");
        TextField giaField = new TextField();
        giaField.setPromptText("Giá bán");
        Button addBtn = new Button("Thêm");

        HBox form = new HBox(10, new Label("Tên:"), tenField,
                new Label("Nhóm:"), nhomBox,
                new Label("Giá:"), giaField,
                addBtn);
        form.setAlignment(Pos.CENTER_LEFT);

        TableView<MatHang> table = new TableView<>();
        TableColumn<MatHang, Integer> colMa = new TableColumn<>("Mã");
        colMa.setCellValueFactory(new PropertyValueFactory<>("maHang"));
        TableColumn<MatHang, String> colTen = new TableColumn<>("Tên");
        colTen.setCellValueFactory(new PropertyValueFactory<>("tenHang"));
        TableColumn<MatHang, String> colNhom = new TableColumn<>("Nhóm");
        colNhom.setCellValueFactory(new PropertyValueFactory<>("nhomHang"));
        TableColumn<MatHang, Double> colGia = new TableColumn<>("Giá");
        colGia.setCellValueFactory(new PropertyValueFactory<>("giaBan"));

        colGia.setCellFactory(tc -> new TableCell<>() {
            @Override
            protected void updateItem(Double price, boolean empty) {
                super.updateItem(price, empty);
                if (empty) {
                    setText(null);
                } else {
                    setText(String.format("%,.0f", price));
                }
            }
        });

        table.getColumns().addAll(colMa, colTen, colNhom, colGia);

        List<MatHang> listFromFile = IOFile.read("MH.TXT");
        MatHang.updateIdCounter(listFromFile);
        data = FXCollections.observableArrayList(listFromFile);
        table.setItems(data);

        addBtn.setOnAction(e -> {
            try {
                String ten = tenField.getText().trim();
                String nhom = nhomBox.getValue();
                if (ten.isEmpty() || nhom == null) {
                    throw new IllegalArgumentException("Tên hàng và nhóm hàng không được để trống.");
                }
                double gia = Double.parseDouble(giaField.getText());
                if (gia <= 0) {
                    throw new IllegalArgumentException("Giá bán phải là số dương.");
                }

                MatHang mh = new MatHang(ten, nhom, gia);
                data.add(mh);
                IOFile.write("MH.TXT", new ArrayList<>(data));

                tenField.clear();
                giaField.clear();
                nhomBox.getSelectionModel().clearSelection();

            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Giá bán phải là một con số!").show();
            } catch (IllegalArgumentException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(form, table);
    }
}