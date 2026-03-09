
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.ZoneId;

public class Config {

    Connection conexion;
    Statement transaccion;
    ResultSet cursor;
        String bd="Yves";
        String url="jdbc:mysql//localhost:3306/";
        String user="root";
        String password="19400606";
        String driver="com.mysql.cj.jdbc.Driver";
        
    public Connection conectar() {
        try {
            Class.forName(driver);
            conexion=DriverManager.getConnection(url+bd,user,password);
        } catch (SQLException ex) {
            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
        }
        catch (ClassNotFoundException ex) {
            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
  


    public static void main(String[] args) {
        Config cn=new Config();
        cn.conectar();
    }
}
    

//    public boolean insertarAsesor(Asesor a) {
//
//        String SQL_InsertarAsesor = "INSERT INTO Asesor (IdAsesor, NombreAsesor) VALUES (?, ?)";
//
//        try (Connection connection = ConnectDB();
//                PreparedStatement preparedStatement = connection.prepareStatement(SQL_InsertarAsesor)) {
//
//            preparedStatement.setInt(1, a.idAsesor);
//            preparedStatement.setString(2, a.nombreAsesor);
//
//            preparedStatement.executeUpdate();
//            System.out.println("Asesor insertado correctamente.");
//            return true;
//
//        } catch (SQLException e) {
//            System.err.println("Error al insertar asesor: " + e.getMessage());
//            return false;
//        }
//    }
//
//    public ArrayList<Asesor> obtenerPorId(int id) {
//        ArrayList<Asesor> datos = new ArrayList<>();
//        String SQL_Select = "SELECT * FROM Asesor WHERE idAsesor = ?";
//
//        try {
//            try (PreparedStatement pstmt = conexion.prepareStatement(SQL_Select)) {
//                pstmt.setInt(1, id);
//
//                try (ResultSet cursor = pstmt.executeQuery()) {
//                    while (cursor.next()) {
//                        Asesor asesor = new Asesor(
//                                cursor.getInt("idAsesor"),
//                                cursor.getString("nombreAsesor")
//                        );
//                        datos.add(asesor);
//                    }
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();  // Manejar la excepción apropiadamente (registro, lanzamiento, etc.)
//        }
//        return datos;
//    }
//
//    public ArrayList<Asesor> TablaAsesores() {
//        ArrayList<Asesor> datos = new ArrayList<>();
//        String SQL_Select = "SELECT * FROM Asesor";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            if (cursor.next()) {
//                do {
//                    Asesor a = new Asesor(
//                            cursor.getInt(1),
//                            cursor.getString(2)
//                    );
//                    datos.add(a);
//                } while (cursor.next());
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return datos;
//    }
////////////////////////////////////////////////////////////////////////////////////
//    // Sobre venta o compra ->
//
//    public ArrayList<Compras> TablaVentas() {
//        ArrayList<Compras> datos = new ArrayList<>();
//        String SQL_Select = "Select *from Compras";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            if (cursor.next()) {
//                do {
//                    Compras c = new Compras(
//                            cursor.getInt(1),
//                            cursor.getInt(2),
//                            cursor.getInt(3),
//                            cursor.getInt(4),
//                            cursor.getInt(5),
//                            cursor.getDouble(6),
//                            cursor.getDouble(7),
//                            cursor.getTimestamp(8)
//                    );
//                    datos.add(c);
//                } while (cursor.next());
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return datos;
//    }
//
//    public ArrayList<Compras> TablaVentasPorId(int id) {
//        ArrayList<Compras> datos = new ArrayList<>();
//        String SQL_Select = "SELECT * FROM Compras WHERE IdCompra = ?";
//        try (PreparedStatement pstmt = conexion.prepareStatement(SQL_Select)) {
//            pstmt.setInt(1, id);
//            try (ResultSet cursor = pstmt.executeQuery()) {
//                while (cursor.next()) {
//                    String fechaStr = cursor.getString("FechaCompra");
//                    Date fecha = null;
//                    try {
//                        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd"); // Asegúrate de usar el formato correcto
//                        fecha = format.parse(fechaStr);
//                    } catch (ParseException e) {
//                        e.printStackTrace();
//                        // Manejar la excepción adecuadamente
//                    }
//                    Timestamp timestamp = (fecha != null) ? new Timestamp(fecha.getTime()) : null;
//
//                    Compras compra = new Compras(
//                            cursor.getInt("IdCompra"),
//                            cursor.getInt("No.Campaña"),
//                            cursor.getInt("IdAsesor"),
//                            cursor.getInt("CodigoProducto"),
//                            cursor.getInt("Cantidad"),
//                            cursor.getDouble("PrecioUnitario"),
//                            cursor.getDouble("Total"),
//                            timestamp // Usa el objeto Timestamp aquí
//                    );
//                    datos.add(compra);
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return datos;
//    }
//
//    public ArrayList<Compras> GeneraTablaVentas() {
//        ArrayList<Compras> datos = new ArrayList<>();
//        String SQL_Select = "SELECT * FROM Compras ;";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            if (cursor.next()) {
//                do {
//                    Compras c = new Compras(
//                            cursor.getInt(1),
//                            cursor.getInt(2),
//                            cursor.getInt(3),
//                            cursor.getInt(4),
//                            cursor.getInt(5),
//                            cursor.getDouble(6),
//                            cursor.getDouble(7),
//                            cursor.getTimestamp(8)
//                    );
//                    datos.add(c);
//                } while (cursor.next());
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return datos;
//    }
//
//    public ArrayList<String[]> obtenerHistorialAsesor(int idAsesor) {
//        ArrayList<String[]> historial = new ArrayList<>();
//        String SQL = "SELECT c.`No.Campaña`,p.Nombre AS NombreProducto,p.descripcion,c.Cantidad,c.PrecioUnitario,c.Total,c.FechaCompra FROM Compras c JOIN Productos p ON c.CodigoProducto = p.Codigo WHERE c.IdAsesor = ?;";  // Reemplaza con tu consulta SQL
//        try (PreparedStatement pstmt = conexion.prepareStatement(SQL)) {
//            pstmt.setInt(1, idAsesor);
//            try (ResultSet rs = pstmt.executeQuery()) {
//                while (rs.next()) {
//                    String[] fila = {
//                        rs.getString("No.Campaña"),
//                        rs.getString("NombreProducto"),
//                        rs.getString("Descripcion"),
//                        rs.getString("Cantidad"),
//                        rs.getString("PrecioUnitario"),
//                        rs.getString("Total"),
//                        rs.getString("FechaCompra")
//                    };
//                    historial.add(fila);
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return historial;
//    }
//
///////////////////////////////////////////////////////////////////////////////////////////////
//    public ArrayList<Compras> GananciaPorCampaña() {
//        ArrayList<Compras> datos = new ArrayList<>();
//        String SQL_Select = "SELECT `No.Campaña`, `TotalGeneral` FROM VistaTotalCampañas;";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            if (cursor.next()) {
//                do {
//                    Compras c = new Compras(
//                            cursor.getInt(1),
//                            cursor.getDouble(2)
//                    );
//                    datos.add(c);
//                } while (cursor.next());
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, "Error al obtener datos", ex);
//        }
//        return datos;
//    }
//
//    public ArrayList<Productos> TablaProductos() {
//        ArrayList<Productos> datos = new ArrayList<>();
//        String SQL_Select = "Select *from Productos";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            if (cursor.next()) {
//                do {
//                    Productos p = new Productos(
//                            cursor.getInt(1),
//                            cursor.getString(2),
//                            cursor.getString(3),
//                            cursor.getDouble(4),
//                            cursor.getInt(5)
//                    );
//                    datos.add(p);
//                } while (cursor.next());
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return datos;
//    }
//
//    public ArrayList<Productos> idProductos() {
//        ArrayList<Productos> datos = new ArrayList<>();
//        String SQL_Select = "Select Codigo from Productos";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            while (cursor.next()) {
//                int idProducto = cursor.getInt(1);
//                Productos p = new Productos(idProducto); // Crear un objeto Producto solo con el ID
//                datos.add(p);
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return datos;
//    }
//
//    public boolean insertarCompras(Compras c) {
//        // Crear la sentencia SQL de inserción
//        String sql = "INSERT INTO Compras (`No.Campaña`,IdAsesor, CodigoProducto, Cantidad, PrecioUnitario, FechaCompra)VALUES (?, ?, ?, ?, ?,  CURRENT_DATE)";
//        try (Connection connection = ConnectDB();
//                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
//            preparedStatement.setInt(1, c.NoCampaña);
//            preparedStatement.setInt(2, c.IdAsesor);
//            preparedStatement.setInt(3, c.CodigoProducto);
//            preparedStatement.setInt(4, c.Cantidad);
//            preparedStatement.executeUpdate();
//            System.out.println("Asesor insertado correctamente.");
//            return true;
//        } catch (SQLException e) {
//            System.err.println("Error al insertar asesor: " + e.getMessage());
//            return false;
//        }
//    }
////////////////////////////////////////////////////////////////////////////////////
//    //Campaña
//
//    public ArrayList<Campañas> idCampaña() {
//        ArrayList<Campañas> datos = new ArrayList<>();
//        String SQL_Select = "Select `No.CampañaC` from Campañas";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            while (cursor.next()) {
//                int idCampaña = cursor.getInt(1);
//                Campañas c = new Campañas(idCampaña); // Crear un objeto Camapañas solo con el ID
//                datos.add(c);
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return datos;
//    }
//
//    public ArrayList<VentasPorCampaña> ventasPorCampaña() {
//        ArrayList<VentasPorCampaña> datos = new ArrayList<>();
//        String SQL_Select = "Select *from VentasPorCampaña";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            if (cursor.next()) {
//                do {
//                    VentasPorCampaña p = new VentasPorCampaña(
//                            cursor.getInt(1),
//                            cursor.getDouble(2)
//                    );
//                    datos.add(p);
//                } while (cursor.next());
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//
//        return datos;
//    }
//
//    public ArrayList<Campañas> consultaCampaña(int numeroCampañaVisible, int anio) {
//        ArrayList<Campañas> datos = new ArrayList<>();
//        String SQL_Select = "SELECT * FROM Campañas WHERE NumeroCampañaVisible = ? AND strftime('%Y', FechaCampaña) = ?";
//        ResultSet cursor = null;
//
//        try (PreparedStatement pstmt = conexion.prepareStatement(SQL_Select)) {
//            pstmt.setInt(1, numeroCampañaVisible);
//            pstmt.setString(2, String.valueOf(anio));
//
//            cursor = pstmt.executeQuery();
//            while (cursor.next()) {
//                Campañas c = new Campañas(
//                        cursor.getInt("No.CampañaC"),
//                        cursor.getInt("codigoProducto"),
//                        cursor.getTimestamp("FechaCampaña"),
//                        cursor.getInt("numeroCampañaVisible"),
//                        cursor.getTimestamp("FechaCampañaF")
//                );
//                datos.add(c);
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//        } finally {
//            if (cursor != null) {
//                try {
//                    cursor.close();
//                } catch (SQLException ex) {
//                    Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//                }
//            }
//        }
//        return datos;
//    }
//    ///////////////////////////////////////////////////////////////////////////////
//
//    public ArrayList<Asesor> idAsesor() {
//        ArrayList<Asesor> datos = new ArrayList<>();
//        String SQL_Select = "Select `IdAsesor` from Asesor";
//        try {
//            cursor = transaccion.executeQuery(SQL_Select);
//            while (cursor.next()) {
//                int idAsesor = cursor.getInt(1);
//                Asesor a = new Asesor(idAsesor); // Crear un objeto Camapañas solo con el ID
//                datos.add(a);
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return datos;
//    }
//
//    ////////////////////////////////////////////////////////////////////////////////
//    //Scripts para la funcionalidad de autoIncremento y insercion de datos en la tabla campañas
//    public int obtenerMaximoNoCampaña() {
//        int maximoNoCampaña = 0;
//        String SQL = "SELECT MAX(`No.CampañaC`) FROM Campañas;";
//        try (Statement stmt = conexion.createStatement();
//                ResultSet rs = stmt.executeQuery(SQL)) {
//            if (rs.next()) {
//                maximoNoCampaña = rs.getInt(1); // Obtiene el máximo valor actual
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return maximoNoCampaña;
//    }
//
//    public void insertarNuevaCampaña(int numeroCampañaVisible, int anio, int mes, int dia) {
//        int nuevoNoCampaña = obtenerMaximoNoCampaña() + 1;
//        LocalDate fechaLocal = LocalDate.of(anio, mes, dia);
//        java.sql.Date fechaSql = java.sql.Date.valueOf(fechaLocal);
//
//        String SQL = "INSERT INTO Campañas (`No.CampañaC`,FechaCampaña,NumeroCampañaVisible ) VALUES (?, ?, ?);";
//        try (PreparedStatement pstmt = conexion.prepareStatement(SQL)) {
//            pstmt.setInt(1, nuevoNoCampaña);
//            pstmt.setDate(2, fechaSql);
//            pstmt.setInt(3, numeroCampañaVisible);
//
//            pstmt.executeUpdate();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
   

