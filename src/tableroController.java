
import java.io.IOException;
import java.util.Optional;

import javafx.application.Platform;
import javafx.event.ActionEvent;

import javafx.fxml.FXML;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;

import javafx.scene.layout.GridPane;

import javafx.stage.Stage;

public class tableroController {

    @FXML
    private MenuBar menuTablero;

    @FXML
    private Menu opEditar;

    @FXML
    private MenuItem opCancelar;

    @FXML
    private Menu opAyuda;

    @FXML
    private MenuItem opAcerca;

    @FXML
    private MenuItem opComoJugar;

    @FXML
    private GridPane gridTablero;

    @FXML
    private Label cantidadMovimientos;

    @FXML
    private Button btonReiniciar;


    private String dificultadSeleccionada;
    private String themeSeleccionado;

    InicioController infoInicio;
    ManejoImagen manejoImagen = new ManejoImagen();

    private Image icon = new Image("/fotos/cookie1.png"); 

    private String ruta;

    @FXML
    public void initialize() {

        dificultadSeleccionada = InicioController.seleccion;  // toma los valores obtenidos antes de cambiar la escena
        themeSeleccionado = InicioController.seleccionTheme;
        ruta = ImagenController.getRutaImagen(); //busca la imagen desde la escena CargarImagen

        if (ruta == null) { // si es nulo, entonces se busca desde los valores preseleccionados/ predeterminados en Inicio

            if (themeSeleccionado.equalsIgnoreCase("Club Penguin")) {
                ruta = getClass().getResource("/fotos/PenguinArt1.png").toExternalForm();
            } else if (themeSeleccionado.equalsIgnoreCase("Pokémon")) {
                ruta = getClass().getResource("/fotos/pikachu.png").toExternalForm();
            } else if (themeSeleccionado.equalsIgnoreCase("...")) {
                ruta = getClass().getResource("/fotos/toad.png").toExternalForm();
            }
        }
        if (dificultadSeleccionada.equalsIgnoreCase("2x2 (Prueba)")) {  //compara los valores con el obtenido

            Platform.runLater(() -> { // usa platform.runLater para poder cargar las imagenes correctamente en el GridPane
                manejoImagen.dividirImagen(gridTablero, ruta, 2, 2, cantidadMovimientos);  
            });

        }
        if (dificultadSeleccionada.equalsIgnoreCase("3x3")) {

            Platform.runLater(() -> {
                manejoImagen.dividirImagen(gridTablero, ruta, 3, 3, cantidadMovimientos);
            });

        }
        if (dificultadSeleccionada.equalsIgnoreCase("4x4")) {

            Platform.runLater(() -> {
                manejoImagen.dividirImagen(gridTablero, ruta, 4, 4, cantidadMovimientos);
            });
        }
        if (dificultadSeleccionada.equalsIgnoreCase("6x6")) {

            Platform.runLater(() -> {
                manejoImagen.dividirImagen(gridTablero, ruta, 6, 6, cantidadMovimientos);
            });
        }
        if (dificultadSeleccionada.equalsIgnoreCase("9x9")) {

            Platform.runLater(() -> {
                manejoImagen.dividirImagen(gridTablero, ruta, 9, 9, cantidadMovimientos);
            });
        }

    }

    @FXML
    public void Reiniciar() {
        manejoImagen.reiniciar(gridTablero);
        initialize();
    }


    //Verificaciones, alertas e informaciones al interactuar con el menu
    @FXML
    public void cancelarPartida(ActionEvent event) { 
        
        Alert confirmar = new Alert(Alert.AlertType.WARNING);
        Stage stage = (Stage) confirmar.getDialogPane().getScene().getWindow();
        stage.getIcons().add(icon);
        confirmar.setTitle("Cancelar");
        confirmar.setHeaderText("Seguro que deseas cancelar la partida?");
        confirmar.setContentText("Si lo haces, perderás todo tu progreso");

        ButtonType si = new ButtonType("Sí");
        ButtonType no = new ButtonType("No");

        confirmar.getButtonTypes().setAll(si, no);
        Optional<ButtonType> res = confirmar.showAndWait();
        if (res.isPresent() && res.get() == si){
            ImagenController.setRutaImagen(null);

            try {
                Scenes.cambiarEscena(event, "Inicio.fxml", "Inicio");
            } catch (IOException e) {
            }
        }

    }

    @FXML
    public void reglas() {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        Stage stage = (Stage) info.getDialogPane().getScene().getWindow();
        stage.getIcons().add(icon);
        info.setTitle("Cómo jugar");
        info.setHeaderText("REGLAS");
        info.setContentText("- Solo se pueden mover piezas adyacentes al espacio vacío\r\n" +
                "- El juego termina cuando la imagen queda completamente ordenada\n\n" + "Tu puedes!!!");
        info.showAndWait();
    }

    @FXML
    public void Acercade() {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        Stage stage = (Stage) info.getDialogPane().getScene().getWindow();
        stage.getIcons().add(icon);
        info.setTitle("Acerca de");
        info.setHeaderText("Rompecabezas deslizantes, by Cookie!");
        info.setContentText("- Version 1.0\r\n" +
                "-Abril 2026");
        info.showAndWait();
    }
}
