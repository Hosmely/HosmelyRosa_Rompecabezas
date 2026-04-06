import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

public class InicioController {

    //Escena principal

    @FXML
    private Button btonCargarImagen;

    @FXML
    private Button btonIniciar;

    @FXML
    private ComboBox<String> comboTheme;

    @FXML
    private ComboBox<String> comboDificultad; 
 
    @FXML
    private Label labelRecord;

    @FXML
    public void initialize() {
        comboDificultad.setItems(FXCollections.observableArrayList("3x3","4x4","6x6","9x9"));
    }

    @FXML
    public void Cambio(ActionEvent event) throws IOException {
       Scenes.cambiarEscena(event, "tablero.fxml", "Tablero");
    }

}
