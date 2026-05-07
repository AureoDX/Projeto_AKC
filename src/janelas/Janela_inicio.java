package janelas;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import conexaoBD.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import net.miginfocom.swing.MigLayout;


public class Janela_inicio extends javax.swing.JPanel {
    private MainForm main;
    public Janela_inicio() {
        initComponents();
        setOpaque(false);
        
        SwingUtilities.invokeLater(() -> {
        carregarDashboard();
        });
        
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
         
        panelCentral.setLayout(new MigLayout(
        "wrap 1, insets 20 20 20 20, fillx",
        "[left, grow]",
        "[]20[]"
        ));
        
        panelCentral.setOpaque(false);
        
        JLabel lblinicio = new JLabel("Início");
        lblinicio.setFont(new Font("Poppins", Font.BOLD, 24));
        
        panelCentral.add(lblinicio, "cell 0 0, align left top");      
    
        // PANEL TAGS
        panelTags.setLayout(new MigLayout(
        "insets 0, align center, gap 10", // 🔥 centraliza tudo
        "[]10[]10[]10[]10[]10[]",  // botões com espaçamento
        "[]"
        ));
       
        panelTags.add(btnTodos, "h 50!");       
        panelTags.add(btnEscolinha, "h 50!");
        panelTags.add(btnSub_13, "h 50!");
        panelTags.add(btnSub_15, "h 50!");
        panelTags.add(btnSub_17, "h 50!");
        panelTags.add(btnSub_20, "h 50!");
        panelTags.add(btnSeniores, "h 50!");
        
        panelCentral.add(panelTags, "center, growx, wmin 300, wmax 900");
        panelTags.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
        
         // =========================
        // PANEL DOS CARDS
        // =========================
        JPanel panelLinhaCards = new JPanel();

        panelLinhaCards.setOpaque(false);

        panelLinhaCards.setLayout(new MigLayout(
            "insets 0, gap 15, fillx",
            "[grow, fill][grow, fill]", // 🔥 2 colunas
            "[][]"
        ));

        // =========================
        // TAMANHO PADRÃO
        // =========================
        Dimension tamanhoCard = new Dimension(250, 180);

        Card_Cadastro_Jogadores.setPreferredSize(tamanhoCard);
        Card_Equipe_Técnica.setPreferredSize(tamanhoCard);
        Card_Torneio.setPreferredSize(tamanhoCard);
        Card_Provincial.setPreferredSize(tamanhoCard);

        // =========================
        // CARDS
        // =========================
        panelLinhaCards.add(Card_Cadastro_Jogadores, "center, w min(100%,700px)");
        panelLinhaCards.add(Card_Equipe_Técnica, "w min(100%,700px), wrap");

        panelLinhaCards.add(Card_Torneio, "center, w min(100%,700px)");
        panelLinhaCards.add(Card_Provincial, "center, w min(100%,700px)");

        // =========================
        // ADD NO PANEL CENTRAL
        // =========================
        panelCentral.add(panelLinhaCards,"growx, wmin 300, wmax 900, gaptop 20");
        
        // COLORIR OS CARDS COLOR E GRADIENT
        
        // CARD CADASTRO JOGADORES
        
        Card_Cadastro_Jogadores.setBackground(new Color(255, 255, 255));
        Card_Cadastro_Jogadores.setGradientColor(new Color(255, 255, 255));
        
        // CARD EQUIPE TÉCNICA
        
        Card_Equipe_Técnica.setBackground(new Color(255, 255, 255));
        Card_Equipe_Técnica.setGradientColor(new Color(255, 255, 255));
          
        // CARD TORNEIO
        
        Card_Torneio.setBackground(new Color(255, 255, 255));
        Card_Torneio.setGradientColor(new Color(255, 255, 255));
        
        // CARD CONVOCADOS
        
        Card_Provincial.setBackground(new Color(255, 255, 255));
        Card_Provincial.setGradientColor(new Color(255, 255, 255));
        
        //==============================================================
        
        // CARD REDONDO
        
        Card_Redondo_Jogadores.setBackground(new Color(46, 95, 223));
        Card_Redondo_Jogadores.setGradientColor(new Color(44, 98, 225));
        
        // CARD EQUIPE TÉCNICA
        
        Card_Redondo_Staff.setBackground(new Color(99, 99, 217));
        Card_Redondo_Staff.setGradientColor(new Color(98, 98, 220));
          
        // CARD TORNEIO
        
        Card_Redondo_Torneio.setBackground(new Color(254, 159, 67));
        Card_Redondo_Torneio.setGradientColor(new Color(253, 159, 66));
        
        // CARD CONVOCADOS
        
        Card_Redondo_Provincial.setBackground(new Color(79, 171, 123));
        Card_Redondo_Provincial.setGradientColor(new Color(78, 172, 123));
        
        atualizarTotalJogadores("Todos");
        atualizarTotalEquipe("Todos");
        atualizarTotalConvocados("Todos");
        atualizarTotalConvocadosTorneio("Todos");
        
        criarCardJogadores();
        criarCardStaff();
        criarCardTorneio();
        criarCardProvincial();
        
        lblTotal_Cadastro.setForeground(new Color(75, 85, 99)); // cor padrão
        lblTotal_Cadastro.setFont(new Font("Poppins", Font.BOLD, 24));
        
        lblTotal_Equipe.setForeground(new Color(75, 85, 99)); // cor padrão
        lblTotal_Equipe.setFont(new Font("Poppins", Font.BOLD, 24));
        
        lblTotal_Torneio.setForeground(new Color(75, 85, 99)); // cor padrão
        lblTotal_Torneio.setFont(new Font("Poppins", Font.BOLD, 24));
        
        lblTotal_Convocados.setForeground(new Color(75, 85, 99)); // cor padrão
        lblTotal_Convocados.setFont(new Font("Poppins", Font.BOLD, 24));
        
        selecionarBotao(btnTodos);
        
        configurarBotoesFiltro();
        
        Card_Cadastro_Jogadores.setRoundTopLeft(10);
        Card_Cadastro_Jogadores.setRoundTopRight(10);
        Card_Cadastro_Jogadores.setRoundBottomLeft(10);
        Card_Cadastro_Jogadores.setRoundBottomRight(10);
        
        Card_Equipe_Técnica.setRoundTopLeft(10);
        Card_Equipe_Técnica.setRoundTopRight(10);
        Card_Equipe_Técnica.setRoundBottomLeft(10);
        Card_Equipe_Técnica.setRoundBottomRight(10);
        
        Card_Torneio.setRoundTopLeft(10);
        Card_Torneio.setRoundTopRight(10);
        Card_Torneio.setRoundBottomLeft(10);
        Card_Torneio.setRoundBottomRight(10);
        
        Card_Provincial.setRoundTopLeft(10);
        Card_Provincial.setRoundTopRight(10);
        Card_Provincial.setRoundBottomLeft(10);
        Card_Provincial.setRoundBottomRight(10);
        
        // CARD REDONDO ==========================
        
        Card_Redondo_Jogadores.setRoundTopLeft(50);
        Card_Redondo_Jogadores.setRoundTopRight(50);
        Card_Redondo_Jogadores.setRoundBottomLeft(50);
        Card_Redondo_Jogadores.setRoundBottomRight(50);
        
        Card_Redondo_Staff.setRoundTopLeft(50);
        Card_Redondo_Staff.setRoundTopRight(50);
        Card_Redondo_Staff.setRoundBottomLeft(50);
        Card_Redondo_Staff.setRoundBottomRight(50);
        
        Card_Redondo_Torneio.setRoundTopLeft(50);
        Card_Redondo_Torneio.setRoundTopRight(50);
        Card_Redondo_Torneio.setRoundBottomLeft(50);
        Card_Redondo_Torneio.setRoundBottomRight(50);
        
        Card_Redondo_Provincial.setRoundTopLeft(50);
        Card_Redondo_Provincial.setRoundTopRight(50);
        Card_Redondo_Provincial.setRoundBottomLeft(50);
        Card_Redondo_Provincial.setRoundBottomRight(50);
        
    }
    
  
    
