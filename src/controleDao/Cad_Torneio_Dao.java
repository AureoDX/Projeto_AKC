package controleDao;

import conexaoBD.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Cad_Torneio_Bean;

public class Cad_Torneio_Dao {
   
     // =========================
    // 🔥 SALVAR
    // =========================
    public Cad_Torneio_Bean Salvar(Cad_Torneio_Bean Cad) {

        String sql =
            "INSERT INTO tbl_cad_torneio (" +
            "nome_torneio, epoca, jornada, nomecompleto, pe_dominante, posicao, num_camisa, jogos, tempo, golos, " +
            "passe_certo, passe_errado, perdas, fora_de_jogo, duelos_ganhos, duelos_perdidos, " +
            "falta_cometida, falta_sofrida, remates_certos, remates_errados, opt, cruz_certos, " +
            "cruz_errados, livres_certos, livres_errados, cantos_certos, cantos_errados, assis, " +
            "amarelo, vermelho, escalao, licenca, foto, convocado, data_registo) " +
            "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, datetime('now'))";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, Cad.getNome_torneio());
            stmt.setString(2, Cad.getEpoca());
            stmt.setString(3, Cad.getJornadas());
            stmt.setString(4, Cad.getNomecompleto());
            stmt.setString(5, Cad.getPé_dominante());
            stmt.setString(6, Cad.getPosição());
            stmt.setInt(7, Cad.getNº_camisa());
            stmt.setInt(8, Cad.getJogos());
            stmt.setString(9, Cad.getTempo());
            stmt.setInt(10, Cad.getGolo());
            stmt.setInt(11, Cad.getPasse_certo());
            stmt.setInt(12, Cad.getPasse_errado());
            stmt.setInt(13, Cad.getPerdas());
            stmt.setInt(14, Cad.getFora_de_jogo());
            stmt.setInt(15, Cad.getDuelos_ganhos());
            stmt.setInt(16, Cad.getDuelos_perdidos());
            stmt.setInt(17, Cad.getFalta_cometida());
            stmt.setInt(18, Cad.getFalta_sofrida());
            stmt.setInt(19, Cad.getRemates_certos());
            stmt.setInt(20, Cad.getRemates_errados());
            stmt.setString(21, Cad.getOportunidade());
            stmt.setInt(22, Cad.getCruz_certos());
            stmt.setInt(23, Cad.getCruz_errados());
            stmt.setInt(24, Cad.getLivres_certos());
            stmt.setInt(25, Cad.getLivres_errados());
            stmt.setInt(26, Cad.getCantos_certos());
            stmt.setInt(27, Cad.getCantos_errados());
            stmt.setInt(28, Cad.getAssis());
            stmt.setInt(29, Cad.getAmarelo());
            stmt.setInt(30, Cad.getVermelho());
            stmt.setString(31, Cad.getEscalão());
            stmt.setBytes(32, Cad.getLicença());
            stmt.setBytes(33, Cad.getFoto());
            stmt.setString(34, Cad.getConvocado());

