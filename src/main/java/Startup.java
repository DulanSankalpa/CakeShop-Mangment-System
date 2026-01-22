import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Startup extends Application {
    public static void main(String[] args) {
        launch();
    }
    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("dashboard/DashBoard.fxml"))));
        stage.show();
        stage.setTitle("Cake Business");
        stage.getIcons().add(
                new Image("img/b74ed07962cc20e4f2c4054daf8f8491-removebg-preview.png")
        );
    }
}
