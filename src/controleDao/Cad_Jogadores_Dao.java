package controleDao;

import conexaoBD.ConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Cad_Jogadores_Bean;

public class Cad_Jogadores_Dao {

    // 🔒 LOCK GLOBAL (evita SQLITE_BUSY)
    private static final Object DB_LOCK = ConnectionFactory.DB_LOCK;

    // =========================
    // 🔥 SALVAR
    // =========================
    public Cad_Jogadores_Bean Salvar(Cad_Jogadores_Bean cad) throws SQLException {

        String sql = "INSERT INTO tbl_cad_jogadores " +
                "(epoca, nomecompleto, apelido, data_de_nasc, altura, morada, provincia, contacto, escalao, licenca, contrato, bi, foto, data_registo) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?, date('now'))";

        synchronized (DB_LOCK) {

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, cad.getEpoca());
                stmt.setString(2, cad.getNomecompleto());
                stmt.setString(3, cad.getApelido());
                stmt.setString(4, cad.getData_de_nasc());
                stmt.setString(5, cad.getAltura());
                stmt.setString(6, cad.getMorada());
                stmt.setString(7, cad.getProvíncia());
                stmt.setString(8, cad.getContacto());
                stmt.setString(9, cad.getEscalão());
                stmt.setBytes(10, cad.getLicença());
                stmt.setBytes(11, cad.getContrato());
                stmt.setBytes(12, cad.getBi());
                stmt.setBytes(13, cad.getFoto());

                stmt.executeUpdate();
            }
        }

        return cad;
    }

    // =========================
    // 🔥 LISTAR
    // =========================
    public List<Cad_Jogadores_Bean> Cadastro() {

        List<Cad_Jogadores_Bean> lista = new ArrayList<>();

        String sql = "SELECT * FROM tbl_cad_jogadores ORDER BY epoca, id ASC";

        synchronized (DB_LOCK) {

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Cad_Jogadores_Bean j = new Cad_Jogadores_Bean();

                    j.setId(rs.getInt("id"));
                    j.setEpoca(rs.getString("epoca"));
                    j.setNomecompleto(rs.getString("nomecompleto"));
                    j.setApelido(rs.getString("apelido"));
                    j.setData_de_nasc(rs.getString("data_de_nasc"));
                    j.setAltura(rs.getString("altura"));
                    j.setMorada(rs.getString("morada"));
                    j.setProvíncia(rs.getString("provincia"));
                    j.setContacto(rs.getString("contacto"));
                    j.setEscalão(rs.getString("escalao"));
                    j.setLicença(rs.getBytes("licenca"));
                    j.setContrato(rs.getBytes("contrato"));
                    j.setBi(rs.getBytes("bi"));
                    j.setFoto(rs.getBytes("foto"));
                    j.setData_registo(rs.getString("data_registo"));

                    lista.add(j);
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null,
                        "Erro ao listar jogadores: " + ex.getMessage());
            }
        }

        return lista;
    }

    // =========================
    // 🔥 BUSCAR GERAL
    // =========================
    public List<Cad_Jogadores_Bean> buscar(String pesquisa) throws SQLException {

        List<Cad_Jogadores_Bean> lista = new ArrayList<>();

        String sql =
                "SELECT * FROM tbl_cad_jogadores " +
                "WHERE (nomecompleto || ' ' || escalao || ' ' || epoca) LIKE ? COLLATE NOCASE";

        synchronized (DB_LOCK) {

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, "%" + pesquisa + "%");

                try (ResultSet rs = stmt.executeQuery()) {

                    while (rs.next()) {

                        Cad_Jogadores_Bean f = new Cad_Jogadores_Bean();

                        f.setId(rs.getInt("id"));
                        f.setEpoca(rs.getString("epoca"));
                        f.setNomecompleto(rs.getString("nomecompleto"));
                        f.setApelido(rs.getString("apelido"));
                        f.setData_de_nasc(rs.getString("data_de_nasc"));
                        f.setAltura(rs.getString("altura"));
                        f.setMorada(rs.getString("morada"));
                        f.setProvíncia(rs.getString("provincia"));
                        f.setContacto(rs.getString("contacto"));
                        f.setEscalão(rs.getString("escalao"));
                        f.setBi(rs.getBytes("bi"));
                        f.setLicença(rs.getBytes("licenca"));
                        f.setContrato(rs.getBytes("contrato"));
                        f.setFoto(rs.getBytes("foto"));
                        f.setData_registo(rs.getString("data_registo"));

                        lista.add(f);
                    }
                }

            }
        }

        return lista;
    }

    // =========================
    // 🔥 DELETE
    // =========================
    public void delete(Cad_Jogadores_Bean cad) throws SQLException {

        String sql = "DELETE FROM tbl_cad_jogadores WHERE nomecompleto = ?";

        synchronized (DB_LOCK) {

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, cad.getNomecompleto());
                stmt.executeUpdate();
            }
        }
    }

    // =========================
    // 🔥 ATUALIZAR FOTO
    // =========================
    public Cad_Jogadores_Bean Atualizar(Cad_Jogadores_Bean at) throws SQLException {

        String sql = "UPDATE tbl_cad_jogadores SET foto = ? WHERE id = ?";

        synchronized (DB_LOCK) {

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 Statement pragma = conn.createStatement()) {

                pragma.execute("PRAGMA busy_timeout = 5000;");

                stmt.setBytes(1, at.getFoto());
                stmt.setInt(2, at.getId());

                stmt.executeUpdate();
            }
        }

        return at;
    }

    // =========================
    // 🔥 ATUALIZAR DADOS
    // =========================
    public Cad_Jogadores_Bean AtualizarJogadores(Cad_Jogadores_Bean at) throws SQLException {

        String sql = "UPDATE tbl_cad_jogadores SET " +
                "nomecompleto=?, apelido=?, data_de_nasc=?, altura=?, morada=?, provincia=?, contacto=?, escalao=? " +
                "WHERE id=?";

        synchronized (DB_LOCK) {

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, at.getNomecompleto());
                stmt.setString(2, at.getApelido());
                stmt.setString(3, at.getData_de_nasc());
                stmt.setString(4, at.getAltura());
                stmt.setString(5, at.getMorada());
                stmt.setString(6, at.getProvíncia());
                stmt.setString(7, at.getContacto());
                stmt.setString(8, at.getEscalão());
                stmt.setInt(9, at.getId());

                stmt.executeUpdate();
            }
        }

        return at;
    }
}