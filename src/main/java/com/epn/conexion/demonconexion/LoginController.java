package com.epn.conexion.demonconexion;

import com.epn.conexion.modelo.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.SplitMenuButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;

public class LoginController {
    @FXML private TextField txt_user;
    @FXML private PasswordField txt_password;
    @FXML private SplitMenuButton button_rol;

    private final EntityManager em = Persistence.createEntityManagerFactory("CineUp").createEntityManager();
    private final DAOusuario daOusuario = new DAOusuario(em);

    @FXML
    private void seleccionarRol(ActionEvent event){
        MenuItem item = (MenuItem) event.getSource();
        button_rol.setText(item.getText());
    }

    @FXML
    private void iniciarSesion(){
        String username = txt_user.getText();
        String password = txt_password.getText();

        Usuario usuario = daOusuario.buscarPorUsuario(username);

        if (usuario == null || !BCrypt.checkpw(password, usuario.getPasswordHash())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Usuario o contraseña incorrectos.");
            return;
        }

        abrirPantallaPeliculas();
    }

    @FXML
    private void registrarse(){
        String username = txt_user.getText();
        String password = txt_password.getText();
        String rol = button_rol.getText();

        if (daOusuario.buscarPorUsuario(username) != null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Ese nombre de usuario ya existe.");
            return;
        }

        String hash = BCrypt.hashpw(password, BCrypt.gensalt());
        Usuario usuario = new Usuario(username, hash, rol);
        daOusuario.registrar(usuario);

        mostrarAlerta(Alert.AlertType.INFORMATION, "Usuario registrado correctamente.");
    }

    private void abrirPantallaPeliculas(){
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("mostrar-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 636, 485);
            Stage stage = (Stage) txt_user.getScene().getWindow();
            stage.setTitle("CRUD Peliculas");
            stage.setScene(scene);
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo abrir la pantalla de peliculas.");
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje){
        Alert alerta = new Alert(tipo, mensaje);
        alerta.showAndWait();
    }
}
