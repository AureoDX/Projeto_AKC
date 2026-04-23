
package controle;

import conexaoBD.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import modelo.Cad_Jogadores_Bean;
import modelo.Cad_Provincial_Bean;
import modelo.Cad_equipa_tecnica_Bean;

public class ImagensDao {
    
  
    public Cad_Jogadores_Bean buscarFoto(int foto) throws SQLException
    {
        
        Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = null; 
        Cad_Jogadores_Bean retorno = null;
        
        String sql = "SELECT id, foto from tbl_cad_jogadores where id = ? ";
        stmt = conn.prepareStatement(sql);
        
        try {
            stmt.setInt(1, foto);
            ResultSet rs = stmt.executeQuery();
            if(rs.next())
            {
                retorno = new Cad_Jogadores_Bean();
                
                retorno.setId(rs.getInt("id"));
                retorno.setFoto(rs.getBytes("foto"));                
            
            }
            
        } catch (SQLException e) {
            retorno = null;
        }
     
        return retorno;
    }
    
    public Cad_Provincial_Bean buscarFotoProvincial(int foto) throws SQLException
    {
        
        Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = null; 
        Cad_Provincial_Bean retorno = null;
        
        String sql = "SELECT id, foto from tbl_cad_provincial where id = ? ";
        stmt = conn.prepareStatement(sql);
        
        try {
            stmt.setInt(1, foto);
            ResultSet rs = stmt.executeQuery();
            if(rs.next())
            {
                retorno = new Cad_Provincial_Bean();
                
                retorno.setId(rs.getInt("id"));
                retorno.setFoto(rs.getBytes("foto"));                
            
            }
            
        } catch (SQLException e) {
            retorno = null;
        }
     
        return retorno;
    }
    
    // Imagem da Equipa Técnica:
    
    public Cad_equipa_tecnica_Bean buscarFotoEquipaTecnica(int foto) throws SQLException
        {
        
        Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = null; 
        Cad_equipa_tecnica_Bean retorno = null;
        
        String sql = "SELECT id, foto from tbl_cad_equipa_tecnica where id = ? ";
        stmt = conn.prepareStatement(sql);
        
        try {
            stmt.setInt(1, foto);
            ResultSet rs = stmt.executeQuery();
            if(rs.next())
            {
                retorno = new Cad_equipa_tecnica_Bean();
                
                retorno.setId(rs.getInt("id"));
                retorno.setFoto(rs.getBytes("foto"));                
            
            }
            
        } catch (SQLException e) {
            //retorno = null;
             JOptionPane.showMessageDialog(null, "Erro ao atualizar dados em tbl_cad_equipa_tenica!/n Erro: !!"+e.getMessage());
        }
     
        return retorno;
    }
    
    public Cad_Jogadores_Bean buscarFotoJogadores(String foto) throws SQLException
    {
        
        Connection conn = ConnectionFactory.getConnection(); 
        PreparedStatement stmt = null; 
        Cad_Jogadores_Bean retorno = null;
        
        String sql = "SELECT nomecompleto,foto from tbl_cad_jogadores where nomecompleto = ? ";
        stmt = conn.prepareStatement(sql);
        
        try {
            stmt.setString(1, foto);
            ResultSet rs = stmt.executeQuery();
            if(rs.next())
            {
                retorno = new Cad_Jogadores_Bean();
                
                retorno.setNomecompleto(rs.getString("nomecompleto"));
                retorno.setFoto(rs.getBytes("foto"));
            
            }
            
        } catch (SQLException e) {
            retorno = null;
        }
     
        return retorno;
    }
}