            stmt.executeUpdate();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar: " + ex.getMessage());
        }

        return Cad;
    }

    // =========================
    // 🔥 LISTAR
    // =========================
    public List<Cad_Torneio_Bean> Cadastro() {

        List<Cad_Torneio_Bean> lista = new ArrayList<>();

        String sql = "SELECT * FROM tbl_cad_torneio ORDER BY id ASC";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rst = stmt.executeQuery()) {

            while (rst.next()) {

                Cad_Torneio_Bean f = new Cad_Torneio_Bean();

                f.setId(rst.getInt("id"));
                f.setEpoca(rst.getString("epoca"));
                f.setNome_torneio(rst.getString("nome_torneio"));
                f.setJornadas(rst.getString("jornada"));
                f.setNomecompleto(rst.getString("nomecompleto"));
                f.setPosição(rst.getString("posicao"));
                f.setPé_dominante(rst.getString("pe_dominante"));
                f.setNº_camisa(rst.getInt("num_camisa"));
                f.setJogos(rst.getInt("jogos"));
                f.setTempo(rst.getString("tempo"));
                f.setGolo(rst.getInt("golos"));
                f.setPasse_certo(rst.getInt("passe_certo"));
                f.setPasse_errado(rst.getInt("passe_errado"));
                f.setPerdas(rst.getInt("perdas"));
                f.setFora_de_jogo(rst.getInt("fora_de_jogo"));
                f.setDuelos_ganhos(rst.getInt("duelos_ganhos"));
                f.setDuelos_perdidos(rst.getInt("duelos_perdidos"));
                f.setFalta_cometida(rst.getInt("falta_cometida"));
                f.setFalta_sofrida(rst.getInt("falta_sofrida"));
                f.setRemates_certos(rst.getInt("remates_certos"));
                f.setRemates_errados(rst.getInt("remates_errados"));
                f.setOportunidade(rst.getString("opt"));
                f.setCruz_certos(rst.getInt("cruz_certos"));
                f.setCruz_errados(rst.getInt("cruz_errados"));
                f.setLivres_certos(rst.getInt("livres_certos"));
                f.setLivres_errados(rst.getInt("livres_errados"));
                f.setCantos_certos(rst.getInt("cantos_certos"));
                f.setCantos_errados(rst.getInt("cantos_errados"));
                f.setEscalão(rst.getString("escalao"));
                f.setAssis(rst.getInt("assis"));
                f.setAmarelo(rst.getInt("amarelo"));
                f.setVermelho(rst.getInt("vermelho"));
                f.setLicença(rst.getBytes("licenca"));
                f.setFoto(rst.getBytes("foto"));
                f.setConvocado(rst.getString("convocado"));
                f.setData_registo(rst.getString("data_registo"));

                lista.add(f);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar: " + ex.getMessage());
        }

        return lista;
    }

    // =========================
    // 🔥 BUSCAR
    // =========================
    public List<Cad_Torneio_Bean> buscar(String pesquisa) {

        List<Cad_Torneio_Bean> lista = new ArrayList<>();

        String sql =
            "SELECT * FROM tbl_cad_torneio " +
            "WHERE nomecompleto LIKE ? OR escalao LIKE ? OR epoca LIKE ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String filtro = "%" + pesquisa + "%";

            stmt.setString(1, filtro);
            stmt.setString(2, filtro);
            stmt.setString(3, filtro);

            ResultSet rst = stmt.executeQuery();

            while (rst.next()) {

                Cad_Torneio_Bean f = new Cad_Torneio_Bean();

                f.setId(rst.getInt("id"));
                f.setNomecompleto(rst.getString("nomecompleto"));
                f.setEpoca(rst.getString("epoca"));
                f.setEscalão(rst.getString("escalao"));

                lista.add(f);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro na busca: " + ex.getMessage());
        }

        return lista;
    }
    
      // BUSCAR JOGADOR GRÁFICO (NOVO MÉTODO)
    // =========================
    public Cad_Torneio_Bean buscarJogadorGráfico(int id) {

        String sql = "SELECT * FROM tbl_cad_torneio WHERE id = ? LIMIT 1";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rst = stmt.executeQuery()) {

                if (rst.next()) {

                    Cad_Torneio_Bean f = new Cad_Torneio_Bean();

                    f.setId(rst.getInt("id"));
                    f.setNomecompleto(rst.getString("nomecompleto"));
                    f.setPosição(rst.getString("posicao"));
                    f.setPé_dominante(rst.getString("pe_dominante"));
                    f.setNº_camisa(rst.getInt("num_camisa"));
                    f.setJogos(rst.getInt("jogos"));
                    f.setTempo(rst.getString("tempo"));
                    f.setGolo(rst.getInt("golos"));
                    f.setPasse_certo(rst.getInt("passe_certo"));
                    f.setPasse_errado(rst.getInt("passe_errado"));
                    f.setPerdas(rst.getInt("perdas"));
                    f.setFora_de_jogo(rst.getInt("fora_de_jogo"));
                    f.setDuelos_ganhos(rst.getInt("duelos_ganhos"));
                    f.setDuelos_perdidos(rst.getInt("duelos_perdidos"));
                    f.setFalta_cometida(rst.getInt("falta_cometida"));
                    f.setFalta_sofrida(rst.getInt("falta_sofrida"));
                    f.setRemates_certos(rst.getInt("remates_certos"));
                    f.setRemates_errados(rst.getInt("remates_errados"));
                    f.setOportunidade(rst.getString("opt"));
                    f.setCruz_certos(rst.getInt("cruz_certos"));
                    f.setCruz_errados(rst.getInt("cruz_errados"));
                    f.setLivres_certos(rst.getInt("livres_certos"));
                    f.setLivres_errados(rst.getInt("livres_errados"));
                    f.setCantos_certos(rst.getInt("cantos_certos"));
                    f.setCantos_errados(rst.getInt("cantos_errados"));
                    f.setEscalão(rst.getString("escalao"));
                    f.setAssis(rst.getInt("assis"));
                    f.setAmarelo(rst.getInt("amarelo"));
                    f.setVermelho(rst.getInt("vermelho"));

                    return f;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // =========================
    // DELETE
    // =========================
    public void delete(Cad_Torneio_Bean Cad) {

        String sql = "DELETE FROM tbl_cad_torneio WHERE nomecompleto = ?";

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
    public Cad_Torneio_Bean Atualizar(Cad_Torneio_Bean at) {

        String sql = "UPDATE tbl_cad_torneio SET foto = ? WHERE id = ?";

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
  
}
