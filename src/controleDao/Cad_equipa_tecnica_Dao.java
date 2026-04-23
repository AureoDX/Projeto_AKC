package controleDao;

import conexaoBD.ConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Cad_equipa_tecnica_Bean;

public class Cad_equipa_tecnica_Dao {

    // =========================
    // SALVAR
    // =========================
    public Cad_equipa_tecnica_Bean Salvar(Cad_equipa_tecnica_Bean Cad) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = null;

        try {
            stmt = conn.prepareStatement(
                "INSERT INTO tbl_cad_equipa_tecnica " +
                "(epoca, jornada, nomecompleto, apelido, data_de_nasc, morada, provincia, contacto, escalao, funcao, amarelo, vermelho, bi, contrato, foto, data_registo) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, datetime('now'))"
            );

            stmt.setString(1, Cad.getEpoca());
            stmt.setString(2, Cad.getJornadas());
            stmt.setString(3, Cad.getNomecompleto());
            stmt.setString(4, Cad.getApelido());
            stmt.setString(5, Cad.getData_de_nasc());
            stmt.setString(6, Cad.getMorada());
            stmt.setString(7, Cad.getProvíncia());
            stmt.setString(8, Cad.getContacto());
            stmt.setString(9, Cad.getEscalão());
            stmt.setString(10, Cad.getFunção());
            stmt.setInt(11, Cad.getAmarelo());
            stmt.setInt(12, Cad.getVermelho());
            stmt.setBytes(13, Cad.getBi());
            stmt.setBytes(14, Cad.getContrato());
            stmt.setBytes(15, Cad.getFoto());

            stmt.executeUpdate();

        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }

        return Cad;
    }

    // =========================
    // LISTAR
    // =========================
    public List<Cad_equipa_tecnica_Bean> Cadastro() throws SQLException {

        List<Cad_equipa_tecnica_Bean> lista = new ArrayList<>();

        Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = conn.prepareStatement("SELECT * FROM tbl_cad_equipa_tecnica ORDER BY id DESC");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Cad_equipa_tecnica_Bean c = new Cad_equipa_tecnica_Bean();

                c.setId(rs.getInt("id"));
                c.setEpoca(rs.getString("epoca"));
                c.setJornadas(rs.getString("jornada"));
                c.setNomecompleto(rs.getString("nomecompleto"));
                c.setApelido(rs.getString("apelido"));
                c.setData_de_nasc(rs.getString("data_de_nasc"));
                c.setMorada(rs.getString("morada"));
                c.setProvíncia(rs.getString("provincia"));
                c.setContacto(rs.getString("contacto"));
                c.setEscalão(rs.getString("escalao"));
                c.setFunção(rs.getString("funcao"));
                c.setAmarelo(rs.getInt("amarelo"));
                c.setVermelho(rs.getInt("vermelho"));
                c.setBi(rs.getBytes("bi"));
                c.setContrato(rs.getBytes("contrato"));
                c.setFoto(rs.getBytes("foto"));
                c.setData_registo(rs.getString("data_registo"));

                lista.add(c);
            }

        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }

        return lista;
    }
    //Comando de Listar dados em Cad_equipa_tecnica para Tabela: 
    
    public List<Cad_equipa_tecnica_Bean> buscar(String pesquisa) {

    List<Cad_equipa_tecnica_Bean> lista = new ArrayList<>();

    String sql = "SELECT * FROM tbl_cad_equipa_tecnica " +
                 "WHERE nomecompleto || ' ' || escalao || ' ' || jornada || ' ' || epoca LIKE ?";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, "%" + pesquisa + "%");

        ResultSet rst = stmt.executeQuery();

        while (rst.next()) {

            Cad_equipa_tecnica_Bean f = new Cad_equipa_tecnica_Bean();

            f.setId(rst.getInt("id"));
            f.setEpoca(rst.getString("epoca"));
            f.setJornadas(rst.getString("jornada"));
            f.setNomecompleto(rst.getString("nomecompleto"));
            f.setApelido(rst.getString("apelido"));
            f.setData_de_nasc(rst.getString("data_de_nasc"));
            f.setMorada(rst.getString("morada"));
            f.setProvíncia(rst.getString("provincia"));
            f.setContacto(rst.getString("contacto"));
            f.setEscalão(rst.getString("escalao"));
            f.setFunção(rst.getString("funcao"));
            f.setAmarelo(rst.getInt("amarelo"));
            f.setVermelho(rst.getInt("vermelho"));
            f.setBi(rst.getBytes("bi"));
            f.setContrato(rst.getBytes("contrato"));
            f.setFoto(rst.getBytes("foto"));
            f.setData_registo(rst.getString("data_registo"));

            lista.add(f);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao buscar: " + ex.getMessage());
    }

    return lista;
    }

    // =========================
    // DELETE
    // =========================
    public void delete(Cad_equipa_tecnica_Bean Cad) {

    String sql = "DELETE FROM tbl_cad_equipa_tecnica WHERE nomecompleto = ?";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, Cad.getNomecompleto());
        stmt.executeUpdate();

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao excluir: " + ex.getMessage());
    }
}

    // =========================
    // UPDATE FOTO
    // =========================
   public Cad_equipa_tecnica_Bean Atualizar(Cad_equipa_tecnica_Bean at) {

    String sql = "UPDATE tbl_cad_equipa_tecnica SET foto = ? WHERE id = ?";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setBytes(1, at.getFoto());
        stmt.setInt(2, at.getId());

        stmt.executeUpdate();

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao atualizar foto: " + ex.getMessage());
    }

    return at;
}

    // =========================
    // UPDATE DADOS
    // =========================
   public Cad_equipa_tecnica_Bean AtualizarEquipa_Tecnica(Cad_equipa_tecnica_Bean at) {

    String sql = "UPDATE tbl_cad_equipa_tecnica SET " +
                 "nomecompleto = ?, apelido = ?, data_de_nasc = ?, morada = ?, provincia = ?, contacto = ?, funcao = ?, bi = ? " +
                 "WHERE id = ?";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, at.getNomecompleto());
        stmt.setString(2, at.getApelido());
        stmt.setString(3, at.getData_de_nasc());
        stmt.setString(4, at.getMorada());
        stmt.setString(5, at.getProvíncia());
        stmt.setString(6, at.getContacto());
        stmt.setString(7, at.getFunção());
        stmt.setBytes(8, at.getBi());
        stmt.setInt(9, at.getId());

        stmt.executeUpdate();

        JOptionPane.showMessageDialog(null, "Dados atualizados com sucesso!");

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao atualizar: " + ex.getMessage());
    }

    return at;
    }
}