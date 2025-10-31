import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3307/evidenciaaa2";
        String user = "javauser";
        String pwd =  "ClaveJava123";
        try (Connection conn = DriverManager.getConnection(url, user, pwd)) {
            System.out.println("Conexión exitosa a MariaDB!");
            // Inserta ejemplo
            insertar(conn, "Carlos", "carlos@mail.com", "pass123");
            // Lista todos
            consultar(conn);
            // Actualiza email del id 1
            actualizar(conn, 1, "nuevo@email.com");
            // Elimina el id 1
            eliminar(conn, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void insertar(Connection conn, String nombre, String email, String pwd) throws SQLException {
        String sql = "INSERT INTO usuario (nombre, email, password) VALUES (?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, nombre);
            pst.setString(2, email);
            pst.setString(3, pwd);
            pst.executeUpdate();
            System.out.println("Insertado!");
        }
    }

    static void consultar(Connection conn) throws SQLException {
        String sql = "SELECT * FROM usuario";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " " + rs.getString("nombre") + " " + rs.getString("email"));
            }
        }
    }

    static void actualizar(Connection conn, int id, String nuevoEmail) throws SQLException {
        String sql = "UPDATE usuario SET email=? WHERE id=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, nuevoEmail);
            pst.setInt(2, id);
            pst.executeUpdate();
            System.out.println("Actualizado!");
        }
    }

    static void eliminar(Connection conn, int id) throws SQLException {
        String sql = "DELETE FROM usuario WHERE id=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Eliminado!");
        }
    }
}
