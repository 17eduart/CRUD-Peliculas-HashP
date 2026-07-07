package com.epn.conexion.demonconexion;

import com.epn.conexion.modelo.Crud;
import com.epn.conexion.modelo.Pelicula;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class PeliculasController {
    @FXML private TextField txt_id;
    @FXML private TextField txt_titulo;
    @FXML private TextField txt_director;
    @FXML private TextField txt_anio;
    @FXML private TextField txt_genero;

    @FXML private TableView<Pelicula>tablaPelicula;
    @FXML private TableColumn<Pelicula, Integer> table_id;
    @FXML private TableColumn<Pelicula, String> table_titulo;
    @FXML private TableColumn<Pelicula, String> table_director;
    @FXML private TableColumn<Pelicula, Integer> table_anio;
    @FXML private TableColumn<Pelicula, String> table_genero;

    private final EntityManager em = Persistence.createEntityManagerFactory("CineUp").createEntityManager();
    private final Crud crud = new lmlCrud(em);
    private final ObservableList<Pelicula> datos = FXCollections.observableArrayList();

    @FXML
    public void initialize(){
        table_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        table_titulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        table_director.setCellValueFactory(new PropertyValueFactory<>("director"));
        table_anio.setCellValueFactory(new PropertyValueFactory<>("anio"));
        table_genero.setCellValueFactory(new PropertyValueFactory<>("genero"));
        tablaPelicula.setItems(datos);

        tablaPelicula.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) ->{
            if (newValue !=null){
                mostrarEnFormulario(newValue);
            }
        } );
        cargarTabla();
    }

    public void cargarTabla(){
        datos.setAll(crud.listarTodo());
    }

    private void mostrarEnFormulario(Pelicula pelicula){
        txt_id.setText(String.valueOf(pelicula.getId()));
        txt_titulo.setText(pelicula.getTitulo());
        txt_director.setText(pelicula.getDirector());
        txt_anio.setText(String.valueOf(pelicula.getAnio()));
        txt_genero.setText(pelicula.getGenero());
    }

    @FXML
    private void Agregar(){
        Pelicula pelicula = new Pelicula(txt_titulo.getText(), txt_director.getText(),
                Integer.parseInt(txt_anio.getText()), txt_genero.getText());
        crud.insertar(pelicula);
        cargarTabla();
        limpiarCampo();
    }

    @FXML
    private void Actualizar(){
        Pelicula pelicula = new Pelicula(Integer.parseInt(txt_id.getText()), txt_titulo.getText(),
                txt_director.getText(), Integer.parseInt(txt_anio.getText()), txt_genero.getText());
        crud.actualizar(pelicula);
        cargarTabla();
    }

    @FXML
    private void Buscar(){
        Pelicula pelicula = crud.buscar(Integer.parseInt(txt_id.getText()));
        if (pelicula != null){
            mostrarEnFormulario(pelicula);
        }
    }

    @FXML
    private void Eliminar(){
        crud.eliminar(Integer.parseInt(txt_id.getText()));
        cargarTabla();
    }
    private void limpiarCampo(){
        txt_id.clear();
        txt_titulo.clear();
        txt_director.clear();
        txt_anio.clear();
        txt_genero.clear();
    }
}
