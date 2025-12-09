package cine.vista;

import cine.modelo.*;
import cine.persistencia.PersistenciaDatos;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class CineApp extends Application {

    private Cine cine;
    private Cliente clienteLogueado;

    @Override
    public void start(Stage primaryStage) {
        cine = PersistenciaDatos.cargar();

        if (cine.getSalas().isEmpty()) {
            cine.agregarSala(new Sala(1, "Matrix", 5, 5));
            cine.agregarSala(new Sala(2, "Inception", 5, 5));
        }

        Screen screen = Screen.getPrimary();
        double screenWidth = screen.getVisualBounds().getWidth();
        double screenHeight = screen.getVisualBounds().getHeight();
        primaryStage.setWidth(screenWidth * 0.5);
        primaryStage.setHeight(screenHeight * 0.5);

        mostrarLogin(primaryStage);
    }

    private void mostrarLogin(Stage stage) {
        VBox root = new VBox(10);
        root.setPrefSize(300, 200);

        TextField tfEmail = new TextField();
        tfEmail.setPromptText("Email");
        PasswordField pfPass = new PasswordField();
        pfPass.setPromptText("Contraseña");
        Button btnLogin = new Button("Login");
        Button btnRegistro = new Button("Registrar");

        btnLogin.setOnAction(e -> {
            Cliente c = cine.login(tfEmail.getText(), pfPass.getText());
            if (c != null) {
                clienteLogueado = c;
                mostrarSalas(stage);
            } else {
                Alert a = new Alert(Alert.AlertType.ERROR, "Usuario o contraseña incorrectos");
                a.showAndWait();
            }
        });

        btnRegistro.setOnAction(e -> {
            String email = tfEmail.getText();
            String pass = pfPass.getText();
            if (!email.isEmpty() && !pass.isEmpty()) {
                Cliente nuevo = new Cliente(email, email, pass);
                cine.agregarCliente(nuevo);
                clienteLogueado = nuevo;
                mostrarSalas(stage);
            }
        });

        root.getChildren().addAll(new Label("Login o Registro"), tfEmail, pfPass, btnLogin, btnRegistro);

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Cine - Login");
        stage.show();
    }

    private void mostrarSalas(Stage stage) {
        VBox root = new VBox(10);
        root.setPrefSize(400, 400);
        root.getChildren().add(new Label("Selecciona una sala"));

        for (Sala s : cine.getSalas()) {
            Button b = new Button("Sala " + s.getNumero() + " - " + s.getPelicula());
            b.setOnAction(e -> mostrarButacas(stage, s));
            root.getChildren().add(b);
        }

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Cine - Salas");
    }

    private void mostrarButacas(Stage stage, Sala sala) {
        VBox root = new VBox(5);
        root.getChildren().add(new Label("Sala " + sala.getNumero() + " - " + sala.getPelicula()));

        GridPane grid = new GridPane();
        Butaca[][] butacas = sala.getButacas();
        for (int i = 0; i < butacas.length; i++) {
            for (int j = 0; j < butacas[i].length; j++) {
                Butaca b = butacas[i][j];
                Button btn = new Button(b.getFila() + "-" + b.getNumero());
                btn.setPrefWidth(50);
                btn.setDisable(b.estaOcupada());
                btn.setOnAction(ev -> {
                    cine.agregarEntrada(new Entrada(clienteLogueado, sala, b));
                    btn.setDisable(true);
                });
                grid.add(btn, j, i);
            }
        }
        root.getChildren().add(grid);

        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(e -> mostrarSalas(stage));
        root.getChildren().add(btnVolver);

        Scene scene = new Scene(root);
        stage.setScene(scene);
    }

    @Override
    public void stop() {
        PersistenciaDatos.guardar(cine);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
