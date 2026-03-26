package com.example.maquinaturingfx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class TuringController {
    @FXML
    private Button btnCargar;

    @FXML
    private Button btnPaso;

    @FXML private ComboBox<String> comboEjercicios;

    @FXML
    private Button btnReiniciar;
    private List<String> cinta = new ArrayList<>();
    private int cabezal = 0;
    private String estadoActual = "q0";

    @FXML
    public void initialize() {
        // Esto soluciona que no encuentres "Items" en Scene Builder
        if (comboEjercicios != null) {
            comboEjercicios.getItems().addAll("Inversor de Bits", "Verificador de Paridad");
            comboEjercicios.setValue("Inversor de Bits");
        }
    }
    @FXML
    private HBox cintaHBox;

    @FXML
    private Label lblCabezal;

    @FXML
    private Label lblEstado;

    @FXML
    private TextField txtEntrada;

    @FXML
    void onCargarClick() {
        cinta.clear();
        String texto = txtEntrada.getText();
        if (texto.isEmpty()) texto = "B";
        for (char c : texto.toCharArray()) {
            cinta.add(String.valueOf(c));
        }
        cinta.add("B");
        cabezal = 0;
        estadoActual = "q0";
        actualizarUI();
    }


    @FXML
    void onPasoClick() {
        if (estadoActual.equals("HALT") || cinta.isEmpty()) return;
        String simbolo = cinta.get(cabezal);
        String seleccion = comboEjercicios.getValue();

        if (seleccion.equals("Inversor de Bits")) {
            if (simbolo.equals("0")) { cinta.set(cabezal, "1"); mover(1, "q0"); }
            else if (simbolo.equals("1")) { cinta.set(cabezal, "0"); mover(1, "q0"); }
            else if (simbolo.equals("B")) { estadoActual = "HALT"; }
        }
        else if (seleccion.equals("Verificador de Paridad")) {
            if (estadoActual.equals("q0")) {
                if (simbolo.equals("1")) mover(1, "q1");
                else if (simbolo.equals("0")) mover(1, "q0");
                else if (simbolo.equals("B")) { cinta.set(cabezal, "PAR"); estadoActual = "HALT"; }
            } else if (estadoActual.equals("q1")) {
                if (simbolo.equals("1")) mover(1, "q0");
                else if (simbolo.equals("0")) mover(1, "q1");
                else if (simbolo.equals("B")) { cinta.set(cabezal, "IMP"); estadoActual = "HALT"; }
            }
        }
        actualizarUI();
    }

    @FXML
    void onReiniciarClick() {
        onCargarClick(); }

    private void mover(int dist, String nuevoEstado) {
        cabezal += dist;
        estadoActual = nuevoEstado;
        if (cabezal >= cinta.size()) cinta.add("B");
    }

    private void actualizarUI() {
        cintaHBox.getChildren().clear();
        for (int i = 0; i < cinta.size(); i++) {
            StackPane celda = new StackPane();
            Rectangle rect = new Rectangle(40, 40);
            rect.setStroke(Color.BLACK);
            rect.setFill(i == cabezal ? Color.LIGHTBLUE : Color.WHITE);
            celda.getChildren().addAll(rect, new Label(cinta.get(i)));
            cintaHBox.getChildren().add(celda);
        }
        lblEstado.setText("Estado: " + estadoActual);
        lblCabezal.setText("Posición: " + cabezal);
    }
}