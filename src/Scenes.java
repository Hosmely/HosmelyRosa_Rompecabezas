import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

public class Scenes {

    public static void cambiarEscena(ActionEvent event, String fxml, String Titulo) throws IOException {
    Stage stage;

    if(event.getSource() instanceof MenuItem){  //Para cambiar escena desde el MenuItem cancelar partida
        MenuItem item = (MenuItem) event.getSource();
        stage = (Stage) item.getParentPopup().getOwnerWindow();
    } else {
        Node node = (Node) event.getSource(); // Para cambiar escena desde un boton
        stage = (Stage) node.getScene().getWindow();
    }

    Parent root = FXMLLoader.load(Scenes.class.getResource(fxml));
    stage.setScene(new Scene(root));
    stage.setTitle(Titulo);
    stage.show();
}
}
