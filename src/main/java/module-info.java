module com.epn.conexion.demonconexion {
    requires javafx.controls;
    requires javafx.fxml;
    requires mysql.connector.j;
    requires jbcrypt;

    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;

    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    opens com.epn.conexion.demonconexion to javafx.fxml;

    opens com.epn.conexion.modelo to org.hibernate.orm.core;

    exports com.epn.conexion.demonconexion;

    exports com.epn.conexion.modelo;

}