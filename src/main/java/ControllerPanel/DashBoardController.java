package ControllerPanel;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashBoardController implements Initializable {
    public AnchorPane ancho_box;

    public void btnaddcake(ActionEvent actionEvent) {

        try {
            URL resource = getClass().getResource("/View/addproduct.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancho_box.getChildren().clear();
            ancho_box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnloadtable(ActionEvent actionEvent) {

        try {
            URL resource = getClass().getResource("/View/LoadData.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancho_box.getChildren().clear();
            ancho_box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnsearchcake(ActionEvent actionEvent) {
        try {
            URL resource = getClass().getResource("/View/searchCake.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancho_box.getChildren().clear();
            ancho_box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void welcomepage() {

        try {
            URL resource = getClass().getResource("/View/WelcomePage.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancho_box.getChildren().clear();
            ancho_box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        welcomepage();
    }

    public void btnMoreOption(ActionEvent actionEvent) {
        try {
            URL resource = getClass().getResource("/View/deletepage.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancho_box.getChildren().clear();
            ancho_box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
