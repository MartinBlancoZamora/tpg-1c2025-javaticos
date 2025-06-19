package org.ayed.javafx;

import org.ayed.balatro.BarajaFrancesa;
import org.ayed.balatro.Carta;
import org.ayed.balatro.Joker;
import org.ayed.balatro.Mano;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class InterfazBalatroFX extends Application {

    private Mano mano;
    private TextArea cartasArea;
    private TextArea jokersArea;
    private TextArea sinergiaArea;
    private int ronda = 1;
    
    //Scanner scanner = new Scanner(System.in);

    @Override
    public void start(Stage primaryStage) {
        BarajaFrancesa baraja = new BarajaFrancesa();
        mano = new Mano(baraja);

        cartasArea = new TextArea();
        cartasArea.setEditable(false);

        jokersArea = new TextArea();
        jokersArea.setEditable(false);

        sinergiaArea = new TextArea();
        sinergiaArea.setEditable(false);
        sinergiaArea.setPrefRowCount(3);

        Button agregarCartaBtn = new Button("Agregar Carta");
        agregarCartaBtn.setOnAction(e -> {
            mano.agregarCarta();
            actualizarVista();
        });

        Button quitarCartaBtn = new Button("Quitar Carta");
        quitarCartaBtn.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Quitar Carta");
            dialog.setHeaderText("Ingrese el índice de la carta a quitar (1 a 5):");
            dialog.setContentText("Índice:");

            dialog.showAndWait().ifPresent(input -> {
                try {
                    int indice = Integer.parseInt(input);
                    if (indice >= 1 && indice <= 5) {
                        mano.eliminarCarta(indice - 1);
                        actualizarVista();
                    } else {
                        mostrarError("Índice fuera de rango. Debe estar entre 1 y 5.");
                    }
                } catch (NumberFormatException ex) {
                    mostrarError("Por favor, ingrese un número válido.");
                }
            });
        });

        Button agregarJokerBtn = new Button("Agregar Joker");
        agregarJokerBtn.setOnAction(e -> {
            mano.agregarJoker();
            actualizarVista();
        });

        Button quitarJokerBtn = new Button("Quitar Joker");
        quitarJokerBtn.setOnAction(e -> {
            mano.quitarJoker();
            actualizarVista();
        });

        Button simularBtn = new Button("Simular Mano");
        simularBtn.setOnAction(e -> {
            mano.simularMano("Jugador", ronda++);
            actualizarVista();
        });

        HBox botones = new HBox(10, agregarCartaBtn, quitarCartaBtn, agregarJokerBtn, quitarJokerBtn, simularBtn);
        botones.setPadding(new Insets(10));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        TitledPane cartasPane = new TitledPane("Cartas en Mano", cartasArea);
        TitledPane jokersPane = new TitledPane("Jokers en Mano", jokersArea);
        TitledPane sinergiaPane = new TitledPane("Sinergia", sinergiaArea);

        layout.getChildren().addAll(cartasPane, jokersPane, sinergiaPane, botones);

        primaryStage.setTitle("Balatro - Simulación de Mano");
        primaryStage.setScene(new Scene(layout, 500, 400));
        primaryStage.show();

        actualizarVista();
    }

    private void actualizarVista() {
        StringBuilder cartasTexto = new StringBuilder();
        StringBuilder jokersTexto = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            Carta carta = mano.getCarta(i);
            if (carta != null) {
                cartasTexto.append(i + 1 + ") ").append(carta.obtenerValor()).append(" de ")
                        .append(carta.obtenerPalo()).append("\n");
            }
        }

        for (int i = 0; i < 5; i++) {
            Joker joker = mano.getJoker(i);
            if (joker != null) {
                jokersTexto.append("- Joker con valor ").append(joker.obtenerValor()).append("\n");
            }
        }

        cartasArea.setText(cartasTexto.toString());
        jokersArea.setText(jokersTexto.toString());
        sinergiaArea.setText("(Aquí se mostraría la sinergia actual si se implementa lógica)");
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarInfo(String titulo, String contenido) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }

    private int getObjetivoRonda(int ronda) {
        switch (ronda) {
            case 1:
                return 100;
            case 2:
                return 200;
            case 3:
                return 300;
            default:
                return 100;
        }
    }

}
