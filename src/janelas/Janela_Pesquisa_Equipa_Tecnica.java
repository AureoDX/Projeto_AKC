package janelas;

import Notification.Notification;
import UTIL.FotoPerfil;
import UTIL.ManipularImagem;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.raven.chart.Chart;
import conexaoBD.ConnectionFactory;
import controle.ImagensDao;
import controle.ScrollBarCustom;
import controleDao.Cad_Jogadores_Dao;
import controleDao.Cad_equipa_tecnica_Dao;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.System.Logger.Level;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JViewport;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import modelo.Cad_Jogadores_Bean;
import modelo.Cad_equipa_tecnica_Bean;
import net.miginfocom.swing.MigLayout;
import org.springframework.util.StringUtils;
import visao.TelaPrincipal;


public class Janela_Pesquisa_Equipa_Tecnica extends javax.swing.JPanel {
    DefaultTableModel modelo;
    BufferedImage imagem;
    File arquivoSelecionado;
    FotoPerfil foto;
    private byte[] fotoAtual;
    private boolean[] linhasEditaveis;
   
    public Janela_Pesquisa_Equipa_Tecnica() throws SQLException {
        initComponents();
        setOpaque(false);
        
        addComponentListener(new ComponentAdapter() {
        @Override
        public void componentResized(ComponentEvent e) {
            SwingUtilities.invokeLater(() -> {
                panelCentral.revalidate();
                panelCentral.repaint();
            });
        }
        });
        
        // PANEL CENTRAL (CONTÊINER PRINCIPAL)
        // ================= CENTRAL =================
        panelCentral.setLayout(new MigLayout("insets 0, fill, align center top", "[grow]", "[]"));
        panelCentral.setBackground(new Color(245, 247, 250));
       // panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        //panelCentral.add(panelDesign, "growx, pushy");
        panelCentral.setOpaque(false);
        
        JPanel wrapperScroll = new JPanel(new MigLayout(
        "insets 0, fill",
        "[grow]",
        "[grow]"
        ));
        wrapperScroll.setOpaque(false);
        
       // lblEpoca.setPreferredSize(new Dimension(140, 35));
       criarPanelTopo();
       lblPesquisa.setIcon(new FlatSVGIcon(getClass().getResource("/icon/procurar_small_s.svg")));
       btnAtualizar.setIcon(new FlatSVGIcon(getClass().getResource("/icon/photo_s.svg")));
       lblProcurar.setIcon(new FlatSVGIcon(getClass().getResource("/icon/procurar_s.svg")));
       lblDeletar.setIcon(new FlatSVGIcon(getClass().getResource("/icon/delete_tudo_ss.svg")));
 
        // PANEL DESIGN
        panelDesign.setLayout(new MigLayout(
        "wrap 1, insets 0, fill",
        "[grow]",
        "[]10[]15[]15[]15[grow]"
        ));
        panelDesign.setBackground(new Color(245, 247, 250));
        panelDesign.setOpaque(false);
        
        panelProcurar.setLayout(new MigLayout(
        "insets 5, fillx",
        "[left][grow][]",   // esquerda | meio | direita
        "[]"
        ));
        
        panelProcurar.add(lblPesquisa, "split 2, align left");
        panelProcurar.add(txtProcurar, "growx");
        
        JPanel panelDireita = new JPanel(new MigLayout("insets 0", "[]5[]5[]", "[]"));
        panelDireita.setOpaque(false);
        
        panelDireita.add(lblIconeFechar);
        panelDireita.add(lblProcurar, " gap 15");
        panelDireita.add(lblDeletar, " gap 15");
        
        panelProcurar.add(panelDireita, "right");

        // ADICIONANDO COMPONENTES
        panelDesign.add(panelTopo, "growx");
        panelDesign.add(panelProcurar, "center, w min(100%,700px)");
        panelDesign.add(panelTags, "center, w min(100%,700px)");
        
        // PANEL TAGS
        panelTags.setLayout(new MigLayout(
        "insets 0, align center, gap 10", // 🔥 centraliza tudo
        "[][][][][][]",  // botões com espaçamento
        "[]"
        ));
       
        panelTags.add(btnTodos, "h 50!");   
        panelTags.add(btnEscolinha, "h 50!");
        panelTags.add(btnSub_13, "h 50!");
        panelTags.add(btnSub_15, "h 50!");
        panelTags.add(btnSub_17, "h 50!");
        panelTags.add(btnSub_20, "h 50!");
        panelTags.add(btnSeniores, "h 50!");
          
        panelTags.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
        
        JPanel panelConteudo = new JPanel(new MigLayout(
        "wrap 2, gap 15 15, insets 0",
        "[255!][grow]",
        ""
        ));
        panelConteudo.setBackground(new Color(245, 247, 250));
        panelConteudo.setOpaque(false);
        
        panelDesign.add(panelConteudo, "growx, growy, pushy");

        // 🔹 LINHA 1 → FOTO + CARD
        panelConteudo.add(panelFotoMembroTécnico, "w 255!, growy");

        // 🔹 LINHA 2 → DADOS GERAIS (OCUPA TUDO)
        panelConteudo.add(panelDadosGerais, "growx, h 350!");

        // 🔹 LINHA 3 → DADOS JOGADOR (TABELA)
        panelConteudo.add(panelDadosEquipaTécnica, "span 2, grow, push");
        table.setPreferredScrollableViewportSize(new Dimension(750, 370));
        table.setFillsViewportHeight(true);

        spTable.revalidate();
        spTable.repaint();
        panelDadosEquipaTécnica.revalidate();
        panelDadosEquipaTécnica.repaint();

        // ADICIONA AO CENTRAL
        //panelDesign.add(panelConteudo, "growx, alignx center");
        wrapperScroll.add(panelDesign, "growx, pushx, w min(90%,900px)");
        
        
        criarPainelFormulario();

        // COLOR GRADIENT----------------------
        panelDadosGerais.setBackground(Color.WHITE);
        panelDadosGerais.setGradientColor(Color.WHITE);
        panelFotoMembroTécnico.setBackground(Color.WHITE);
        panelFotoMembroTécnico.setGradientColor(Color.WHITE);
        panelRound2.setBackground(new Color(255, 255, 255));
        panelRound2.setGradientColor(new Color(255, 255, 255));
        panelProcurar.setBackground(Color.WHITE);
        panelProcurar.setGradientColor(Color.WHITE);
        panelDadosEquipaTécnica.setBackground(Color.WHITE);
        panelDadosEquipaTécnica.setGradientColor(Color.WHITE);
        
        lblFoto.setHorizontalAlignment(JLabel.CENTER);
        lblFoto.setVerticalAlignment(JLabel.CENTER);
        //lblFoto.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 3));
        lblFoto.setPreferredSize(new Dimension(180, 180));
        
        lblFoto.setHorizontalAlignment(JLabel.CENTER);
        lblFoto.setVerticalAlignment(JLabel.CENTER);
        //lblFoto.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 3));
        lblFoto.setPreferredSize(new Dimension(180, 180));
        
        // BOTÃO SELECIONAR FOTO
        btnAtualizar.setColor2(new Color(44, 98, 225));
        btnAtualizar.setColor1(new Color(44, 98, 225));
        btnAtualizar.setForeground(new Color(255, 255, 255));
        btnAtualizar.setRadius(30);
        
        // BOTÃO VER ARQUIVO PDF
        btnVerArquivo.setBackground(new Color(44, 98, 225));
        btnVerArquivo.setForeground(new Color(255, 255, 255));
        btnVerArquivo.setCursor(new Cursor(Cursor.HAND_CURSOR));
       
        // BOTÃO VER ARQUIVO PDF CONTRATO
        btnVerArquivoContrato.setBackground(new Color(44, 98, 225));
        btnVerArquivoContrato.setForeground(new Color(255, 255, 255));
        btnVerArquivoContrato.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Configurar scroll
        spTable.setVerticalScrollBar(new ScrollBarCustom());
        spTable.setHorizontalScrollBar(new ScrollBarCustom());
        spTable.getViewport().setBackground(Color.WHITE);
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        spTable.setCorner(JScrollPane.UPPER_RIGHT_CORNER, p);
        
        // Configurar scroll Panel Central
        ScrollBarCustom sc = new ScrollBarCustom();
        sp.setVerticalScrollBar(new ScrollBarCustom());
        sp.setHorizontalScrollBar(new ScrollBarCustom());
        sp.getViewport().setBackground(new Color(0,0,0,0));
        sp.setViewportView(wrapperScroll); // 🔥 obrigatório
        sp.getViewport().setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
        sp.setBorder(BorderFactory.createEmptyBorder()); // sem borda 
        sp.setVerticalScrollBar(sc);
        JPanel pc = new JPanel();
        pc.setBackground(Color.WHITE);
        pc.setOpaque(false);
        sp.setCorner(JScrollPane.UPPER_RIGHT_CORNER, pc);
        
        lblFoto.setIcon(iconePadrao);             
        lblIconeFechar.setIcon(null);
        
        // Configurar a tabela com checkbox
        configurarTabelaComCheckbox();
        
        // Listar os jogadores
        Listar();
        selecionarBotao(btnTodos);
        botãoTags();
             
    }
    
   
     private JLabel Título(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(31, 41, 55)); // cor padrão
    label.setFont(new Font("Poppins", Font.BOLD, 15));
    return label;
}
     private JLabel subTítulo(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(31, 41, 55)); // cor padrão
    label.setFont(new Font("Poppins", Font.PLAIN, 13));
    return label;
    }
     
    private JSeparator criarSeparador() {
    JSeparator s = new JSeparator();
    s.setPreferredSize(new Dimension(1, 1));
    s.setForeground(new Color(220, 220, 220));
    return s;
    }
    
    private void criarPanelTopo() {
        
    panelTopo.removeAll();
    panelTopo.setLayout(new MigLayout(
        "insets 0, fillx",
        "[left][grow][right][right]",
        "[]"
    ));

    // ================= ESQUERDA =================
    panelTopo.add(lblCadastro_Equipa_Técnica, "cell 0 0, align left");

    // espaço flexível
    panelTopo.add(new JLabel(), "cell 1 0, growx");

    // ================= DIREITA =================

    // Época
    JPanel panelEpoca = new JPanel(new MigLayout(
        "insets 0",
        "[][grow]",
        "[]"
    ));
    panelEpoca.setOpaque(false);

    panelEpoca.add(lblTituloEpoca);
    panelEpoca.add(lblEpoca, "w 80!, h 35!");

    // adiciona lado a lado (direita)
    JPanel painelDireito = new JPanel(new MigLayout(
        "insets 0, gapx 20",
        "[][grow]",
        "[]"
    ));
    painelDireito.setOpaque(false);
    painelDireito.add(panelEpoca);

    panelTopo.add(painelDireito, "cell 2 0, align right");

    panelTopo.revalidate();
    panelTopo.repaint();
    }
    
    private ImageIcon imagemCover(ImageIcon icon, int w, int h) {

    Image img = icon.getImage();

    int imgW = icon.getIconWidth();
    int imgH = icon.getIconHeight();

    double scale = Math.max(
            (double) w / imgW,
            (double) h / imgH
    );

    int newW = (int) (imgW * scale);
    int newH = (int) (imgH * scale);

    Image scaled = img.getScaledInstance(newW, newH, Image.SCALE_SMOOTH);

    ImageIcon scaledIcon = new ImageIcon(scaled);

    return scaledIcon;
    }
    
    private ImageIcon imagemFit(ImageIcon icon, int w, int h) {

    Image img = icon.getImage();

    int imgW = icon.getIconWidth();
    int imgH = icon.getIconHeight();

    double scale = Math.min(
            (double) w / imgW,
            (double) h / imgH
    );

    int newW = (int) (imgW * scale);
    int newH = (int) (imgH * scale);

    Image scaled = img.getScaledInstance(newW, newH, Image.SCALE_SMOOTH);

    return new ImageIcon(scaled);
    }
    
     private void criarPainelFormulario() {

    Dimension tamanho = new Dimension(150, 35);
    
    panelDadosGerais.removeAll();

    panelDadosGerais.setLayout(new MigLayout(
        "wrap 1, insets 0, gap 20 10, fillx",
        "[grow]"
    ));
    panelDadosGerais.add(Título("Dados Gerais"), "growx, h 40!, wrap");
    //panelDadosGerais.add(criarSeparador(), "span 2, growx, h 2!");
    panelDadosGerais.add(subTítulo("Bilhete Pessoal"), "growx, wrap");

    JPanel bilhetePanel = new JPanel(new MigLayout(
        "wrap 1, insets 0, gap 15, fillx",
        "[grow]"
    ));
    bilhetePanel.setOpaque(false);

    bilhetePanel.add(txtBilhete, "growx, h 35!, wrap");
    bilhetePanel.add(btnVerArquivo, "growx, h 35!");

    panelDadosGerais.add(bilhetePanel, "growx, wrap");
    panelDadosGerais.add(criarSeparador(), "growx, h 2!, wrap");

    // =========================
    // CONTRATO
    // =========================
    panelDadosGerais.add(subTítulo("Contrato"), "growx, wrap");

    JPanel contratoPanel = new JPanel(new MigLayout(
        "wrap 1, insets 0, gap 15, fillx",
        "[grow]"
    ));
    contratoPanel.setOpaque(false);

    contratoPanel.add(txtContrato, "growx, h 35!, wrap");
    contratoPanel.add(btnVerArquivoContrato, "growx, h 35!");

    panelDadosGerais.add(contratoPanel, "growx, wrap");

    // REFRESH
    panelDadosGerais.revalidate();
    panelDadosGerais.repaint();
    
     // PANEL FOTO
    // =========================
    panelFotoMembroTécnico.removeAll();
    panelFotoMembroTécnico.setLayout(new MigLayout("wrap 1, insets 10, gap 20 10","[grow]"));
       
    // título (opcional)
    panelFotoMembroTécnico.add(Título("Foto do Membro"),"align center");
    panelFotoMembroTécnico.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
    
    panelRound2.removeAll();
    panelRound2.setLayout(new MigLayout("wrap 1, insets 0, gap 10 10","[grow]"));
    panelRound2.setPreferredSize(new Dimension(180, 180));
    
    // FOTO
    panelFotoMembroTécnico.add(panelRound2, "center");
    panelRound2.add(lblFoto, "h 180!, w 180!");
    btnAtualizar.setPreferredSize(new Dimension(170, 38));
    panelFotoMembroTécnico.add(btnAtualizar, "growx");


    // =========================
     // REFRESH FOTO
    // =========================
    panelFotoMembroTécnico.revalidate();
    panelFotoMembroTécnico.repaint();
    
    }
    
    // ===== Abrir PDF =====
    private void abrirPDFContrato() {

    String caminho = txtContrato.getText();

    if (caminho != null && !caminho.isEmpty()) {

        File arquivo = new File(caminho);

        if (arquivo.exists()) {

            try {
                Desktop.getDesktop().open(arquivo);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao abrir PDF!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

            } else {

                JOptionPane.showMessageDialog(this,
                        "Arquivo não encontrado!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

        } else {

            JOptionPane.showMessageDialog(this,
                    "Nenhum PDF selecionado!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
    // ===== Abrir PDF =====
    private void abrirPDF() {

    String caminho = txtBilhete.getText();

    if (caminho != null && !caminho.isEmpty()) {

        File arquivo = new File(caminho);

        if (arquivo.exists()) {

            try {
                Desktop.getDesktop().open(arquivo);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao abrir PDF!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

            } else {

                JOptionPane.showMessageDialog(this,
                        "Arquivo não encontrado!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

        } else {

            JOptionPane.showMessageDialog(this,
                    "Nenhum PDF selecionado!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void deleteTodos() throws SQLException {

    Connection conn = ConnectionFactory.getConnection();
    PreparedStatement stmt = null;

    try {

        stmt = conn.prepareStatement("DELETE FROM tbl_cad_equipa_tecnica");
        stmt.executeUpdate();

    } finally {
        ConnectionFactory.closeConnection(conn, stmt);
    }
    }
    
    private void deletarNoBancoEquipa(int id) {
    TelaPrincipal frame = new TelaPrincipal();
    try {

        Connection conn = ConnectionFactory.getConnection();

        PreparedStatement stmt = conn.prepareStatement(
            "DELETE FROM tbl_cad_equipa_tecnica WHERE id=?"
        );

        stmt.setInt(1, id);

        int ok = stmt.executeUpdate();

        if (ok > 0) {
            //System.out.println("Deletado no banco com sucesso");
            
             Notification nt = new Notification(frame, Notification.Type.SUCCESS,
             Notification.Location.CENTER, "Membro deletado!");
             nt.showNotification();
        } else {
            //System.out.println("Nada foi deletado (ID não encontrado)");
            
             Notification nt = new Notification(frame, Notification.Type.SUCCESS,
             Notification.Location.CENTER, "Nada foi deletado (ID não encontrado");
             nt.showNotification();
        }

        stmt.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
   
private void configurarTabelaComCheckbox() throws SQLException {

    modelo = new DefaultTableModel() {

        @Override
        public Class<?> getColumnClass(int column) {
            if (column == 0) return Boolean.class;
            return String.class;
        }

        @Override
        public boolean isCellEditable(int row, int column) {

            // checkbox editável
            if (column == 0) return true;

            // tudo o resto bloqueado
            return false;
        }
    };

    // =========================
    // COLUNAS
    // =========================
    modelo.addColumn("");
    modelo.addColumn("ID");
    modelo.addColumn("Jornadas");
    modelo.addColumn("Nome Completo");
    modelo.addColumn("Apelido");
    modelo.addColumn("Data de Nascimento");
    modelo.addColumn("Contacto");
    modelo.addColumn("Morada");
    modelo.addColumn("Província");
    modelo.addColumn("Escalão");
    modelo.addColumn("Função");
    modelo.addColumn("Amarelo");
    modelo.addColumn("Vermelho");
    modelo.addColumn("Data");
    modelo.addColumn("Deletar"); // delete

    table.setModel(modelo);

    linhasEditaveis = new boolean[modelo.getRowCount()];

    // =========================
    // ÍCONE DELETE
    // =========================
    ImageIcon iconDelete = new ImageIcon(getClass().getResource("/icon/delete.png"));

    int colDelete = table.getColumnCount() - 1;

    table.getColumnModel().getColumn(colDelete).setCellRenderer((t, v, s, f, r, c) -> {

    JLabel label = new JLabel(iconDelete);
    label.setHorizontalAlignment(SwingConstants.CENTER);
    label.setVerticalAlignment(SwingConstants.CENTER);

    // garante visibilidade
    label.setOpaque(false);
    label.setPreferredSize(new Dimension(24, 24));

    return label;
    }); 
    
    table.addMouseMotionListener(new MouseMotionAdapter() {
    @Override
    public void mouseMoved(MouseEvent e) {

        int col = table.columnAtPoint(e.getPoint());

        if (col == colDelete) {
            table.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        } else {
            table.setCursor(Cursor.getDefaultCursor());
        }
    }
    });

    // =========================
    // UI LIMPA
    // =========================
    table.setShowGrid(false);
    table.setIntercellSpacing(new Dimension(0, 0));
    table.setRowHeight(38);
    table.setFont(new Font("Poppins", Font.PLAIN, 13));
    table.setBorder(BorderFactory.createEmptyBorder());
    
    table.getColumnModel().getColumn(colDelete).setMaxWidth(50);
    table.getColumnModel().getColumn(colDelete).setMinWidth(50);
    table.getColumnModel().getColumn(colDelete).setPreferredWidth(50);

    // =========================
    // DELETE FUNCIONAL
    // =========================
    table.addMouseListener(new MouseAdapter() {

        @Override
        public void mouseClicked(MouseEvent e) {

            int row = table.rowAtPoint(e.getPoint());
            int col = table.columnAtPoint(e.getPoint());

            if (row < 0) return;

            if (col == colDelete) {

                int confirm = JOptionPane.showConfirmDialog(
                        null,
                        "Deseja eliminar este membro?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    int id = Integer.parseInt(modelo.getValueAt(row, 1).toString());

                    deletarNoBancoEquipa(id);

                    modelo.removeRow(row);

                    //JOptionPane.showMessageDialog(null, "Eliminado com sucesso!");
                    limparCamposDadosPessoais();
                }
            }
        }
    });
}
    
    // Mostrar Equipa Técnica na Tabela:
    private void Listar() throws SQLException {
        // Obter o modelo atual da tabela
        modelo = (DefaultTableModel) table.getModel(); 
        
        // 🔥 remover filtros
        if (table.getRowSorter() != null) {
        ((TableRowSorter<?>) table.getRowSorter()).setRowFilter(null);
        }
        
        // Limpar linhas existentes
        modelo.setNumRows(0);
        
        // Buscar dados do banco
        Cad_equipa_tecnica_Dao jdao = new Cad_equipa_tecnica_Dao();
        
        List<Cad_equipa_tecnica_Bean> membros = jdao.Cadastro();

        System.out.println("================================");
        System.out.println("TOTAL NO BANCO: " + membros.size());
        System.out.println("================================");
        
        // Adicionar cada membro da equipa técnica à tabela
        for (Cad_equipa_tecnica_Bean p : jdao.Cadastro()) {
            // Adicionar linha com checkbox (false por padrão) e os dados
            modelo.addRow(new Object[]{
                false, // Checkbox desmarcado por padrão
                p.getId(),
                p.getJornadas(),
                p.getNomecompleto(),
                p.getApelido(),
                p.getData_de_nasc(),
                p.getContacto(),
                p.getMorada(),
                p.getProvíncia(),
                p.getEscalão(),      
                p.getFunção(),
                p.getAmarelo(),
                p.getVermelho(),
                p.getData_registo(),
                null,
            });           
        }   
        // 🔥 força atualização visual
    modelo.fireTableDataChanged();
    
    System.out.println("TOTAL NA JTable: " + modelo.getRowCount());
    System.out.println("Linhas: " + table.getRowCount());
    
    }
    
    // Método útil para obter os jogadores selecionados
    public List<Cad_equipa_tecnica_Bean> getequipatecnicaSelecionados() throws SQLException {
        List<Cad_equipa_tecnica_Bean> selecionados = new ArrayList<>();
        modelo = (DefaultTableModel) table.getModel();
        
        // Buscar todos os dados da Equipa Técnica novamente para referência
        Cad_equipa_tecnica_Dao jdao = new Cad_equipa_tecnica_Dao();
        List<Cad_equipa_tecnica_Bean> todaequipatecnica = jdao.Cadastro();
        
        // Verificar quais linhas estão selecionadas
        for (int i = 0; i < modelo.getRowCount(); i++) {
            boolean selecionado = (boolean) modelo.getValueAt(i, 0);
            if (selecionado) {
                // Adicionar equipa tecnica correspondente à lista
                selecionados.add(todaequipatecnica.get(i));
            }
        }
        
        return selecionados;
    }

    
    //Buscar o Resultado da Tabela de Pesquisa:
    
    public void buscarResult(String nomecompleto) throws SQLException {
    modelo = (DefaultTableModel) table.getModel(); 
    modelo.setNumRows(0);
    Cad_equipa_tecnica_Dao pdao = new Cad_equipa_tecnica_Dao();

    for(Cad_equipa_tecnica_Bean p: pdao.buscar(nomecompleto)) {
        // Se tiver algum critério para vir marcado
        boolean marcado = false;
        
        modelo.addRow(new Object[]{
            marcado,  // Primeira coluna - Boolean           
                p.getId(),
                p.getJornadas(),
                p.getNomecompleto(),
                p.getApelido(),
                p.getData_de_nasc(),
                p.getContacto(),
                p.getMorada(),
                p.getProvíncia(),
                p.getEscalão(),      
                p.getFunção(),
                p.getAmarelo(),
                p.getVermelho(),
                p.getData_registo(),
        });
            
    }
}
     //Gerar Relatório Lista de Jogadores:
    /* private void gerarRelatórioListaE() throws SQLException, JRException {  
         
       Connection conn = ConnectionFactory.getConnection();
       
       String sql =" SELECT ORDER BY nome, sobrenome, conhecido_como, data_de_nasc, altura, nome_pai, nome_mae, nivel_acad, n_tlf, província, morada ASC from escolinha";
       
       JasperPrint jaspertPrint = null;
       
       //Caminho Relatório:
     
      InputStream caminhoRelatório = this.getClass().getClassLoader().getResourceAsStream("relatórios/RelatórioListaJogadores Escolinha.jasper");
      try {
          jaspertPrint = JasperFillManager.fillReport(caminhoRelatório, null, conn);
          
      } catch (JRException ex) {
          
       JOptionPane.showMessageDialog(null, "Error:"+ex.getMessage());
      }
      JasperViewer view = new JasperViewer(jaspertPrint, false);
      view.setVisible(true);
      
     } */
    
     private void selecionarBotao(JButton botaoSelecionado) {
        
    btnTodos.setForeground(new Color(75, 85, 99));
    btnTodos.setBackground(Color.WHITE);
    
    btnEscolinha.setForeground(new Color(75, 85, 99));
    btnEscolinha.setBackground(Color.WHITE);
    
    btnSub_13.setForeground(new Color(75, 85, 99));
    btnSub_13.setBackground(Color.WHITE);
    
    btnSub_15.setForeground(new Color(75, 85, 99));
    btnSub_15.setBackground(Color.WHITE);
    
    btnSub_17.setForeground(new Color(75, 85, 99));
    btnSub_17.setBackground(Color.WHITE);
    
    btnSub_20.setForeground(new Color(75, 85, 99));
    btnSub_20.setBackground(Color.WHITE);
    
    btnSeniores.setForeground(new Color(75, 85, 99));
    btnSeniores.setBackground(Color.WHITE);

    botaoSelecionado.setBackground(new Color(44, 98, 225)); // azul ativo
    }
    
    private void mostrarTodos() throws SQLException {
    Listar();
    }
    
     private void botãoTags() {
        // ESCOLINHA
        
        btnEscolinha.addActionListener(e -> {
        selecionarBotao(btnEscolinha);
        modelo = (DefaultTableModel) table.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);

        table.setRowSorter(sorter);

        // valor do filtro (ex: Escolinha)
        String filtro1 = "Escolinha";
      
        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 9));
        limparCampos();
        });
        
        //-------------------------------------
        // SUB-13
        
         btnSub_13.addActionListener(e -> {
        selecionarBotao(btnSub_13);
        modelo = (DefaultTableModel) table.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);

        table.setRowSorter(sorter);

        // valor do filtro (ex: Sub-13)
        String filtro1 = "Sub-13";
        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 9));
        limparCampos();
        });
    
        //------------------------------------
        // SUB-15
        
        btnSub_15.addActionListener(e -> {
        selecionarBotao(btnSub_15);        
        modelo = (DefaultTableModel) table.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);

        table.setRowSorter(sorter);

        // valor do filtro (ex: Sub-15)
        String filtro1 = "Sub-15";

        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 9));
        limparCampos();
        });
        
        //------------------------------------
        
        // SENIORES
                      
        btnSeniores.addActionListener(e -> {
        selecionarBotao(btnSeniores);     
        modelo = (DefaultTableModel) table.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);

        table.setRowSorter(sorter);

        // valor do filtro (ex: Seniores)
        String filtro1 = "Seniores";
        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 9));
        limparCampos();
        });
        
        //------------------------------------
        // SUB-20
        
        btnSub_20.addActionListener(e -> {
        selecionarBotao(btnSub_20);      
        modelo = (DefaultTableModel) table.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);

        table.setRowSorter(sorter);

        // valor do filtro (ex: Sub-20)
        String filtro1 = "Sub-20";

        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 9));
        limparCampos();
        });
        
        //---------------------------------
        // SUB-17
        
        btnSub_17.addActionListener(e -> {
        selecionarBotao(btnSub_17);
        modelo = (DefaultTableModel) table.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);

        table.setRowSorter(sorter);

        // valor do filtro (ex: Sub-17)
        String filtro1 = "Sub-17";   

        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 9));
        limparCampos();
        });
        
        //---------------------------------
        // TODOS
        
         btnTodos.addActionListener(e -> {
        selecionarBotao(btnTodos);
            try {
                mostrarTodos();
            } catch (SQLException ex) {
                System.getLogger(Janela_Pesquisa_Equipa_Tecnica.class.getName()).log(Level.ERROR, (String) null, ex);
            }
        });
         limparCampos();
    }
    
    public static byte[] getImgBytesComCompressao(BufferedImage image, float qualidade) throws IOException {

    ByteArrayOutputStream baos = new ByteArrayOutputStream();

    // 🔥 escritor JPG
    ImageWriter writer = ImageIO.getImageWritersByFormatName("jpg").next();
    ImageWriteParam param = writer.getDefaultWriteParam();

    // 🔥 ativa compressão
    param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
    param.setCompressionQuality(qualidade); // 0.0 a 1.0

    ImageOutputStream ios = ImageIO.createImageOutputStream(baos);
    writer.setOutput(ios);

    writer.write(null, new IIOImage(image, null, null), param);

    writer.dispose();
    ios.close();

    return baos.toByteArray();
    }
    
     private ImageIcon redimensionarImagemHQ(BufferedImage img, int largura, int altura) {

    BufferedImage imagemRedimensionada = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);

    Graphics2D g2 = imagemRedimensionada.createGraphics();

    // 🔥 QUALIDADE MÁXIMA
    g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
    g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    g2.drawImage(img, 0, 0, largura, altura, null);
    g2.dispose();

    return new ImageIcon(imagemRedimensionada);
    }
  
    private ImageIcon redimensionarProporcional(BufferedImage img, int maxLargura, int maxAltura) {

    int larguraOriginal = 180;
    int alturaOriginal = 180;

    double proporcao = Math.min((double) maxLargura / larguraOriginal,
                                (double) maxAltura / alturaOriginal);

    int novaLargura = (int) (larguraOriginal * proporcao);
    int novaAltura = (int) (alturaOriginal * proporcao);

    return redimensionarImagemHQ(img, novaLargura, novaAltura);
}
    private void limparCamposDadosPessoais () {
        
    lblEpoca.setText("");            
    txtBilhete.setText("");
    txtContrato.setText("");
    lblFoto.setIcon(iconePadrao);
    txtProcurar.setText("");
     }
     
    private void limparCampos() {
    txtBilhete.setText("");
    txtContrato.setText("");
    lblFoto.setIcon(iconePadrao);
    txtProcurar.setText("");
    }
   // Ícone padrão da foto
    Icon iconePadrao = new ImageIcon(getClass().getResource("/icon/icons8-convidado-masculino-100.png")); 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sp = new javax.swing.JScrollPane();
        panelCentral = new javax.swing.JPanel();
        panelDesign = new javax.swing.JPanel();
        panelTopo = new javax.swing.JPanel();
        lblCadastro_Equipa_Técnica = new javax.swing.JLabel();
        lblTituloEpoca = new javax.swing.JLabel();
        lblEpoca = new javax.swing.JLabel();
        panelFotoMembroTécnico = new JPanelRounder.PanelRound();
        btnAtualizar = new buttonGradient.ButtonGradient();
        jLabel14 = new javax.swing.JLabel();
        panelRound2 = new JPanelRounder.PanelRound();
        lblFoto = new javax.swing.JLabel();
        panelProcurar = new JPanelRounder.PanelRound();
        lblProcurar = new javax.swing.JLabel();
        lblDeletar = new javax.swing.JLabel();
        txtProcurar = new controle.SearchText();
        lblIconeFechar = new javax.swing.JLabel();
        lblPesquisa = new javax.swing.JLabel();
        panelDadosGerais = new JPanelRounder.PanelRound();
        jLabel11 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtBilhete = new textfield.CampoTexto();
        lblID = new javax.swing.JLabel();
        txtContrato = new textfield.CampoTexto();
        jLabel16 = new javax.swing.JLabel();
        btnVerArquivo = new javax.swing.JButton();
        btnVerArquivoContrato = new javax.swing.JButton();
        panelDadosEquipaTécnica = new JPanelRounder.PanelRound();
        spTable = new javax.swing.JScrollPane();
        table = new controle.Table();
        panelTags = new javax.swing.JPanel();
        btnEscolinha = new controle.ButtonBadges();
        btnSub_13 = new controle.ButtonBadges();
        btnSub_15 = new controle.ButtonBadges();
        btnSeniores = new controle.ButtonBadges();
        btnSub_20 = new controle.ButtonBadges();
        btnSub_17 = new controle.ButtonBadges();
        btnTodos = new controle.ButtonBadges();

        setLayout(new java.awt.BorderLayout());

        sp.setPreferredSize(new java.awt.Dimension(732, 890));

        panelCentral.setBackground(new java.awt.Color(255, 255, 255));

        panelDesign.setBackground(new java.awt.Color(255, 255, 255));
        panelDesign.setPreferredSize(new java.awt.Dimension(700, 772));

        panelTopo.setOpaque(false);

        lblCadastro_Equipa_Técnica.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblCadastro_Equipa_Técnica.setText("Procurar Equipa Técnica");

        lblTituloEpoca.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTituloEpoca.setText("ÉPOCA");

        lblEpoca.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        javax.swing.GroupLayout panelTopoLayout = new javax.swing.GroupLayout(panelTopo);
        panelTopo.setLayout(panelTopoLayout);
        panelTopoLayout.setHorizontalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTopoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCadastro_Equipa_Técnica)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 329, Short.MAX_VALUE)
                .addComponent(lblTituloEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelTopoLayout.setVerticalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTopoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblTituloEpoca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblCadastro_Equipa_Técnica, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnAtualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/photo-camera.png"))); // NOI18N
        btnAtualizar.setText("Atualizar");
        btnAtualizar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAtualizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAtualizarMouseClicked(evt);
            }
        });
        btnAtualizar.addActionListener(this::btnAtualizarActionPerformed);

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setText("Foto membro técnico");

        lblFoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout panelRound2Layout = new javax.swing.GroupLayout(panelRound2);
        panelRound2.setLayout(panelRound2Layout);
        panelRound2Layout.setHorizontalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblFoto, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        panelRound2Layout.setVerticalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout panelFotoMembroTécnicoLayout = new javax.swing.GroupLayout(panelFotoMembroTécnico);
        panelFotoMembroTécnico.setLayout(panelFotoMembroTécnicoLayout);
        panelFotoMembroTécnicoLayout.setHorizontalGroup(
            panelFotoMembroTécnicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotoMembroTécnicoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFotoMembroTécnicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFotoMembroTécnicoLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnAtualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFotoMembroTécnicoLayout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFotoMembroTécnicoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );
        panelFotoMembroTécnicoLayout.setVerticalGroup(
            panelFotoMembroTécnicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotoMembroTécnicoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAtualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        lblProcurar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblProcurar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblProcurar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/procurar (1).png"))); // NOI18N
        lblProcurar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblProcurarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblProcurarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblProcurarMouseExited(evt);
            }
        });

        lblDeletar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDeletar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/lixeira.png"))); // NOI18N
        lblDeletar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDeletarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblDeletarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblDeletarMouseExited(evt);
            }
        });

        txtProcurar.setBorder(null);
        txtProcurar.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtProcurar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtProcurarMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                txtProcurarMouseReleased(evt);
            }
        });
        txtProcurar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtProcurarKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtProcurarKeyReleased(evt);
            }
        });

        lblIconeFechar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblIconeFechar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblIconeFechar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/close (1).png"))); // NOI18N
        lblIconeFechar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblIconeFecharMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblIconeFecharMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblIconeFecharMouseExited(evt);
            }
        });

        lblPesquisa.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblPesquisa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPesquisa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/procurar.png"))); // NOI18N
        lblPesquisa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblPesquisaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblPesquisaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblPesquisaMouseExited(evt);
            }
        });

        javax.swing.GroupLayout panelProcurarLayout = new javax.swing.GroupLayout(panelProcurar);
        panelProcurar.setLayout(panelProcurarLayout);
        panelProcurarLayout.setHorizontalGroup(
            panelProcurarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelProcurarLayout.createSequentialGroup()
                .addContainerGap(559, Short.MAX_VALUE)
                .addComponent(lblProcurar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDeletar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(panelProcurarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelProcurarLayout.createSequentialGroup()
                    .addComponent(lblPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(txtProcurar, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(lblIconeFechar)
                    .addContainerGap(151, Short.MAX_VALUE)))
        );
        panelProcurarLayout.setVerticalGroup(
            panelProcurarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelProcurarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panelProcurarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblProcurar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDeletar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(panelProcurarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelProcurarLayout.createSequentialGroup()
                    .addGroup(panelProcurarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(txtProcurar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE)
                        .addComponent(lblIconeFechar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE)
                        .addComponent(lblPesquisa, javax.swing.GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE))
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setText("Dados Gerais");

        jLabel13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel13.setText("Bilhete Pessoal");

        txtBilhete.setEditable(false);
        txtBilhete.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        lblID.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtContrato.setEditable(false);
        txtContrato.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel16.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel16.setText("Contrato");

        btnVerArquivo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        btnVerArquivo.setText("Ver Arquivo");
        btnVerArquivo.addActionListener(this::btnVerArquivoActionPerformed);

        btnVerArquivoContrato.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        btnVerArquivoContrato.setText("Ver Arquivo");
        btnVerArquivoContrato.addActionListener(this::btnVerArquivoContratoActionPerformed);

        javax.swing.GroupLayout panelDadosGeraisLayout = new javax.swing.GroupLayout(panelDadosGerais);
        panelDadosGerais.setLayout(panelDadosGeraisLayout);
        panelDadosGeraisLayout.setHorizontalGroup(
            panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                        .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addComponent(lblID))
                            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                                .addComponent(txtContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnVerArquivoContrato))
                            .addComponent(jLabel16)
                            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                                .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel13))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnVerArquivo)))
                        .addGap(0, 101, Short.MAX_VALUE))))
        );
        panelDadosGeraisLayout.setVerticalGroup(
            panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addGap(26, 26, 26)
                .addComponent(lblID, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVerArquivo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtContrato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVerArquivoContrato))
                .addContainerGap())
        );

        panelDadosEquipaTécnica.setPreferredSize(new java.awt.Dimension(680, 486));

        spTable.setBackground(new java.awt.Color(255, 255, 255));
        spTable.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        spTable.setVerifyInputWhenFocusTarget(false);

        table.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        spTable.setViewportView(table);

        javax.swing.GroupLayout panelDadosEquipaTécnicaLayout = new javax.swing.GroupLayout(panelDadosEquipaTécnica);
        panelDadosEquipaTécnica.setLayout(panelDadosEquipaTécnicaLayout);
        panelDadosEquipaTécnicaLayout.setHorizontalGroup(
            panelDadosEquipaTécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDadosEquipaTécnicaLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(spTable, javax.swing.GroupLayout.DEFAULT_SIZE, 628, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
        panelDadosEquipaTécnicaLayout.setVerticalGroup(
            panelDadosEquipaTécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDadosEquipaTécnicaLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(spTable, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelTags.setOpaque(false);

        btnEscolinha.setBackground(new java.awt.Color(229, 231, 235));
        btnEscolinha.setText("Escolinha");
        btnEscolinha.setEffectColor(new java.awt.Color(255, 255, 255));
        btnEscolinha.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEscolinha.addActionListener(this::btnEscolinhaActionPerformed);

        btnSub_13.setBackground(new java.awt.Color(229, 231, 235));
        btnSub_13.setText("Sub-13");
        btnSub_13.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSub_13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSub_13.addActionListener(this::btnSub_13ActionPerformed);

        btnSub_15.setBackground(new java.awt.Color(229, 231, 235));
        btnSub_15.setText("Sub-15");
        btnSub_15.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSub_15.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSub_15.addActionListener(this::btnSub_15ActionPerformed);

        btnSeniores.setBackground(new java.awt.Color(229, 231, 235));
        btnSeniores.setText("Seniores");
        btnSeniores.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSeniores.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSeniores.addActionListener(this::btnSenioresActionPerformed);

        btnSub_20.setBackground(new java.awt.Color(229, 231, 235));
        btnSub_20.setText("Sub-20");
        btnSub_20.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSub_20.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSub_20.addActionListener(this::btnSub_20ActionPerformed);

        btnSub_17.setBackground(new java.awt.Color(229, 231, 235));
        btnSub_17.setText("Sub-17");
        btnSub_17.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSub_17.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSub_17.addActionListener(this::btnSub_17ActionPerformed);

        btnTodos.setBackground(new java.awt.Color(229, 231, 235));
        btnTodos.setText("Todos");
        btnTodos.setEffectColor(new java.awt.Color(255, 255, 255));
        btnTodos.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnTodos.addActionListener(this::btnTodosActionPerformed);

        javax.swing.GroupLayout panelTagsLayout = new javax.swing.GroupLayout(panelTags);
        panelTags.setLayout(panelTagsLayout);
        panelTagsLayout.setHorizontalGroup(
            panelTagsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTagsLayout.createSequentialGroup()
                .addContainerGap(91, Short.MAX_VALUE)
                .addComponent(btnTodos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnEscolinha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSub_13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSub_15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSub_17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSub_20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSeniores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );
        panelTagsLayout.setVerticalGroup(
            panelTagsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTagsLayout.createSequentialGroup()
                .addGap(0, 22, Short.MAX_VALUE)
                .addGroup(panelTagsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelTagsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnSub_17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSub_20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSeniores, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelTagsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(panelTagsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEscolinha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnTodos, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(btnSub_13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSub_15, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        javax.swing.GroupLayout panelDesignLayout = new javax.swing.GroupLayout(panelDesign);
        panelDesign.setLayout(panelDesignLayout);
        panelDesignLayout.setHorizontalGroup(
            panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDesignLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(panelDadosEquipaTécnica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(panelTags, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(javax.swing.GroupLayout.Alignment.CENTER, panelDesignLayout.createSequentialGroup()
                            .addComponent(panelDadosGerais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(panelFotoMembroTécnico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(13, 13, 13))
            .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelDesignLayout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(panelProcurar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        panelDesignLayout.setVerticalGroup(
            panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDesignLayout.createSequentialGroup()
                .addContainerGap(63, Short.MAX_VALUE)
                .addComponent(panelTags, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelFotoMembroTécnico, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelDadosGerais, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDadosEquipaTécnica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelDesignLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(panelProcurar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(746, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout panelCentralLayout = new javax.swing.GroupLayout(panelCentral);
        panelCentral.setLayout(panelCentralLayout);
        panelCentralLayout.setHorizontalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 744, Short.MAX_VALUE)
            .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelDesign, javax.swing.GroupLayout.PREFERRED_SIZE, 744, Short.MAX_VALUE))
        );
        panelCentralLayout.setVerticalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 916, Short.MAX_VALUE)
            .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelDesign, javax.swing.GroupLayout.DEFAULT_SIZE, 916, Short.MAX_VALUE))
        );

        sp.setViewportView(panelCentral);

        add(sp, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAtualizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAtualizarMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAtualizarMouseClicked

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed
        // TODO add your handling code here:
        Cad_equipa_tecnica_Bean cab = null;
        ImagensDao dao = new ImagensDao();
        Cad_equipa_tecnica_Dao cadao = new Cad_equipa_tecnica_Dao();
        TelaPrincipal frame = null;
        frame = new TelaPrincipal();
        frame.setIconImage(new ImageIcon(getClass().getResource("/imagens/Logo AKÁCIAS.FC pp.png")).getImage());

        // 🔥 Verifica seleção
        if (table.getSelectedRow() == -1) {
            Notification nt = new Notification(
                (JFrame) SwingUtilities.getWindowAncestor(this),
                Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione um membro primeiro!"
            );
            nt.showNotification();
            return;
        }

        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("AKC");
        fc.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fc.setAcceptAllFileFilterUsed(false);
        FileNameExtensionFilter fl = new FileNameExtensionFilter("Imagem JPEG (*.jpg)", "jpg");
        fc.setFileFilter(fl);

        int res = fc.showOpenDialog(this);

        if (res != JFileChooser.APPROVE_OPTION) return;

        File arquivo = fc.getSelectedFile();

        // 🔥 valida JPG
        if (!arquivo.getName().toLowerCase().endsWith(".jpg")) {
            JOptionPane.showMessageDialog(this, "Formato não suportado! Apenas JPEG.");
            return;
        }

        try {
            // 🔥 lê imagem corretamente
            BufferedImage img = ImageIO.read(arquivo);

            // 🔥 pega imagem REDIMENSIONADA
            BufferedImage imgFinal = ManipularImagem.redimensionarProporcional(img, 180, 180);

            // 🔥 pega jogador
            int idjogador = Integer.parseInt(table.getValueAt(table.getSelectedRow(), 1).toString());
            cab = dao.buscarFotoEquipaTecnica(idjogador);

            if (cab == null) {
                JOptionPane.showMessageDialog(this, "Membro não encontrado!");
                return;
            }

            // 🔥 salva imagem REDUZIDA (correto)
            //cab.setFoto(ManipularImagem.getImgBytes(imgFinal));
            // 🔥 comprime
            byte[] fotoBytes = getImgBytesComCompressao(imgFinal, 0.8f);

            // 🔥 salvar
            cab.setFoto(fotoBytes);
            cadao.Atualizar(cab);

            // JOptionPane.showMessageDialog(this, "Foto atualizada com sucesso!");

            Notification nt = new Notification(
                (JFrame) SwingUtilities.getWindowAncestor(this),
                Notification.Type.INFO,
                Notification.Location.CENTER,
                "Foto atualizada com sucesso!!"
            );
            nt.showNotification();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
            ex.printStackTrace();
        }
    }//GEN-LAST:event_btnAtualizarActionPerformed

    private void lblProcurarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProcurarMouseClicked
        // TODO add your handling code here:
        if(txtProcurar.getText().equals("")){
            try {
                Listar();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

        } else {

            try {
                buscarResult(txtProcurar.getText());
            } catch (SQLException ex) {
                System.getLogger(Janela_Pesquisa_Equipa_Tecnica.class.getName()).log(Level.ERROR, (String) null, ex);
            }

        }
    }//GEN-LAST:event_lblProcurarMouseClicked

    private void lblProcurarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProcurarMouseEntered
        // TODO add your handling code here:
        lblProcurar.setOpaque(false);
        lblProcurar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblProcurar.setForeground(new Color(0,120,215));
    }//GEN-LAST:event_lblProcurarMouseEntered

    private void lblProcurarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProcurarMouseExited
        // TODO add your handling code here:
        lblProcurar.setOpaque(false);
        lblProcurar.setForeground(Color.BLACK);
    }//GEN-LAST:event_lblProcurarMouseExited

    private void lblDeletarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDeletarMouseClicked
        // TODO add your handling code here:

        Cad_equipa_tecnica_Dao esdao = new Cad_equipa_tecnica_Dao();
        TelaPrincipal frame = new TelaPrincipal();

        table.getModel().addTableModelListener(e -> {

            int row = e.getFirstRow();
            int column = e.getColumn();

            if (column == 0) {

                Boolean marcado = (Boolean) table.getValueAt(row, 0);

                if (marcado) {
                    table.addRowSelectionInterval(row, row);
                } else {
                    table.removeRowSelectionInterval(row, row);
                }
            }

        });

        boolean temSelecionado = false;

        for (int i = 0; i < table.getRowCount(); i++) {

            Boolean marcado = (Boolean) table.getValueAt(i, 0);

            if (marcado != null && marcado) {
                temSelecionado = true;
                break;
            }
        }

        if (temSelecionado) {

            int opcao = JOptionPane.showConfirmDialog(
                null,
                "Deseja deletar membros(s) selecionado(s)?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION
            );

            if (opcao == JOptionPane.YES_OPTION) {

                try {

                    for (int i = 0; i < table.getRowCount(); i++) {

                        Boolean marcado = (Boolean) table.getValueAt(i, 0);

                        if (marcado != null && marcado) {

                            Cad_equipa_tecnica_Bean esc = new Cad_equipa_tecnica_Bean();

                            esc.setNomecompleto((String) table.getValueAt(i, 1));

                            esdao.delete(esc);
                        }
                    }

                    Notification nt = new Notification(frame, Notification.Type.SUCCESS,
                        Notification.Location.CENTER, "Membro(s) deletado(s)!");
                    nt.showNotification();

                    Listar();

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

        } else {

            //JOptionPane.showMessageDialog(null, "Nenhum jogador selecionado!");

            int opcao = JOptionPane.showConfirmDialog(
                null,
                "Deseja excluir todos os membros?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION
            );

            if (opcao == JOptionPane.YES_OPTION) {

                try {
                    deleteTodos();
                } catch (SQLException ex) {
                    System.getLogger(Janela_Pesquisa_Equipa_Tecnica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }

                Notification nt = new Notification(frame, Notification.Type.SUCCESS,
                    Notification.Location.CENTER, "Jogadores deletados!");
                nt.showNotification();

                try {
                    Listar();
                } catch (SQLException ex) {
                    System.getLogger(Janela_Pesquisa_Equipa_Tecnica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
                
                limparCamposDadosPessoais();
                
            }
        }


    }//GEN-LAST:event_lblDeletarMouseClicked

    private void lblDeletarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDeletarMouseEntered
        // TODO add your handling code here:
        lblDeletar.setOpaque(false);
        lblDeletar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblDeletar.setForeground(new Color(0,120,215));
    }//GEN-LAST:event_lblDeletarMouseEntered

    private void lblDeletarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDeletarMouseExited
        // TODO add your handling code here:
        lblDeletar.setOpaque(false);
        lblDeletar.setForeground(Color.BLACK);
    }//GEN-LAST:event_lblDeletarMouseExited

    private void txtProcurarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtProcurarMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProcurarMouseClicked

    private void txtProcurarMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtProcurarMouseReleased
        // TODO add your handling code here:
        /*String fMaiuscula = StringUtils.capitalize(txtProcurar.getText());
        txtProcurar.setText(fMaiuscula);*/
        /* try {
            buscarResult(fMaiuscula);
        } catch (SQLException ex) {
            Logger.getLogger(Janela_Pesquisa.class.getName()).log(Level.SEVERE, null, ex);
        }*/
    }//GEN-LAST:event_txtProcurarMouseReleased

    private void txtProcurarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtProcurarKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

            String nome = txtProcurar.getText();
            try {
                buscarResult(nome);

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            return;
        }

        if (evt.getKeyCode() == KeyEvent.VK_BACK_SPACE) {

            String nome = txtProcurar.getText();
            try {
                buscarResult(nome);
            } catch (SQLException ex) {
                System.getLogger(Janela_Pesquisa_Equipa_Tecnica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

        }
    }//GEN-LAST:event_txtProcurarKeyPressed

    private void txtProcurarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtProcurarKeyReleased
        // TODO add your handling code here:

        String text = txtProcurar.getText().trim();

        if (text.isEmpty()) {

            lblIconeFechar.setIcon(null);

        } else {

            try {
                buscarResult(text);
            } catch (SQLException ex) {
                System.getLogger(Janela_Pesquisa_Equipa_Tecnica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

            lblIconeFechar.setIcon(new FlatSVGIcon(getClass().getResource("/icon/close_s.svg")
            ));
        }
    }//GEN-LAST:event_txtProcurarKeyReleased

    private void lblIconeFecharMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblIconeFecharMouseClicked
        // TODO add your handling code here:
        lblIconeFechar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        //limparCamposDadosPessoais();
        txtProcurar.setText("");
        lblIconeFechar.setIcon(null);
    }//GEN-LAST:event_lblIconeFecharMouseClicked

    private void lblIconeFecharMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblIconeFecharMouseEntered
        // TODO add your handling code here:
        // lblIconeFechar.setOpaque(true);
        lblIconeFechar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblIconeFechar.setForeground(new Color(0,120,215));
    }//GEN-LAST:event_lblIconeFecharMouseEntered

    private void lblIconeFecharMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblIconeFecharMouseExited
        // TODO add your handling code here:
        //lblIconeFechar.setOpaque(false);
        lblIconeFechar.setForeground(Color.BLACK);
    }//GEN-LAST:event_lblIconeFecharMouseExited

    private void lblPesquisaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPesquisaMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_lblPesquisaMouseClicked

    private void lblPesquisaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPesquisaMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_lblPesquisaMouseEntered

    private void lblPesquisaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPesquisaMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_lblPesquisaMouseExited

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        // TODO add your handling code here:
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rst = null;

        try {
            conn = ConnectionFactory.getConnection();

            if (table.getSelectedRow() != -1) {

                //txtProcurar.setText(table.getValueAt(table.getSelectedRow(), 1).toString());
                int idjogador = Integer.parseInt(table.getValueAt(table.getSelectedRow(), 1).toString());
                //String nome = txtProcurar.getText();

                stmt = conn.prepareStatement(
                    "SELECT id, epoca, bi, contrato, foto FROM tbl_cad_equipa_tecnica WHERE id = ?"
                );

                stmt.setInt(1, idjogador);
                rst = stmt.executeQuery();

                if (rst.next()) {

                    // ID
                    lblID.setText(String.valueOf(rst.getInt("id")));

                    // Época
                    lblEpoca.setText(rst.getString("epoca"));

                    // FOTO ✅
                    fotoAtual = rst.getBytes("foto");

                    BufferedImage img = ImageIO.read(new ByteArrayInputStream(fotoAtual));

                    redimensionarImagemHQ(
                    img,
                    180,
                    180
                );
                    lblFoto.setIcon(new ImageIcon(fotoAtual));

                    // PDF (BI)
                    byte[] pdfBytes = rst.getBytes("bi");

                    if (pdfBytes != null && pdfBytes.length > 0) {

                        File arquivoTemp = File.createTempFile("bilhete_", ".pdf");

                        try (FileOutputStream fos = new FileOutputStream(arquivoTemp)) {
                            fos.write(pdfBytes);
                        }

                        txtBilhete.setText(arquivoTemp.getAbsolutePath());

                    } else {

                        txtBilhete.setText("Sem BI");
                        //JOptionPane.showMessageDialog(null, "Jogador não possui BI!");

                    }
                    
                    // PDF (CONTRATO)
                    byte[] pdfcontratoBytes = rst.getBytes("contrato");

                    if (pdfcontratoBytes != null && pdfcontratoBytes.length > 0) {

                        File arquivoTemp = File.createTempFile("contrato_", ".pdf");

                        try (FileOutputStream fos = new FileOutputStream(arquivoTemp)) {
                            fos.write(pdfcontratoBytes);
                        }

                        txtContrato.setText(arquivoTemp.getAbsolutePath());

                    } else {

                        txtContrato.setText("Sem Contrato");
                        //JOptionPane.showMessageDialog(null, "Jogador não possui Contrato!");

                    }
                }
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(null, "Erro ao buscar dados!\nErro: " + ex.getMessage());
            ex.printStackTrace();

        } finally {

            ConnectionFactory.closeConnection(conn, stmt);

        }
    }//GEN-LAST:event_tableMouseClicked

    private void btnEscolinhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEscolinhaActionPerformed
        // TODO add your handling code here:
      
    }//GEN-LAST:event_btnEscolinhaActionPerformed

    private void btnSub_13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSub_13ActionPerformed
        // TODO add your handling code here:
    
    }//GEN-LAST:event_btnSub_13ActionPerformed

    private void btnSub_15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSub_15ActionPerformed
        // TODO add your handling code here:
      
    }//GEN-LAST:event_btnSub_15ActionPerformed

    private void btnSenioresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSenioresActionPerformed
        // TODO add your handling code here:
     

    }//GEN-LAST:event_btnSenioresActionPerformed

    private void btnSub_20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSub_20ActionPerformed
        // TODO add your handling code here:
    

    }//GEN-LAST:event_btnSub_20ActionPerformed

    private void btnSub_17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSub_17ActionPerformed
        // TODO add your handling code here:
     

    }//GEN-LAST:event_btnSub_17ActionPerformed

    private void btnTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosActionPerformed
      
    }//GEN-LAST:event_btnTodosActionPerformed

    private void btnVerArquivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerArquivoActionPerformed
        // TODO add your handling code here:
        abrirPDF();
    }//GEN-LAST:event_btnVerArquivoActionPerformed

    private void btnVerArquivoContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerArquivoContratoActionPerformed
        // TODO add your handling code here:
        abrirPDFContrato();
    }//GEN-LAST:event_btnVerArquivoContratoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private buttonGradient.ButtonGradient btnAtualizar;
    private controle.ButtonBadges btnEscolinha;
    private controle.ButtonBadges btnSeniores;
    private controle.ButtonBadges btnSub_13;
    private controle.ButtonBadges btnSub_15;
    private controle.ButtonBadges btnSub_17;
    private controle.ButtonBadges btnSub_20;
    private controle.ButtonBadges btnTodos;
    private javax.swing.JButton btnVerArquivo;
    private javax.swing.JButton btnVerArquivoContrato;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel lblCadastro_Equipa_Técnica;
    private javax.swing.JLabel lblDeletar;
    private javax.swing.JLabel lblEpoca;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JLabel lblID;
    private javax.swing.JLabel lblIconeFechar;
    private javax.swing.JLabel lblPesquisa;
    private javax.swing.JLabel lblProcurar;
    private javax.swing.JLabel lblTituloEpoca;
    private javax.swing.JPanel panelCentral;
    private JPanelRounder.PanelRound panelDadosEquipaTécnica;
    private JPanelRounder.PanelRound panelDadosGerais;
    private javax.swing.JPanel panelDesign;
    private JPanelRounder.PanelRound panelFotoMembroTécnico;
    private JPanelRounder.PanelRound panelProcurar;
    private JPanelRounder.PanelRound panelRound2;
    private javax.swing.JPanel panelTags;
    private javax.swing.JPanel panelTopo;
    private javax.swing.JScrollPane sp;
    private javax.swing.JScrollPane spTable;
    private controle.Table table;
    private textfield.CampoTexto txtBilhete;
    private textfield.CampoTexto txtContrato;
    private controle.SearchText txtProcurar;
    // End of variables declaration//GEN-END:variables
}
