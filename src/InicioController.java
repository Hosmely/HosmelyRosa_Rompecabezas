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

    //
    public ComboBox<String> getComboDificultad() {
        return comboDificultad;
    }


    //El 2x2 esta hecho como una salida rapida para verificar que el mensaje de victoria funcione
    private ObservableList<String> dificultades = FXCollections.observableArrayList("2x2 (Prueba)", "3x3", "4x4", "6x6",
            "9x9");
    //Solo contiene 3 fotos por predeterminado
    private ObservableList<String> tematicas = FXCollections.observableArrayList("Club Penguin", "Pokémon", "...");

    
    public ObservableList<String> getDificultades() {
        return dificultades;
    }

    static String seleccion; 
    static String seleccionTheme;


    //
    @FXML
    public void initialize() {
        Font fuente = Font.loadFont(getClass().getResourceAsStream("/fonts/PressStart2P-Regular.ttf"), 20);
        titleScreen.setFont(fuente);
        titleScreen1.setFont(fuente);
        comboDificultad.setItems(dificultades);
        comboTheme.setItems(tematicas);
        labelRecord.setText(String.valueOf(ManejoImagen.record)); 

    }

    @FXML
    public void Cambio(ActionEvent event) { 
        
        seleccion = comboDificultad.getValue();
        seleccionTheme = comboTheme.getValue();
        if (seleccion == null) {  //si el usuario no ha seleccionado nada:
            seleccion = "3x3";
        }
        if(seleccionTheme == null)
            seleccionTheme = "Club Penguin";
       
        try {
            Scenes.cambiarEscena(event, "tablero.fxml", "Tablero");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @FXML
    public void CargarImagen(ActionEvent event) {
    seleccion = comboDificultad.getValue();
    seleccionTheme = comboTheme.getValue();

    if(seleccion == null) seleccion = "3x3";
    if(seleccionTheme == null) seleccionTheme = "Club Penguin";
        try {
            Scenes.cambiarEscena(event, "CargarImagen.fxml", "Cargar Imagen");
        } catch (IOException e) {
            e.printStackTrace();
        }
        ;
    }
}
