package QuanLyBanHangTrongSieuThi;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();
        tabPane.getTabs().add(new Tab("Mặt hàng", new MatHangPane()));
        tabPane.getTabs().add(new Tab("Khách hàng", new KhachHangPane()));
        tabPane.getTabs().add(new Tab("Mua hàng", new MuaHangPane()));
        tabPane.getTabs().add(new Tab("Hóa đơn", new HoaDonPane()));

        Scene scene = new Scene(tabPane, 900, 600);
        primaryStage.setTitle("Quản lý bán hàng siêu thị");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}