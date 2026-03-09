/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HUAWEI
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author HUAWEI
 */
public class ConexionBD {

  
   

    public static String url = "jdbc:mysql://localhost:3306/prueba4?serverTimezone=America/New_York";// URL de la base de datos
    public static String user = "root"; // Usuario de la base de datos

    public static String password = "makimaM00"; // Contraseña de la base de datos

    public static String clase = "com.mysql.cj.jdbc.Driver";

    public static Connection conectar() {
        Connection conexion = null;

        try {
            Class.forName(clase);
            conexion = (Connection) DriverManager.getConnection(url, user, password);
            System.out.println("Conexion exitosa");
        } catch (Exception e) {
            System.out.println(e);
        }
        return conexion;
    }

    public boolean existeAsesor(String nombreAsesor) {
        boolean existe = false;

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT COUNT(*) FROM Asesores WHERE nombre = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, nombreAsesor);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        existe = resultSet.getInt(1) > 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return existe;
    }

    public boolean existeVenta(String idVenta) {
        boolean existe = false;

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT COUNT(*) FROM Ventas WHERE idVenta = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, idVenta);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        existe = resultSet.getInt(1) > 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return existe;
    }

    public boolean eliminarVenta(String idVenta) {
        Connection connection = null;
        PreparedStatement stm = null;
        boolean resultado = false;

        try {
            // Establecer conexión
            connection = DriverManager.getConnection(url, user, password);

            // Iniciar una transacción
            connection.setAutoCommit(false);

            // Primero, eliminar los registros en DetalleVentas
            String queryDetalle = "DELETE FROM DetalleVentas WHERE idVenta = ?";
            stm = connection.prepareStatement(queryDetalle);
            stm.setString(1, idVenta);
            stm.executeUpdate();

            // Luego, eliminar el registro en Ventas
            String queryVentas = "DELETE FROM Ventas WHERE idVenta = ?";
            stm = connection.prepareStatement(queryVentas);
            stm.setString(1, idVenta);
            stm.executeUpdate();

            // Confirmar la transacción
            connection.commit();
            resultado = true;
        } catch (SQLException e) {
            // En caso de error, hacer rollback
            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            resultado = false;
        } finally {
            // Cerrar recursos
            if (stm != null) {
                try {
                    stm.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return resultado;
    }

    public boolean cambiarAsesorEnVenta(String idVenta, int nuevoIdAsesor) {
        Connection connection = null;
        PreparedStatement stm = null;
        boolean resultado = false;

        try {
            // Establecer conexión
            connection = DriverManager.getConnection(url, user, password);

            // Verificar si el asesor existe
            String queryVerificarAsesor = "SELECT COUNT(*) FROM Asesores WHERE idAsesor = ?";
            stm = connection.prepareStatement(queryVerificarAsesor);
            stm.setInt(1, nuevoIdAsesor);
            ResultSet rs = stm.executeQuery();
            if (rs.next() && rs.getInt(1) == 0) {
                // El asesor no existe
                System.out.println("El asesor no existe.");
                return false;
            }

            // Cambiar el asesor en la tabla Ventas
            String queryActualizar = "UPDATE Ventas SET idAsesor = ? WHERE idVenta = ?";
            stm = connection.prepareStatement(queryActualizar);
            stm.setInt(1, nuevoIdAsesor);
            stm.setString(2, idVenta);
            int filasAfectadas = stm.executeUpdate();

            if (filasAfectadas > 0) {
                resultado = true;
            } else {
                System.out.println("No se encontró la venta con el ID proporcionado.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            resultado = false;
        } finally {
            // Cerrar recursos
            if (stm != null) {
                try {
                    stm.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return resultado;
    }

    public boolean cambiarCampanaEnVenta(String idVenta, int numeroCampana) {
        Connection connection = null;
        PreparedStatement stm = null;
        boolean resultado = false;

        try {
            // Establecer conexión
            connection = DriverManager.getConnection(url, user, password);

            // Verificar si la camapaña existe
            String queryVerificarAsesor = "SELECT COUNT(*) FROM Camapaña WHERE numCampaña = ?";
            stm = connection.prepareStatement(queryVerificarAsesor);
            stm.setInt(1, numeroCampana);
            ResultSet rs = stm.executeQuery();
            if (rs.next() && rs.getInt(1) == 0) {
                // La camapaña  no existe
                System.out.println("La campaña no existe.");
                return false;
            }

            // Cambiar la camapaña en la tabla Ventas
            String queryActualizar = "UPDATE Ventas SET numCamapaña = ? WHERE idVenta = ?";
            stm = connection.prepareStatement(queryActualizar);
            stm.setInt(1, numeroCampana);
            stm.setString(2, idVenta);
            int filasAfectadas = stm.executeUpdate();

            if (filasAfectadas > 0) {
                resultado = true;
            } else {
                System.out.println("No se encontró la venta con el ID proporcionado.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            resultado = false;
        } finally {
            // Cerrar recursos
            if (stm != null) {
                try {
                    stm.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return resultado;
    }

    public boolean cambiarFechaVenta(String idVenta, String año, String mes, String dia) {
        Connection connection = null;
        PreparedStatement stm = null;
        boolean resultado = false;

        try {
            // Construir la fecha como una cadena
            String fechaVenta = año + "-" + mes + "-" + dia;

            // Establecer conexión
            connection = DriverManager.getConnection(url, user, password);

            // Cambiar la fecha en la tabla Ventas
            String queryActualizar = "UPDATE Ventas SET FechaVenta = ? WHERE idVenta = ?";
            stm = connection.prepareStatement(queryActualizar);
            stm.setString(1, fechaVenta); // Usar la fecha como cadena
            stm.setString(2, idVenta);
            int filasAfectadas = stm.executeUpdate();

            if (filasAfectadas > 0) {
                resultado = true;
            } else {
                System.out.println("No se encontró la venta con el ID proporcionado.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            resultado = false;
        } finally {
            // Cerrar recursos
            if (stm != null) {
                try {
                    stm.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return resultado;
    }
    
        public Connection getConnection() {
        Connection conn = null;
        try {
            // Registrar el driver de JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establecer la conexión
            conn = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            System.out.println("Error al registrar el driver de MySQL: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        }
        return conn;
    }
        
    

}
