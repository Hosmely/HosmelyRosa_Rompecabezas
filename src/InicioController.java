import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

public class InicioController {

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

    ///
    public ComboBox<String> getComboDificultad() {
        return comboDificultad;
    }

    private ObservableList<String> dificultades = FXCollections.observableArrayList("3x3", "4x4", "6x6", "9x9");
    private ObservableList<String> Tematicas = FXCollections.observableArrayList("Club Penguin", "Pokémon", "Misc");



    public ObservableList<String> getDificultades() {
        return dificultades;
    }

    static String seleccion;

    ///
    @FXML
    public void initialize() {
        comboDificultad.setItems(dificultades);
        comboTheme.setItems(Tematicas);
    }

    @FXML
    public void Cambio(ActionEvent event) throws IOException {
       

        seleccion = comboDificultad.getValue();

        Scenes.cambiarEscena(event, "tablero.fxml", "Tablero");

    }

}
