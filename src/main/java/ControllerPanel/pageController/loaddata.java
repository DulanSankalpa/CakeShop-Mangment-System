package ControllerPanel.pageController;

import DB.DbConnection;
import Model.Cake;
import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class loaddata implements Initializable {
    public TableView tblCollection;
    public TableColumn cal_id;
    public TableColumn cal_name;
    public TableColumn cal_qty;
    public TableColumn cal_shop_name;
    public TableColumn cal_p_s_d;
    public TableColumn cal_payment_stage;

    public void btnloadtable() {
        cal_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        cal_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        cal_qty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        cal_shop_name.setCellValueFactory(new PropertyValueFactory<>("shop_name"));
        cal_p_s_d.setCellValueFactory(new PropertyValueFactory<>("date"));
        cal_payment_stage.setCellValueFactory(new PropertyValueFactory<>("stage"));
        try {
            Connection connection = DbConnection.getInstance().getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select * from cake");

            ArrayList<Cake> CakeArrayList = new ArrayList<>();
            while (resultSet.next()){
                CakeArrayList.add(
                        new Cake(
                                resultSet.getInt(1),
                                resultSet.getString(2),
                                resultSet.getInt(3),
                                resultSet.getString(4),
                                resultSet.getDate(5).toLocalDate(),
                                resultSet.getString(6)
                        )
                );
            }
            tblCollection.setItems(FXCollections.observableArrayList(CakeArrayList));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnloadtable();
    }
}
