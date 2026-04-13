import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ControladorMensajes { //clase para el memsaje de victoria

    @FXML
    private ImageView Layer11;

    @FXML
    private ImageView Layer111;

    @FXML
    private Button botonTerminar;

    @FXML
    private Label labelBienHecho;

    @FXML
    private Label labelGalleta;

    private Image image;
    private Image image2;

    Stage stageTablero;

    public void initialize() {
        image = new Image(getClass().getResourceAsStream("/fotos/cookie1.png"));
        image2 = new Image(getClass().getResourceAsStream("/fotos/cookie2.png"));

        Layer111.setImage(image);

        Layer111.setOnMouseEntered(e -> Layer111.setImage(image2)); //una pequeña "animacion"...
        Layer111.setOnMouseExited(e -> Layer111.setImage(image));

        Font fuente = Font.loadFont(getClass().getResourceAsStream("/fonts/PressStart2P-Regular.ttf"), 16);
        Font fuente2 = Font.loadFont(getClass().getResourceAsStream("/fonts/PressStart2P-Regular.ttf"), 10);
        labelBienHecho.setFont(fuente);
        labelGalleta.setFont(fuente2);

    }

    public static void mostrarVictoria(Stage stageTablero) {

        FXMLLoader loader = new FXMLLoader(Scenes.class.getResource("victoria.fxml"));
        try {
            Parent root = loader.load();
            ControladorMensajes controller = loader.getController();
            controller.stageTablero = stageTablero;
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            Image icon = new Image("/fotos/cookie1.png");
             stage.getIcons().add(icon);
            stage.setScene(scene);
            stage.setTitle("Eureka!!!");
            stage.setResizable(false);

            stage.show();
        } catch (IOException e) {

        }

    }

    @FXML
    public void cerrar(ActionEvent event) {
        Stage stage = (Stage) botonTerminar.getScene().getWindow();
        stage.close();
        stageTablero.close();
        try {
            Scenes.cambiarEscena(event, "Inicio.fxml", "Inicio");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
