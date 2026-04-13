
import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.text.Font;



public class ImagenController {

@FXML
private Label txt; //label del record
@FXML
private ImageView cargaImagen;

@FXML
private Button btoiniciar;

private static String rutaImagen;

public static String getRutaImagen() {
    return rutaImagen;
}

public static void setRutaImagen(String rutaImagen) {
    ImagenController.rutaImagen = rutaImagen;
}

public void initialize(){
    Font fuente = Font.loadFont(getClass().getResourceAsStream("/fonts/PressStart2P-Regular.ttf"), 10);
    txt.setFont(fuente);
}

public void iniciar( ActionEvent  event){
   try {
      Scenes.cambiarEscena(event, "Tablero.fxml", "Tablero");
   } catch (IOException e) {
      e.printStackTrace();
   }
}


 @FXML
    public void arrastrarImagen(DragEvent event){
      
      Dragboard dragboard = event.getDragboard();
      if(dragboard.hasImage()|| dragboard.hasFiles()){
         event.acceptTransferModes(TransferMode.COPY); 
      }

      event.consume(); //si no es una imagen, se consume
   }


@FXML
public void dropImagen(DragEvent event){
   Dragboard dragboard = event.getDragboard();
try {
        if(dragboard.hasUrl()) {
            rutaImagen = dragboard.getUrl(); //guarda la url de la imagen para referencias fuera de la clase
            Image imagen = new Image(rutaImagen);
            cargaImagen.setImage(imagen);
        } else if(dragboard.hasFiles()) {
            rutaImagen = dragboard.getFiles().get(0).toURI().toString(); 
            Image imagen = new Image(rutaImagen);
            cargaImagen.setImage(imagen);
        }
    } catch(Exception e) {
        e.printStackTrace();
    }
     event.setDropCompleted(true);
    event.consume();
}

@FXML
public void cancelar(ActionEvent event){ //cambia la escena a Inicio si se cancela la accion
    rutaImagen = null;
    try {
            Scenes.cambiarEscena(event, "Inicio.fxml", "Inicio");
        } catch (IOException e) {
            e.printStackTrace();
        };
}


}


