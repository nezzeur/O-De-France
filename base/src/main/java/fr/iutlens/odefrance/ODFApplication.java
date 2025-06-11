package fr.iutlens.odefrance;

import java.io.IOException;

import fr.iutlens.odefrance.controller.AccueilController;
import fr.iutlens.odefrance.controller.StockController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The type Odf application.
 */
public class ODFApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Charge le fichier FXML de ton app (à créer dans resources)
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Accueil.fxml"));
        Parent root = fxmlLoader.load();

        // Récupère le contrôleur si tu en as besoin
        AccueilController controller = fxmlLoader.getController();

        // Ici tu peux initialiser ton modèle ou les données, par exemple :
        // MonModele modele = new MonModele();
        // controller.setModele(modele);

        // Crée la scène et configure la fenêtre
        Scene scene = new Scene(root, 800, 600);
        stage.setTitle("O-de-France");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        launch();
    }
}
