 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

/**
 *
 * @author migue
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

 
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/";
    private static final String BD  = "bdinegi2020"; 
    private static final String USER = "PROFESORA";
    private static final String PASSWORD = "23111978ma$";

    private static Connection connection = null;

    
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver"); 

                connection = DriverManager.getConnection(
                        URL + BD,
                        USER,
                        PASSWORD
                );

                System.out.println(" Conexión exitosa con MySQL (usuario PROFESORA)");
            }

        } catch (ClassNotFoundException e) {
            System.out.println(" Error: No se encontró el driver JDBC");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Error de conexión a MySQL");
            e.printStackTrace();
        }

        return connection;
    }

          
    public static void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println(" Conexión cerrada.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

