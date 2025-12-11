package edu.masanz.da.prog.pmf;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MatrizInteractivaFX extends Application {

    // TODO: Tener una clase con constantes igual seria mejor?
    private static final int TAMANO_CELDA = 50;
    private static final int WIDTH = 200;
    private static final int HEIGHT = 200;
    private GridPane gridPane;

    private Tablero tablero;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);

        gridPane.setStyle("-fx-background-color: white;");
//        gridPane.setHgap(2);
//        gridPane.setVgap(2);

        StackPane root = new StackPane(gridPane);
//        root.setStyle("-fx-background-color: black; -fx-padding: 20;");

        // TODO: aqui podeis crear el objeto que querais que emplee matrices

        tablero = new Tablero(4, 4, 4);
        int[][] matrizEjemplo = tablero.getMatriz();

        // TODO: este metodo hace todo
        pintarMatriz(matrizEjemplo);
        // TODO: podeis redimensionar en funcion de vuestra matriz
        Scene scene = new Scene(root, WIDTH, HEIGHT);

        scene.setOnKeyReleased(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tablero = new Tablero(4, 4, 4);
                pintarMatriz(tablero.getMatriz());
            }
        });

        primaryStage.setTitle("Matriz Interactiva JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void pintarMatriz(int[][] matriz) {
        // TODO: podeis hacer los cambios que querais, pero con cabeza, ya que esto pinta bien
        gridPane.getChildren().clear();

        int filas = matriz.length;
        int cols = matriz[0].length;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < cols; j++) {
                int valor = matriz[i][j];

                Rectangle fondo = new Rectangle(TAMANO_CELDA, TAMANO_CELDA);
                fondo.setFill(obtenerColorPorNumero(valor));

                Label texto = new Label(String.valueOf(valor));
                texto.setTextFill(Color.WHITE);
                texto.setFont(Font.font("Arial", FontWeight.BOLD, 20));

                StackPane celda = new StackPane(fondo, texto);

                final int filaActual = i;
                final int colActual = j;

                celda.setOnMouseEntered(event -> {
                    fondo.setOpacity(0.7);
                });

                celda.setOnMouseExited(event -> {
                    fondo.setOpacity(1);
                });

                celda.setOnMouseClicked(event -> {
                    // TODO: Hacer lo que se quiera cuando se haga clic sobre una celda
                    System.out.println("Has hecho clic en -> Fila: " + filaActual + ", Columna: " + colActual + " | Valor: " + valor);
//                    matriz[filaActual][colActual] = (matriz[filaActual][colActual] + 1) % 4;
                    // TODO: recordar volver a llamar a pintar matriz para ver los cambios
//                    pintarMatriz(matriz);

                    if (tablero.hayBombaEn(filaActual,colActual)){
                        tablero.descubreBombas();
                        System.out.println("BOOM! Has descubierto una bomba en (" + filaActual + ", " + colActual + ")");
                    }else{
                        tablero.calculaBombasVecinas(filaActual,colActual);
                        System.out.println("Has descubierto una celda segura en (" + filaActual + ", " + colActual + ")");
                        if (tablero.estanDescubiertasTodasLasNoBombas()){
                            System.out.println("Enhorabuena, has ganado. FIN.");
                        }
                    }

                    pintarMatriz(matriz);
                });

                gridPane.add(celda, j, i);
            }
        }
    }

    // TODO: ESTO PIDE A GRITOS UN ENUUUUM
    private Color obtenerColorPorNumero(int numero) {
        switch (numero) {
            case 1: return Color.CRIMSON;
            case 2: return Color.ROYALBLUE;
            case 3: return Color.LIMEGREEN;
            default: return Color.rgb(40, 40, 40);
        }
    }
}
