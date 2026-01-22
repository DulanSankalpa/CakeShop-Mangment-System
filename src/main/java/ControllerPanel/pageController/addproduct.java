package ControllerPanel.pageController;

import DB.DbConnection;
import Model.Cake;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.ResourceBundle;

public class addproduct implements Initializable {
    public JFXTextField txt_cake_name;
    public JFXTextField txt_cake_qty;
    public JFXTextField txt_shop_name;
    public DatePicker restockdate;
    public JFXComboBox cmbBox;

    public void btnAddProduct(ActionEvent actionEvent) {
        String CAKE_NAME = txt_cake_name.getText();
        int CAKE_Qty = Integer.parseInt(txt_cake_qty.getText());
        String Shop_Name = txt_shop_name.getText();
        LocalDate date = restockdate.getValue();
        String cmb = cmbBox.getValue().toString();

        Cake cake = new Cake(CAKE_NAME,CAKE_Qty,Shop_Name,date,cmb);
        System.out.println(cake);

        try {
            Connection connection = DbConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO cake (name,qty,shopname,adate,stage) value (?,?,?,?,?)");

            preparedStatement.setString(1,cake.getName());
            preparedStatement.setInt(2,cake.getQty());
            preparedStatement.setString(3,cake.getShop_name());
            preparedStatement.setObject(4,cake.getDate());
            preparedStatement.setString(5,cake.getStage());

            if (preparedStatement.executeUpdate()>0){
                new Alert(Alert.AlertType.INFORMATION,"Added Sucessfull...").show();
                clear();
            }else{
                new Alert(Alert.AlertType.ERROR,"Data Enter Fails Please Try Again...").show();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cmbBox.setItems(FXCollections.observableArrayList(
                Arrays.asList("Pending","Not Complete","Complete","Additional Date Request")
        ));
    }

    private void clear(){
        txt_cake_name.clear();
        txt_cake_qty.clear();
        txt_shop_name.clear();
        restockdate.setValue(null);
        cmbBox.getSelectionModel().clearSelection();

    }
}
