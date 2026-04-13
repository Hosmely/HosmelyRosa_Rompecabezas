
import java.util.Random;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ManejoImagen {

    Image imagen;

    private int contador = 0;
    static int record = 0;

    public int getContador() {
        return contador;
    }

    public void dividirImagen(GridPane tablero, String rutaImagen, int fila, int columna, Label cantidadMovimientos) {
        tablero.getChildren().clear();
        contador = 0;
        cantidadMovimientos.setText("0");

        imagen = new Image(rutaImagen);  //se toma la imagen alto/ ancho 

        double ancho = imagen.getWidth() / columna;  
        double alto = imagen.getHeight() / fila;

        double anchoTablero = tablero.getWidth() / columna;
        double altoTablero = tablero.getHeight() / fila;

        tablero.getColumnConstraints().clear();
        tablero.getRowConstraints().clear();

        for (int i = 0; i < columna; i++) {
            ColumnConstraints columns = new ColumnConstraints();
            columns.setPercentWidth(100.0 / columna);
            columns.setHgrow(Priority.ALWAYS);
            tablero.getColumnConstraints().add(columns);
        }

        for (int i = 0; i < fila; i++) {
            RowConstraints rows = new RowConstraints();
            rows.setPercentHeight(100.0 / fila);
            rows.setVgrow(Priority.ALWAYS);
            tablero.getRowConstraints().add(rows);
        }

        PixelReader lectorPixeles = imagen.getPixelReader();

        Random r = new Random();
        int indice;
        boolean indicesUsados[] = new boolean[fila * columna];   //matriz booleana que marca indices usados
        int piezaExcluida = (fila - 1) * columna + (columna - 1);  // la division de la imagen excluye la esquina derecha del puzzle para que esta quede vacia
        indicesUsados[piezaExcluida] = true; 

        for (int i = 0; i < fila; i++) {
            for (int j = 0; j < columna; j++) {
                if (i == fila - 1 && j == columna - 1)
                    continue;
                WritableImage division = new WritableImage(lectorPixeles, (int) (j * ancho), (int) (i * alto),
                        (int) ancho, (int) alto);

                ImageView nuevaDivision = new ImageView(division);

                nuevaDivision.setFitWidth(anchoTablero);   //se asegura de que la imagen se ajuste al tamaño del gridPane/ celda
                nuevaDivision.setFitHeight(altoTablero);
                nuevaDivision.setPreserveRatio(false);

                StackPane celda = new StackPane();
                celda.setUserData(i + "," + j);  //para guardar la posicion correcta
                celda.setStyle("-fx-border-color: black; -fx-border-width: 0.5;");
                celda.getChildren().add(nuevaDivision);

                celda.setOnMouseClicked(e -> { // interaccion del usuario con el tablero
                    int filaSeleccionada = GridPane.getRowIndex(celda);
                    int colSeleccionada = GridPane.getColumnIndex(celda);

                    if (mecanicaMovimiento(tablero, fila, columna, celda, filaSeleccionada, colSeleccionada) == 1) { 
                        contador++;
                        cantidadMovimientos.setText(String.valueOf(contador));

                        if (estaOrganizado(tablero)) {
                            ControladorMensajes.mostrarVictoria((Stage) cantidadMovimientos.getScene().getWindow());// mensajeGanador();
                            if (contador > record) {
                                record = contador;  
                            }
                        }

                    }

                });

                do {
                    indice = r.nextInt(fila * columna); //genera un numero random en el rango de la cantidad de celdas del tablero

                } while (indicesUsados[indice]);  
                indicesUsados[indice] = true;

                int filaAleatoria = indice / columna;  
                int colAleatoria = indice % columna;

                tablero.add(celda, colAleatoria, filaAleatoria);
            }
        }

        WritableImage piezaFinal = new WritableImage(lectorPixeles,  //Image view por separado del conjunto de imagenes desorganizadas
                (int) ((columna - 1) * ancho),                // La esquina vacia por donde empieza el puzzle
                (int) ((fila - 1) * alto),
                (int) ancho,
                (int) alto);

        ImageView viewFinal = new ImageView(piezaFinal);
        viewFinal.setFitWidth(anchoTablero);
        viewFinal.setFitHeight(altoTablero);
        viewFinal.setPreserveRatio(false);

        StackPane celdaFinal = new StackPane();
        celdaFinal.setStyle("-fx-border-color: black; -fx-border-width: 0.5;");
        celdaFinal.getChildren().add(viewFinal);
        celdaFinal.setVisible(false);    

        // tablero.add(celdaFinal, columna - 1, fila - 1);

    }

    public int mecanicaMovimiento(GridPane tablero, int fila, int columna, StackPane celda, int filaSeleccionada,
            int colSeleccionada) {  
                //las posiciones posibles alrededor de una celda seleccionada, arriba, abajo, izquierda, derecha.
        int[][] posicionesCercanas = { { filaSeleccionada - 1, colSeleccionada },
                { filaSeleccionada + 1, colSeleccionada }, { filaSeleccionada, colSeleccionada - 1 },
                { filaSeleccionada, colSeleccionada + 1 } };

        for (int[] posicion : posicionesCercanas) {
            int f = posicion[0]; // fila
            int c = posicion[1]; // columna

            if (f < 0 || c < 0 || f >= fila || c >= columna) //por si selecciona una celda que esta en los bordes del tablero
                continue;
            if (estaVacia(tablero, f, c)) {    //si la posicion adyacente esta vacia, se cambian de posicion intercambiando indices
                GridPane.setRowIndex(celda, f);  
                GridPane.setColumnIndex(celda, c);
                return 1;       // devuelve uno para verificar el conteo de los movimientos
            }
        }
        return 0; // si es cero, el movimiento  no cuenta
    }

    private boolean estaVacia(GridPane tablero, int f, int c) {
        for (Node nodo : tablero.getChildren()) {
            Integer fila = GridPane.getRowIndex(nodo);
            Integer col = GridPane.getColumnIndex(nodo);

            if (fila != null && col != null && fila == f && col == c)
                return false;
        }
        return true;
    }

    public void reiniciar(GridPane tablero) { //limpia los constraints del tablero, filas y columnas para que no se superpongan al reiniciar
        contador = 0;
        tablero.getChildren().clear();
        tablero.getColumnConstraints().clear();
        tablero.getRowConstraints().clear();

    }

    public boolean estaOrganizado(GridPane tablero) {

        for (Node nodo : tablero.getChildren()) {
            Integer filActual = GridPane.getRowIndex(nodo);
            Integer colActual = GridPane.getColumnIndex(nodo);

            if (filActual == null || colActual == null)
                continue;

            String posCorrecta = (String) nodo.getUserData(); //utiliza la data asignada al dividir el tablero, antes de ser desorganizado
            if (posCorrecta == null) // ignora la celda vacia
                continue;
            String parte[] = posCorrecta.split(",");
            int filaCorrecta = Integer.parseInt(parte[0]);
            int colCorrecta = Integer.parseInt(parte[1]);

            if (filActual != filaCorrecta || colActual != colCorrecta) {
                return false;
            }

        }
        return true; //Si TODAS las imagenes estan en su lugar, el puzzle esta organizado

    }

}
