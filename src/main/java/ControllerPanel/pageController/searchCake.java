package ControllerPanel.pageController;

import DB.DbConnection;
import Model.Cake;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class searchCake implements Initializable {
    public JFXTextField txt_id;
    public TableView tblCollection;
    public TableColumn cal_id;
    public TableColumn cal_name;
    public TableColumn cal_qty;
    public TableColumn cal_shop_name;
    public TableColumn cal_date;
    public TableColumn cal_payment;
    public JFXTextField txt_name;
    public JFXTextField txt_qty;
    public JFXTextField txt_shop_name;
    public JFXTextField txt_date;
    public JFXTextField txt_payment;

    public void btnLoadData(ActionEvent actionEvent) {
        try {
            Connection connection = DbConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM cake WHERE id = ? ");
            preparedStatement.setInt(1,Integer.parseInt(txt_id.getText()));
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();

            Cake cake = new Cake(
                    resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getInt(3),
                    resultSet.getString(4),
                    resultSet.getDate(5).toLocalDate(),
                    resultSet.getString(6)
            );

            setValue(cake);


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void setValue(Cake cake){
        txt_id.setText(String.valueOf(cake.getId()));
        txt_name.setText(cake.getName());
        txt_qty.setText(String.valueOf(cake.getQty()));
        txt_shop_name.setText(cake.getShop_name());
        txt_date.setText(cake.getDate().toString());
        txt_payment.setText(cake.getStage());
    }

    public void loaddatatale(){
        cal_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        cal_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        cal_qty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        cal_shop_name.setCellValueFactory(new PropertyValueFactory<>("shopname"));
        cal_date.setCellValueFactory(new PropertyValueFactory<>("date"));
        cal_payment.setCellValueFactory(new PropertyValueFactory<>("stage"));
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
        loaddatatale();
        tblCollection.getSelectionModel().selectedItemProperty().addListener((observableValue, o, t1) -> {
            assert t1 !=null;
            setvaluesnew((Cake) t1);
        });
    }

    public void setvaluesnew(Cake cake){
        txt_id.setText(String.valueOf(cake.getId()));
        txt_name.setText(cake.getName());
        txt_qty.setText(String.valueOf(cake.getQty()));
        txt_shop_name.setText(cake.getShop_name());
        txt_date.setText(cake.getDate().toString());
        txt_payment.setText(cake.getStage());
    }
}
