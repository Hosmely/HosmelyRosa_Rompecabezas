import java.io.Console;
import java.io.IOException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.GridPane;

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

    public GridPane getGridTablero() {
        return gridTablero;
    }

    private String dificultadSeleccionada;

    InicioController infoInicio;
    ManejoImagen manejoImagen = new ManejoImagen();

    FXMLLoader loader = new FXMLLoader(getClass().getResource("Inicio.fxml"));
    Parent root;
    tableroController controller;

    @FXML
    public void initialize() {
        dificultadSeleccionada = InicioController.seleccion;
        String ruta = getClass().getResource("PenguinArt1.png").toExternalForm(); //temporal
        if (dificultadSeleccionada.equalsIgnoreCase("3x3")) { 
            
            Platform.runLater(() -> {
                manejoImagen.dividirImagen(gridTablero, ruta, 3, 3);
            });
        }
         if (dificultadSeleccionada.equalsIgnoreCase("4x4")) { 

            Platform.runLater(() -> {
                manejoImagen.dividirImagen(gridTablero, ruta, 4, 4);
            });
        }
         if (dificultadSeleccionada.equalsIgnoreCase("6x6")) {

            Platform.runLater(() -> {
                manejoImagen.dividirImagen(gridTablero, ruta, 6, 6);
            });
        }
         if (dificultadSeleccionada.equalsIgnoreCase("9x9")) { 

            Platform.runLater(() -> {
                manejoImagen.dividirImagen(gridTablero, ruta, 9, 9);
            });
        }
    }


    @FXML
    public void cancelarPartida(ActionEvent event)throws Exception{ //TODO: agregar alerts y proper try/catch

        Scenes.cambiarEscena(event, "Inicio.fxml", "Inicio");
    }
}
