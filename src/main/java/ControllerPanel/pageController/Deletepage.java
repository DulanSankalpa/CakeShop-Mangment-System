package ControllerPanel.pageController;


import DB.DbConnection;
import Model.Cake;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Deletepage implements Initializable {


    public JFXTextField txt_id;
    public TableView tblCollection;
    public TableColumn cal_id;
    public TableColumn cal_name;
    public TableColumn cal_qty;
    public TableColumn cal_shop_name;
    public TableColumn cal_date;
    public TableColumn cal_payment;
    public AnchorPane ancher_box;

    public void btndelete(ActionEvent actionEvent) {

        try {
            Connection connection = DbConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM cake WHERE id = ?");
            preparedStatement.setInt(1,Integer.parseInt(txt_id.getText()));

            if(preparedStatement.executeUpdate()>0){
                new Alert(Alert.AlertType.INFORMATION,"Delete Successfull...").show();
            }else{
                new Alert(Alert.AlertType.ERROR,"Fail Delete Please Try Again...").show();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    public void loaddatatale(){
        cal_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        cal_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        cal_qty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        cal_shop_name.setCellValueFactory(new PropertyValueFactory<>("shopname"));
        cal_date.setCellValueFactory(new PropertyValueFactory<>("date"));
        cal_payment.setCellValueFactory(new PropertyValueFactory<>("stage"));
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/CAKESHOP", "root", "1234");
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
        loaddatatale();
    }
}
