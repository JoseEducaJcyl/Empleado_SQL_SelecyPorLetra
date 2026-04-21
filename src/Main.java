// Importes necesarios para el programa
import java.sql.*;
import java.util.Scanner;

// Clase Main para la ejecucion del programa
public class Main {
    public static void main(String[] args) {
        // Creacion de un Scanner para pedir una letra al usuario
        Scanner sc = new Scanner(System.in);

        // Datos para conectarse a la base de datos
        String url = "jdbc:oracle:thin:@//localhost:1521/xe"; // Cambia según tu BD
        String usuario = "JAVA";
        String contraseña = "12345";

        // Try-catch con recursos para intentar conectarse
        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña);
             // Objeto Statement para ejecutar consultas SQL
             Statement stmt = conn.createStatement()){

            // Solicitar al usuario la letra para buscar empleados
            System.out.println("Ingrese la letra del empleado a buscar");
            String letra = sc.nextLine();

            // Consulta SQL que busca empleados cuyo nombre contenga la letra ingresada
            String sql = "SELECT ID, NOMBRE, SALARIO, DEPARTAMENTO_ID FROM EMPLEADO WHERE NOMBRE LIKE ('%"+letra+"%')";

            // Ejecutar la consulta y obtener los resultados
            ResultSet rs = stmt.executeQuery(sql);

            // Recorrer todos los registros encontrados y mostrarlos por pantalla
            while (rs.next()) {
                int id = rs.getInt("ID");
                String nombre = rs.getString("NOMBRE");
                int salario = rs.getInt("SALARIO");
                int departamento = rs.getInt("DEPARTAMENTO_ID");

                // Mostrar los datos del empleado
                System.out.println("ID: " + id);
                System.out.println("NOMBRE: " + nombre);
                System.out.println("SALARIO: " + salario);
                System.out.println("DEPARTAMENTO_ID: " + departamento);
            }

        } catch (SQLException e) {
            // Capturar y mostrar cualquier error de base de datos
            System.out.println("Error al mostrar la tabla: " + e.getMessage());
        }

        // Cerrar el Scanner para liberar recursos
        sc.close();
    }
}