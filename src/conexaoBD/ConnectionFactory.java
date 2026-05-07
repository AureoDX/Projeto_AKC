package conexaoBD;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConnectionFactory {

    private static final String DB_NAME = "akc.db";

    // 🔥 LOCK GLOBAL (usado no DAO, não aqui dentro da conexão)
    public static final Object DB_LOCK = new Object();

    private static volatile boolean dbCopiado = false;
    private static volatile boolean pragmasAplicados = false;

    // =========================
    // 🔥 PATH DA BASE
    // =========================
    private static String getDbPath() {

        String baseDir = System.getProperty("user.home")
                + File.separator + "AppData"
                + File.separator + "Roaming"
                + File.separator + "AKC"
                + File.separator + "data";

        return baseDir + File.separator + DB_NAME;
    }

    // =========================
    // 🔥 COPIAR DB (SÓ UMA VEZ)
    // =========================
    private static synchronized void copiarDBSeNaoExistir() {

        if (dbCopiado) return;

        try {
            String destinoDir = System.getProperty("user.home")
                    + File.separator + "AppData"
                    + File.separator + "Roaming"
                    + File.separator + "AKC"
                    + File.separator + "data";

            File pasta = new File(destinoDir);

            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            File dbDestino = new File(getDbPath());

            if (!dbDestino.exists()) {

                InputStream is = ConnectionFactory.class
                        .getResourceAsStream("/data/akc.db");

                if (is == null) {
                    throw new RuntimeException("❌ DB não encontrado dentro do JAR");
                }

                Files.copy(is, dbDestino.toPath(), StandardCopyOption.REPLACE_EXISTING);
                is.close();

                System.out.println("✔ DB copiado para AppData");
            }

            dbCopiado = true;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao copiar DB: " + e.getMessage(), e);
        }
    }

    // =========================
    // 🔥 CONEXÃO BLINDADA
    // =========================
   public static Connection getConnection() {

    copiarDBSeNaoExistir();

    try {
        Class.forName("org.sqlite.JDBC");

        Connection conn = DriverManager.getConnection(
                "jdbc:sqlite:" + getDbPath()
        );

        // 🔥 PRAGMAs aplicados apenas UMA vez
        synchronized (ConnectionFactory.class) {
            if (!pragmasAplicados) {

                try (Statement stmt = conn.createStatement()) {
                    stmt.execute("PRAGMA journal_mode = WAL;");
                    stmt.execute("PRAGMA synchronous = NORMAL;");
                    stmt.execute("PRAGMA busy_timeout = 8000;");
                }

                pragmasAplicados = true;
            }
        }

        return conn;

    } catch (ClassNotFoundException e) {
        throw new RuntimeException("Driver SQLite não encontrado!", e);
    } catch (SQLException e) {
        throw new RuntimeException("Erro na conexão SQLite: " + e.getMessage(), e);
    }
    }

    // =========================
    // 🔥 FECHAR SEGURAMENTE
    // =========================
    public static void closeConnection(Connection conn, Statement stmt, ResultSet rs) {

        try {
            if (rs != null) rs.close();
        } catch (SQLException ignored) {}

        try {
            if (stmt != null) stmt.close();
        } catch (SQLException ignored) {}

        try {
            if (conn != null) conn.close();
        } catch (SQLException ignored) {}
    }

    public static void closeConnection(Connection conn, Statement stmt) {

        try {
            if (stmt != null) stmt.close();
        } catch (SQLException ignored) {}

        try {
            if (conn != null) conn.close();
        } catch (SQLException ignored) {}
    }

    public static void closeConnection(Connection conn) {

        try {
            if (conn != null) conn.close();
        } catch (SQLException ignored) {}
    }
}