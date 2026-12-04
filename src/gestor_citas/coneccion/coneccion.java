package gestor_citas.coneccion;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
public class coneccion {
    private static String getEnv(String k, String def) {
        String v = System.getenv(k);
        return (v != null && !v.isEmpty()) ? v : def;
    }
    private static final String HOST = getEnv("DB_HOST", "localhost");
    private static final String DB = getEnv("DB_NAME", "gestor_citas");
    private static final String url = "jdbc:mysql://" + HOST + ":3306/" + DB + "?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    public static final String usu = getEnv("DB_USER", "root");
    public static final String pw = getEnv("DB_PASS", "root123");
    public static Connection run = null;
    public static final Connection iniciar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            run = DriverManager.getConnection(url, usu, pw);
            System.out.println("conectado correctamente a " + url + " con usuario " + usu);
        } catch (ClassNotFoundException e) {
            System.err.println("error en la coneccion....");
        }
        return run;
    }
    public static boolean cerrar() {
        try {
            if (run != null && !run.isClosed()) run.close();
            run = null;
            System.out.println("Conexión cerrada correctamente.");
            return true;
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
            return false;
        }
    }
}
