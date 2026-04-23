package data;
import java.io.*;
import java.nio.file.*;
import java.sql.*;

public class ConnectionFactory {

    private static String getDbPath() {
        String appDir = System.getenv("LOCALAPPDATA") + "\\AKC\\data";
        return appDir + "\\akc.db";
    }

    private static void copiarDBSeNaoExistir() {
        try {
            String destinoDir = System.getenv("LOCALAPPDATA") + "\\AKC\\data";
            File pasta = new File(destinoDir);

            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            File dbDestino = new File(getDbPath());

            // 🔥 se ainda não existe, copia do jar/projeto
            if (!dbDestino.exists()) {

                InputStream is = ConnectionFactory.class.getResourceAsStream("/data/akc.db");

                if (is == null) {
                    throw new RuntimeException("DB não encontrado dentro do projeto!");
                }

                Files.copy(is, dbDestino.toPath(), StandardCopyOption.REPLACE_EXISTING);

                is.close();
            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao copiar DB: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() {
        try {
            Class.forName("org.sqlite.JDBC");

            copiarDBSeNaoExistir();

            return DriverManager.getConnection("jdbc:sqlite:" + getDbPath());

        } catch (Exception e) {
            throw new RuntimeException("Erro na conexão: " + e.getMessage(), e);
        }
    }
}