    private void atualizarTotalJogadores(String escalao) {

    int total = 0;

    String sql = escalao.equalsIgnoreCase("Todos")
            ? "SELECT COUNT(*) AS total FROM tbl_cad_jogadores"
            : "SELECT COUNT(*) AS total FROM tbl_cad_jogadores WHERE escalao = ? COLLATE NOCASE";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        if (!escalao.equalsIgnoreCase("Todos")) {
            stmt.setString(1, escalao);
        }

        try (ResultSet rst = stmt.executeQuery()) {
            if (rst.next()) {
                total = rst.getInt("total");
            }
        }

        lblTotal_Cadastro.setText(String.valueOf(total));

    } catch (SQLException ex) {
        ex.printStackTrace();
    }
}
    
  private void atualizarTotalEquipe(String escalao) {

    int total = 0;

    String sql = escalao.equalsIgnoreCase("Todos")
            ? "SELECT COUNT(*) AS total FROM tbl_cad_equipa_tecnica"
            : "SELECT COUNT(*) AS total FROM tbl_cad_equipa_tecnica WHERE escalao = ? COLLATE NOCASE";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        if (!escalao.equalsIgnoreCase("Todos")) {
            stmt.setString(1, escalao);
        }

        try (ResultSet rst = stmt.executeQuery()) {
            if (rst.next()) {
                total = rst.getInt("total");
            }
        }

        lblTotal_Equipe.setText(String.valueOf(total));

    } catch (SQLException ex) {
        ex.printStackTrace();
    }
}
    
   private void atualizarTotalConvocados(String escalao) {

    int total = 0;

    String sql = escalao.equalsIgnoreCase("Todos")
            ? "SELECT COUNT(*) AS total FROM tbl_cad_provincial"
            : "SELECT COUNT(*) AS total FROM tbl_cad_provincial WHERE escalao = ? COLLATE NOCASE";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        if (!escalao.equalsIgnoreCase("Todos")) {
            stmt.setString(1, escalao);
        }

        try (ResultSet rst = stmt.executeQuery()) {
            if (rst.next()) {
                total = rst.getInt("total");
            }
        }

        lblTotal_Convocados.setText(String.valueOf(total));

    } catch (SQLException ex) {
        ex.printStackTrace();
    }
}
   
   private void atualizarTotalConvocadosTorneio(String escalao) {

    int total = 0;

    String sql = escalao.equalsIgnoreCase("Todos")
            ? "SELECT COUNT(*) AS total FROM tbl_cad_torneio"
            : "SELECT COUNT(*) AS total FROM tbl_cad_torneio WHERE escalao = ? COLLATE NOCASE";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        if (!escalao.equalsIgnoreCase("Todos")) {
            stmt.setString(1, escalao);
        }

        try (ResultSet rst = stmt.executeQuery()) {
            if (rst.next()) {
                total = rst.getInt("total");
            }
        }

        lblTotal_Torneio.setText(String.valueOf(total));

    } catch (SQLException ex) {
        ex.printStackTrace();
    }
}
   private void carregarDashboard() {

    new SwingWorker<Void, Void>() {

        @Override
        protected Void doInBackground() {

            atualizarTotalJogadores("Todos");
            atualizarTotalEquipe("Todos");
            atualizarTotalConvocados("Todos");
            atualizarTotalConvocadosTorneio("Todos");

            return null;
        }

    }.execute();
}
    
    private void configurarBotoesFiltro() {

    configurarBotaoFiltro(btnEscolinha, "Escolinha");
    configurarBotaoFiltro(btnSub_13, "Sub-13");
    configurarBotaoFiltro(btnSub_15, "Sub-15");
    configurarBotaoFiltro(btnSeniores, "Seniores");
    configurarBotaoFiltro(btnSub_20, "Sub-20");
    configurarBotaoFiltro(btnSub_17, "Sub-17");
    configurarBotaoFiltro(btnTodos, "Todos");
}
    private void configurarBotaoFiltro(JButton btn, String categoria) {

    btn.addActionListener(e -> {

        selecionarBotao(btn);

        atualizarTotalJogadores(categoria);
        atualizarTotalEquipe(categoria);
        atualizarTotalConvocados(categoria);
        atualizarTotalConvocadosTorneio(categoria);

    });
    }
    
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
    
    public void abrirCadastroJogador() throws SQLException, ParseException {
  
            
    main.showForm(new Teste_Cadastro_Jogadores());                
                      
    }
    
     private JLabel Título(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(75, 85, 99)); // cor padrão
    label.setFont(new Font("Poppins", Font.BOLD, 19));
    return label;
    }
     private JLabel subTítulo(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(190, 195, 205)); // cor padrão
    label.setFont(new Font("Poppins", Font.BOLD, 15));
    return label;
    }
    
     private JSeparator criarSeparador() {
    JSeparator s = new JSeparator();
    s.setPreferredSize(new Dimension(1, 1));
    s.setForeground(new Color(220, 220, 220));
    return s;
    }
  
  private void criarCardJogadores() {

    Card_Cadastro_Jogadores.removeAll();

    // 🔥 aumenta espaço horizontal entre colunas
    Card_Cadastro_Jogadores.setLayout(new MigLayout(
        "insets 18, fillx, gap 30",
        "[100!][grow]",
        "[grow]"
    ));

    // =========================
    // CARD REDONDO ÍCONE
    // =========================
    Card_Redondo_Jogadores.removeAll();

    Card_Redondo_Jogadores.setLayout(new MigLayout(
        "insets 0, align center center",
        "[grow]",
        "[grow]"
    ));

    Dimension tamanhoCirculo = new Dimension(100, 100);

    Card_Redondo_Jogadores.setPreferredSize(tamanhoCirculo);
    Card_Redondo_Jogadores.setMinimumSize(tamanhoCirculo);
    Card_Redondo_Jogadores.setMaximumSize(tamanhoCirculo);

    Card_Redondo_Jogadores.setOpaque(false);

    // =========================
    // SVG ICON
    // =========================
    FlatSVGIcon iconJogador = new FlatSVGIcon(
        "icons_inicio/jogadores.svg",
        32,
        32
    );

    JLabel lblIcon = new JLabel(iconJogador);

    Card_Redondo_Jogadores.add(lblIcon, "align center center");

    // =========================
    // PAINEL TEXTO
    // =========================
    JPanel panelTexto = new JPanel();

    panelTexto.setOpaque(false);

    panelTexto.setLayout(new MigLayout(
        "wrap 1, insets 0, gap 5",
        "[left]"
    ));

    panelTexto.add(lblTotal_Cadastro, "align left");
    panelTexto.add(Título("Jogadores"), "align left, wrap");
    panelTexto.add(subTítulo("Plantel activo"), "align center, gaptop 2");
    
    Card_Cadastro_Jogadores.add(panelTexto);

    // =========================
    // ADD COMPONENTES
    // =========================
    Card_Cadastro_Jogadores.add(
        Card_Redondo_Jogadores,
        "align left center"
    );

    Card_Cadastro_Jogadores.add(
        panelTexto,
        "growx, align left center"
    );

    Card_Cadastro_Jogadores.revalidate();
    Card_Cadastro_Jogadores.repaint();
    }
  
  private void criarCardStaff() {

    Card_Equipe_Técnica.removeAll();

    // 🔥 aumenta espaço horizontal entre colunas
    Card_Equipe_Técnica.setLayout(new MigLayout(
        "insets 18, fillx, gap 30",
        "[100!][grow]",
        "[grow]"
    ));

    // =========================
    // CARD REDONDO ÍCONE
    // =========================
    Card_Redondo_Staff.removeAll();

    Card_Redondo_Staff.setLayout(new MigLayout(
        "insets 0, align center center",
        "[grow]",
        "[grow]"
    ));

    Dimension tamanhoCirculo = new Dimension(100, 100);

    Card_Redondo_Staff.setPreferredSize(tamanhoCirculo);
    Card_Redondo_Staff.setMinimumSize(tamanhoCirculo);
    Card_Redondo_Staff.setMaximumSize(tamanhoCirculo);

    Card_Redondo_Staff.setOpaque(false);

    // =========================
    // SVG ICON
    // =========================
    FlatSVGIcon iconJogador = new FlatSVGIcon(
        "icons_inicio/staff.svg",
        32,
        32
    );

    JLabel lblIcon = new JLabel(iconJogador);

    Card_Redondo_Staff.add(lblIcon, "align center center");

    // =========================
    // PAINEL TEXTO
    // =========================
    JPanel panelTexto = new JPanel();

    panelTexto.setOpaque(false);

    panelTexto.setLayout(new MigLayout(
        "wrap 1, insets 0, gap 5",
        "[left]"
    ));

    panelTexto.add(lblTotal_Equipe, "align left");
    panelTexto.add(Título("Staff"), "align left, wrap");
    panelTexto.add(subTítulo("Membros da Equipa"), "align center, gaptop 2");
    
    Card_Equipe_Técnica.add(panelTexto);

    // =========================
    // ADD COMPONENTES
    // =========================
    Card_Equipe_Técnica.add(
        Card_Redondo_Staff,
        "align left center"
    );

    Card_Equipe_Técnica.add(
        panelTexto,
        "growx, align left center"
    );

    Card_Equipe_Técnica.revalidate();
    Card_Equipe_Técnica.repaint();
    }
  
  private void criarCardTorneio() {

    Card_Torneio.removeAll();

    // 🔥 aumenta espaço horizontal entre colunas
    Card_Torneio.setLayout(new MigLayout(
        "insets 18, fillx, gap 30",
        "[100!][grow]",
        "[grow]"
    ));

    // =========================
    // CARD REDONDO ÍCONE
    // =========================
    Card_Redondo_Torneio.removeAll();

    Card_Redondo_Torneio.setLayout(new MigLayout(
        "insets 0, align center center",
        "[grow]",
        "[grow]"
    ));

    Dimension tamanhoCirculo = new Dimension(100, 100);

    Card_Redondo_Torneio.setPreferredSize(tamanhoCirculo);
    Card_Redondo_Torneio.setMinimumSize(tamanhoCirculo);
    Card_Redondo_Torneio.setMaximumSize(tamanhoCirculo);

    Card_Redondo_Torneio.setOpaque(false);

    // =========================
    // SVG ICON
    // =========================
    FlatSVGIcon iconJogador = new FlatSVGIcon(
        "icons_inicio/torneio.svg",
        32,
        32
    );

    JLabel lblIcon = new JLabel(iconJogador);

    Card_Redondo_Torneio.add(lblIcon, "align center center");

    // =========================
    // PAINEL TEXTO
    // =========================
    JPanel panelTexto = new JPanel();

    panelTexto.setOpaque(false);

    panelTexto.setLayout(new MigLayout(
        "wrap 1, insets 0, gap 5",
        "[left]"
    ));

    panelTexto.add(lblTotal_Torneio, "align left");
    panelTexto.add(Título("Torneio"), "align left, wrap");
    panelTexto.add(subTítulo("Convocados"), "align center, gaptop 2");
    
    Card_Torneio.add(panelTexto);

    // =========================
    // ADD COMPONENTES
    // =========================
    Card_Torneio.add(
        Card_Redondo_Torneio,
        "align left center"
    );

    Card_Torneio.add(
        panelTexto,
        "growx, align left center"
    );

    Card_Torneio.revalidate();
    Card_Torneio.repaint();
    }
  
  private void criarCardProvincial() {

    Card_Provincial.removeAll();

    // 🔥 aumenta espaço horizontal entre colunas
    Card_Provincial.setLayout(new MigLayout(
        "insets 18, fillx, gap 30",
        "[100!][grow]",
        "[grow]"
    ));

    // =========================
    // CARD REDONDO ÍCONE
    // =========================
    Card_Redondo_Provincial.removeAll();

    Card_Redondo_Provincial.setLayout(new MigLayout(
        "insets 0, align center center",
        "[grow]",
        "[grow]"
    ));

    Dimension tamanhoCirculo = new Dimension(100, 100);

    Card_Redondo_Provincial.setPreferredSize(tamanhoCirculo);
    Card_Redondo_Provincial.setMinimumSize(tamanhoCirculo);
    Card_Redondo_Provincial.setMaximumSize(tamanhoCirculo);

    Card_Redondo_Provincial.setOpaque(false);

    // =========================
    // SVG ICON
    // =========================
    FlatSVGIcon iconJogador = new FlatSVGIcon(
        "icons_inicio/provincial.svg",
        32,
        32
    );

    JLabel lblIcon = new JLabel(iconJogador);

    Card_Redondo_Provincial.add(lblIcon, "align center center");

    // =========================
    // PAINEL TEXTO
    // =========================
    JPanel panelTexto = new JPanel();

    panelTexto.setOpaque(false);

    panelTexto.setLayout(new MigLayout(
        "wrap 1, insets 0, gap 5",
        "[left]"
    ));

    panelTexto.add(lblTotal_Convocados, "align left");
    panelTexto.add(Título("Provincial"), "align left, wrap");
    panelTexto.add(subTítulo("Convocados"), "align center, gaptop 2");
    
    Card_Provincial.add(panelTexto);

    // =========================
    // ADD COMPONENTES
    // =========================
    Card_Provincial.add(
        Card_Redondo_Provincial,
        "align left center"
    );

    Card_Provincial.add(
        panelTexto,
        "growx, align left center"
    );

    Card_Provincial.revalidate();
    Card_Provincial.repaint();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelCentral = new javax.swing.JPanel();
        panelTags = new javax.swing.JPanel();
        btnEscolinha = new controle.ButtonBadges();
        btnSub_13 = new controle.ButtonBadges();
        btnSub_15 = new controle.ButtonBadges();
        btnSeniores = new controle.ButtonBadges();
        btnSub_20 = new controle.ButtonBadges();
        btnSub_17 = new controle.ButtonBadges();
        btnTodos = new controle.ButtonBadges();
        Card_Equipe_Técnica = new JPanelRounder.PanelRound();
        lblTotal_Equipe = new javax.swing.JLabel();
        Card_Redondo_Staff = new JPanelRounder.PanelRound();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Card_Provincial = new JPanelRounder.PanelRound();
        lblTotal_Convocados = new javax.swing.JLabel();
        Card_Redondo_Provincial = new JPanelRounder.PanelRound();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        Card_Torneio = new JPanelRounder.PanelRound();
        lblTotal_Torneio = new javax.swing.JLabel();
        Card_Redondo_Torneio = new JPanelRounder.PanelRound();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        Card_Cadastro_Jogadores = new JPanelRounder.PanelRound();
        jLabel3 = new javax.swing.JLabel();
        lblTotal_Cadastro = new javax.swing.JLabel();
        Card_Redondo_Jogadores = new JPanelRounder.PanelRound();
        jLabel1 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(204, 204, 204));
        setLayout(new java.awt.BorderLayout());

        panelTags.setOpaque(false);

        btnEscolinha.setBackground(new java.awt.Color(229, 231, 235));
        btnEscolinha.setText("Escolinha");
        btnEscolinha.setEffectColor(new java.awt.Color(255, 255, 255));
        btnEscolinha.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEscolinha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEscolinhaActionPerformed(evt);
            }
        });

        btnSub_13.setBackground(new java.awt.Color(229, 231, 235));
        btnSub_13.setText("Sub-13");
        btnSub_13.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSub_13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSub_13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSub_13ActionPerformed(evt);
            }
        });

        btnSub_15.setBackground(new java.awt.Color(229, 231, 235));
        btnSub_15.setText("Sub-15");
        btnSub_15.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSub_15.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSub_15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSub_15ActionPerformed(evt);
            }
        });

        btnSeniores.setBackground(new java.awt.Color(229, 231, 235));
        btnSeniores.setText("Seniores");
        btnSeniores.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSeniores.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSeniores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSenioresActionPerformed(evt);
            }
        });

        btnSub_20.setBackground(new java.awt.Color(229, 231, 235));
        btnSub_20.setText("Sub-20");
        btnSub_20.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSub_20.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSub_20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSub_20ActionPerformed(evt);
            }
        });

        btnSub_17.setBackground(new java.awt.Color(229, 231, 235));
        btnSub_17.setText("Sub-17");
        btnSub_17.setEffectColor(new java.awt.Color(255, 255, 255));
        btnSub_17.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSub_17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSub_17ActionPerformed(evt);
            }
        });

        btnTodos.setBackground(new java.awt.Color(229, 231, 235));
        btnTodos.setText("Todos");
        btnTodos.setEffectColor(new java.awt.Color(255, 255, 255));
        btnTodos.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelTagsLayout = new javax.swing.GroupLayout(panelTags);
        panelTags.setLayout(panelTagsLayout);
        panelTagsLayout.setHorizontalGroup(
            panelTagsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTagsLayout.createSequentialGroup()
                .addContainerGap(124, Short.MAX_VALUE)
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
                        .addComponent(btnTodos, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSub_13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSub_15, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnEscolinha, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        lblTotal_Equipe.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTotal_Equipe.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_inicio/user.png"))); // NOI18N

        javax.swing.GroupLayout Card_Redondo_StaffLayout = new javax.swing.GroupLayout(Card_Redondo_Staff);
        Card_Redondo_Staff.setLayout(Card_Redondo_StaffLayout);
        Card_Redondo_StaffLayout.setHorizontalGroup(
            Card_Redondo_StaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Redondo_StaffLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Card_Redondo_StaffLayout.setVerticalGroup(
            Card_Redondo_StaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Redondo_StaffLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Jogadores");

        javax.swing.GroupLayout Card_Equipe_TécnicaLayout = new javax.swing.GroupLayout(Card_Equipe_Técnica);
        Card_Equipe_Técnica.setLayout(Card_Equipe_TécnicaLayout);
        Card_Equipe_TécnicaLayout.setHorizontalGroup(
            Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(Card_Redondo_Staff, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblTotal_Equipe, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel4)))
                .addGap(6, 6, 6))
        );
        Card_Equipe_TécnicaLayout.setVerticalGroup(
            Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                .addGroup(Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(lblTotal_Equipe)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4))
                    .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(Card_Redondo_Staff, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblTotal_Convocados.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N

        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_inicio/user.png"))); // NOI18N

        javax.swing.GroupLayout Card_Redondo_ProvincialLayout = new javax.swing.GroupLayout(Card_Redondo_Provincial);
        Card_Redondo_Provincial.setLayout(Card_Redondo_ProvincialLayout);
        Card_Redondo_ProvincialLayout.setHorizontalGroup(
            Card_Redondo_ProvincialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Redondo_ProvincialLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Card_Redondo_ProvincialLayout.setVerticalGroup(
            Card_Redondo_ProvincialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Redondo_ProvincialLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setText("Jogadores");

        javax.swing.GroupLayout Card_ProvincialLayout = new javax.swing.GroupLayout(Card_Provincial);
        Card_Provincial.setLayout(Card_ProvincialLayout);
        Card_ProvincialLayout.setHorizontalGroup(
            Card_ProvincialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_ProvincialLayout.createSequentialGroup()
                .addContainerGap(131, Short.MAX_VALUE)
                .addComponent(lblTotal_Convocados, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65))
            .addGroup(Card_ProvincialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(Card_ProvincialLayout.createSequentialGroup()
                    .addGap(25, 25, 25)
                    .addComponent(Card_Redondo_Provincial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(3, 3, 3)
                    .addComponent(jLabel8)
                    .addContainerGap(25, Short.MAX_VALUE)))
        );
        Card_ProvincialLayout.setVerticalGroup(
            Card_ProvincialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_ProvincialLayout.createSequentialGroup()
                .addContainerGap(84, Short.MAX_VALUE)
                .addComponent(lblTotal_Convocados, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(79, 79, 79))
            .addGroup(Card_ProvincialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(Card_ProvincialLayout.createSequentialGroup()
                    .addGap(36, 36, 36)
                    .addGroup(Card_ProvincialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(Card_ProvincialLayout.createSequentialGroup()
                            .addGap(66, 66, 66)
                            .addComponent(jLabel8))
                        .addComponent(Card_Redondo_Provincial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(36, Short.MAX_VALUE)))
        );

        lblTotal_Torneio.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_inicio/user.png"))); // NOI18N

        javax.swing.GroupLayout Card_Redondo_TorneioLayout = new javax.swing.GroupLayout(Card_Redondo_Torneio);
        Card_Redondo_Torneio.setLayout(Card_Redondo_TorneioLayout);
        Card_Redondo_TorneioLayout.setHorizontalGroup(
            Card_Redondo_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Redondo_TorneioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Card_Redondo_TorneioLayout.setVerticalGroup(
            Card_Redondo_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Redondo_TorneioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Jogadores");

        javax.swing.GroupLayout Card_TorneioLayout = new javax.swing.GroupLayout(Card_Torneio);
        Card_Torneio.setLayout(Card_TorneioLayout);
        Card_TorneioLayout.setHorizontalGroup(
            Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_TorneioLayout.createSequentialGroup()
                .addContainerGap(116, Short.MAX_VALUE)
                .addComponent(lblTotal_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(Card_TorneioLayout.createSequentialGroup()
                    .addGap(5, 5, 5)
                    .addComponent(Card_Redondo_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(3, 3, 3)
                    .addComponent(jLabel6)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        Card_TorneioLayout.setVerticalGroup(
            Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_TorneioLayout.createSequentialGroup()
                .addContainerGap(85, Short.MAX_VALUE)
                .addComponent(lblTotal_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(76, 76, 76))
            .addGroup(Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(Card_TorneioLayout.createSequentialGroup()
                    .addGap(36, 36, 36)
                    .addGroup(Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(Card_TorneioLayout.createSequentialGroup()
                            .addGap(66, 66, 66)
                            .addComponent(jLabel6))
                        .addComponent(Card_Redondo_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(36, Short.MAX_VALUE)))
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Jogadores");

        lblTotal_Cadastro.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_inicio/user.png"))); // NOI18N

        javax.swing.GroupLayout Card_Redondo_JogadoresLayout = new javax.swing.GroupLayout(Card_Redondo_Jogadores);
        Card_Redondo_Jogadores.setLayout(Card_Redondo_JogadoresLayout);
        Card_Redondo_JogadoresLayout.setHorizontalGroup(
            Card_Redondo_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Redondo_JogadoresLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Card_Redondo_JogadoresLayout.setVerticalGroup(
            Card_Redondo_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Redondo_JogadoresLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout Card_Cadastro_JogadoresLayout = new javax.swing.GroupLayout(Card_Cadastro_Jogadores);
        Card_Cadastro_Jogadores.setLayout(Card_Cadastro_JogadoresLayout);
        Card_Cadastro_JogadoresLayout.setHorizontalGroup(
            Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Cadastro_JogadoresLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Card_Redondo_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTotal_Cadastro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(44, 44, 44))
        );
        Card_Cadastro_JogadoresLayout.setVerticalGroup(
            Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Cadastro_JogadoresLayout.createSequentialGroup()
                .addGroup(Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Card_Cadastro_JogadoresLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(Card_Redondo_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_Cadastro_JogadoresLayout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblTotal_Cadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(43, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelCentralLayout = new javax.swing.GroupLayout(panelCentral);
        panelCentral.setLayout(panelCentralLayout);
        panelCentralLayout.setHorizontalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCentralLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Card_Cadastro_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(Card_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Card_Equipe_Técnica, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Card_Provincial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(128, 128, 128))
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addComponent(panelTags, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        panelCentralLayout.setVerticalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(panelTags, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Card_Equipe_Técnica, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Card_Cadastro_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Card_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card_Provincial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        add(panelCentral, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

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
        // TODO add your handling code here:
       
    }//GEN-LAST:event_btnTodosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JPanelRounder.PanelRound Card_Cadastro_Jogadores;
    private JPanelRounder.PanelRound Card_Equipe_Técnica;
    private JPanelRounder.PanelRound Card_Provincial;
    private JPanelRounder.PanelRound Card_Redondo_Jogadores;
    private JPanelRounder.PanelRound Card_Redondo_Provincial;
    private JPanelRounder.PanelRound Card_Redondo_Staff;
    private JPanelRounder.PanelRound Card_Redondo_Torneio;
    private JPanelRounder.PanelRound Card_Torneio;
    private controle.ButtonBadges btnEscolinha;
    private controle.ButtonBadges btnSeniores;
    private controle.ButtonBadges btnSub_13;
    private controle.ButtonBadges btnSub_15;
    private controle.ButtonBadges btnSub_17;
    private controle.ButtonBadges btnSub_20;
    private controle.ButtonBadges btnTodos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel lblTotal_Cadastro;
    private javax.swing.JLabel lblTotal_Convocados;
    private javax.swing.JLabel lblTotal_Equipe;
    private javax.swing.JLabel lblTotal_Torneio;
    private javax.swing.JPanel panelCentral;
    private javax.swing.JPanel panelTags;
    // End of variables declaration//GEN-END:variables
}
