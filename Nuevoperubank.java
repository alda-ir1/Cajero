/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package pe.nuevoperubank;

import java.sql.Connection;
import java.sql.ResultSet;

/**
 *
 * @author aldair clase
 */
public class Nuevoperubank {

    public static void main(String[] args) {
        //frmCajero frmcajero = new frmCajero();
        //frmcajero.setVisible(true);
        //System.out.println("Hello World!");
        ConexionDB conectardb = new ConexionDB();
        Connection conn = conectardb.conectar();
        if (conn != null) {
            ResultSet resultado = conectardb.ejecutarConsulta("SELECT * FROM persona;");
            try {
                while (resultado.next()) {
                    System.out.println("id: " + resultado.getString("id"));
                    System.out.println("nombres: " + resultado.getString("nombres"));
                    System.out.println("apellidos: " + resultado.getString("apellidos"));
                    System.out.println("saldo: " + resultado.getString("saldo"));
                    System.out.println("cuenta: " + resultado.getString("cuenta"));
                    System.out.println("C.C.I: " + resultado.getString("cci"));
                    System.out.println("D.N.I: " + resultado.getString("dni"));
                    System.out.println("C.E: " + resultado.getString("ce"));
                    System.out.println("Contraseña: " + resultado.getString("password"));
                }
            } catch (Exception e) {
                System.out.println("ERROR:problemas al cerrar la conexion" + e.getMessage());
            } finally {
                System.out.println("Cerramos la conexion");
            }
        }
        boolean actualizacion = conectardb.ejecutarConsultaRaw("UPDATE persona SET saldo = saldo - 500 WHERE id = 1");
        if (actualizacion) {
            System.out.println("Se actualizo el nuevo saldo.");
        } else {
            System.out.println("No se puedo actualizar el nuevo saldo.");
        }
        conectardb.desconectar();
    }
}
