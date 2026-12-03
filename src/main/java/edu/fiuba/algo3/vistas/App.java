package edu.fiuba.algo3.vistas;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Path;
import java.util.List;

import edu.fiuba.algo3.SystemInfo;
import edu.fiuba.algo3.modelo.Coordenada;
import edu.fiuba.algo3.modelo.mechs.Mech;
import edu.fiuba.algo3.modelo.mechs.MechDeArtilleria;
import edu.fiuba.algo3.modelo.mechs.MechDeCanon;
import edu.fiuba.algo3.modelo.mechs.MechDeCombate;
import edu.fiuba.algo3.modelo.partida.ArmadorDePartida;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.LectorArchivo;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terrenos.TerrenosFactory;
import edu.fiuba.algo3.modelo.unidades.ParserUnidades;
import edu.fiuba.algo3.modelo.unidades.UnidadesFactory;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        Thread.setDefaultUncaughtExceptionHandler(App::mostrarError);
        ArmadorDePartida armador = new ArmadorDePartida(
                new LectorArchivo(),
                new ParserTablero(new TerrenosFactory()),
                new ParserUnidades(new UnidadesFactory())
        );

        Partida partida = armador.armarPartida(
                Path.of("src/main/java/edu/fiuba/algo3/inicializacion/mapa.txt"),
                Path.of("src/main/java/edu/fiuba/algo3/inicializacion/unidades.txt"),
                Path.of("src/main/java/edu/fiuba/algo3/inicializacion/emergencias.txt")
        );

        ContenedorTablero contenedorTablero = new ContenedorTablero(stage, partida);
        var scene = new Scene(contenedorTablero, 640, 640);

        ContenedorBienvenido contenedorBienvenido = new ContenedorBienvenido(stage, scene);
        var bienvenida = new Scene(contenedorBienvenido, 480, 220);

        stage.setScene(bienvenida);
        stage.show();
        partida.agregarObserver(observable -> {
            if (partida.esGameOver()) {
                stage.setScene(new Scene(new VistaFinDeJuego(stage, partida), 800, 600));
            }
        });
    }

    private static void mostrarError(Thread thread, Throwable throwable) {
        throwable.printStackTrace();

        // Esto se asegura de que la alerta se muestre en el hilo de la interfaz de usuario
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Hubo un Error");
            alert.setHeaderText(null);
            alert.setGraphic(null);
            alert.setContentText(throwable.getMessage() != null 
                ? throwable.getMessage() 
                : throwable.toString());

            DialogPane dialogPane = alert.getDialogPane();
            dialogPane.setStyle("-fx-font-size: 16px; -fx-alignment: center;");

            alert.showAndWait();
        });


        // ContenedorError contenedorError = new ContenedorError(stage, mensaje);
        // var errorScene = new Scene(contenedorError, 480, 220);
        // stage.setScene(errorScene);
    }

    public static void main(String[] args) {
        launch();
    }

}