import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;

public class ManejoImagen {

    public void dividirImagen(GridPane tablero, String rutaImagen, int fila, int columna){
        Image imagen = new Image(rutaImagen);

        double ancho = imagen.getWidth() / columna;
        double alto = imagen.getHeight() / fila;

        double anchoTablero = tablero.getWidth() / columna;
        double altoTablero = tablero.getHeight() / fila;

         // Limpiar constraints anteriores
    tablero.getColumnConstraints().clear();
    tablero.getRowConstraints().clear();


    for(int i = 0; i < columna; i++){
        ColumnConstraints cc = new ColumnConstraints();
        cc.setPercentWidth(100.0 / columna);
        cc.setHgrow(Priority.ALWAYS);
        tablero.getColumnConstraints().add(cc);
    }

    for(int i = 0; i < fila; i++){
        RowConstraints rc = new RowConstraints();
        rc.setPercentHeight(100.0 / fila);
        rc.setVgrow(Priority.ALWAYS);
        tablero.getRowConstraints().add(rc);
    }

        PixelReader lectorPixeles = imagen.getPixelReader();

        for(int i = 0; i < fila; i++){
            for(int j = 0; j < columna; j++){

                WritableImage division = new WritableImage(lectorPixeles, (int)(j*ancho), (int)(i*alto), (int)ancho, (int)alto);
                
                ImageView nuevaDivision = new ImageView(division);
                nuevaDivision.setFitWidth(anchoTablero);
                nuevaDivision.setFitHeight(altoTablero);
                 nuevaDivision.setPreserveRatio(false);
                 StackPane celda = new StackPane();
celda.setStyle("-fx-border-color: black; -fx-border-width: 1;");
celda.getChildren().add(nuevaDivision);

                tablero.add(celda, j, i);
            }
        }
    }
}