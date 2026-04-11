import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.text.Font;

public class InicioController {

     @FXML
    private Label titleScreen;
     @FXML
    private Label titleScreen1;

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
         Font fuente = Font.loadFont(getClass().getResourceAsStream("/fonts/PressStart2P-Regular.ttf"), 20);
        titleScreen.setFont(fuente);
        titleScreen1.setFont(fuente);
        comboDificultad.setItems(dificultades);
        comboTheme.setItems(Tematicas);
    }

    @FXML
    public void Cambio(ActionEvent event) throws IOException {
       

        seleccion = comboDificultad.getValue();

        if(seleccion == null)            
            seleccion = "3x3";
    
        Scenes.cambiarEscena(event, "tablero.fxml", "Tablero");

    }


    //  @FXML
    // public void Estilo(){
    //     Font fuente = Font.loadFont(getClass().getResourceAsStream("PressStart2P-Regular"), 28);
    //     titleScreen.setFont(fuente);
    // }
}

