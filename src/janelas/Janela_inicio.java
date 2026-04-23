package janelas;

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
        "wrap 1, insets 0, align center top", // 🔥 1 coluna, tudo centralizado
        "[min(100%,900px), center]",         // largura limitada e central
        "[]30[]"                             // duas linhas com espaçamento
        ));
        
        panelCentral.setOpaque(false);
        
        // PANEL CARD PRINCIPAL
        String campo = "w min(100%,900px)";
       panelCard_Principal.setLayout(new MigLayout(
       "wrap 2, insets 10, gap 10, align center",
       "[grow, fill][grow, fill]",
       "[]20[]0[]"
       ));
       
        panelCard_Principal.setBackground(Color.WHITE);
        panelCard_Principal.setGradientColor(Color.WHITE);
       
        panelCentral.add(subTítulo("Início"), "growx");
        panelCentral.add(panelTags, "growx, alignx center, gap top 0");
        panelCentral.add(panelCard_Principal, "grow, align center, gapy 40");

        // ADICIONANDO COMPONENTES
        panelCard_Principal.add(Card_Cadastro_Jogadores, campo);
        panelCard_Principal.add(Card_Equipe_Técnica, campo);
        //panelCard_Principal.add(Card_Pesquise_e_Busca, "h 150!, grow");

        //panelCard_Principal.add(Card_Provincial, "h 150!, grow");
        panelCard_Principal.add(Card_Torneio, campo);
        panelCard_Principal.add(Card_Convocados, campo);
        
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
        
        panelTags.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
        
        // COLORIR OS CARDS COLOR E GRADIENT
        
        // CARD CADASTRO JOGADORES
        
        Card_Cadastro_Jogadores.setBackground(new Color(45, 59, 90));
        Card_Cadastro_Jogadores.setGradientColor(new Color(45, 59, 100));
        
        // CARD EQUIPE TÉCNICA
        
        Card_Equipe_Técnica.setBackground(new Color(45, 59, 120));
        Card_Equipe_Técnica.setGradientColor(new Color(45, 59, 130));
          
        // CARD TORNEIO
        
        Card_Torneio.setBackground(new Color(45, 59, 90));
        Card_Torneio.setGradientColor(new Color(45, 59, 100));
        
        // CARD CONVOCADOS
        
        Card_Convocados.setBackground(new Color(45, 59, 120));
        Card_Convocados.setGradientColor(new Color(45, 59, 130));
        
        
        // BOTÃO CARD CADASTRO JOGADORES
        
        btnCad_Jogadores.setBackground(new Color(252, 206, 146));
        btnCad_Jogadores.setForeground(new Color(255, 255, 255));
        //btnCad_Jogadores.setFont(new Font("Poppins", Font.BOLD, 18));
        
        criarCard();
        atualizarTotalJogadores("Todos");
        atualizarTotalEquipe("Todos");
        atualizarTotalConvocados("Todos");
        
        lblTotal_Cadastro.setForeground(new Color(255, 255, 255)); // cor padrão
        lblTotal_Cadastro.setFont(new Font("Poppins", Font.BOLD, 32));
        
        lblTotal_Equipe.setForeground(new Color(255, 255, 255)); // cor padrão
        lblTotal_Equipe.setFont(new Font("Poppins", Font.BOLD, 32));
        
        lblTotal_Torneio.setForeground(new Color(255, 255, 255)); // cor padrão
        lblTotal_Torneio.setFont(new Font("Poppins", Font.BOLD, 32));
        
        lblTotal_Convocados.setForeground(new Color(255, 255, 255)); // cor padrão
        lblTotal_Convocados.setFont(new Font("Poppins", Font.BOLD, 32));
        
        selecionarBotao(btnTodos);
        
       // botãoTags();
        configurarBotoesFiltro();
        
        Card_Cadastro_Jogadores.setRoundTopLeft(0);
        Card_Cadastro_Jogadores.setRoundTopRight(25);
        Card_Cadastro_Jogadores.setRoundBottomLeft(25);
        Card_Cadastro_Jogadores.setRoundBottomRight(0);
        
        Card_Equipe_Técnica.setRoundTopLeft(0);
        Card_Equipe_Técnica.setRoundTopRight(25);
        Card_Equipe_Técnica.setRoundBottomLeft(25);
        Card_Equipe_Técnica.setRoundBottomRight(0);
        
        Card_Torneio.setRoundTopLeft(0);
        Card_Torneio.setRoundTopRight(25);
        Card_Torneio.setRoundBottomLeft(25);
        Card_Torneio.setRoundBottomRight(0);
        
        Card_Convocados.setRoundTopLeft(0);
        Card_Convocados.setRoundTopRight(25);
        Card_Convocados.setRoundBottomLeft(25);
        Card_Convocados.setRoundBottomRight(0);
        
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
   private void carregarDashboard() {

    new SwingWorker<Void, Void>() {

        @Override
        protected Void doInBackground() {

            atualizarTotalJogadores("Todos");
            atualizarTotalEquipe("Todos");
            atualizarTotalConvocados("Todos");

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

    });
    }
    
    private void botãoTags() {
        // ESCOLINHA
        
        btnEscolinha.addActionListener(e -> {
        selecionarBotao(btnEscolinha);
        btnEscolinha.setEffectColor(new Color(45, 59, 90));
        atualizarTotalJogadores("Escolinha");
        });
        
        btnEscolinha.addActionListener(e -> {
        selecionarBotao(btnEscolinha);
        atualizarTotalEquipe("Escolinha");
        });
        
        btnEscolinha.addActionListener(e -> {
        selecionarBotao(btnEscolinha);
        atualizarTotalConvocados("Escolinha");
        });
        //-------------------------------------
        // SUB-13
        
         btnSub_13.addActionListener(e -> {
        selecionarBotao(btnSub_13);
        atualizarTotalJogadores("Sub-13");
        });
        
        btnSub_13.addActionListener(e -> {
        selecionarBotao(btnSub_13);
        atualizarTotalEquipe("Sub-13");
        });
        
        btnSub_13.addActionListener(e -> {
        selecionarBotao(btnSub_13);
        atualizarTotalConvocados("Sub-13");
        });
        //------------------------------------
        // SUB-15
        
        btnSub_15.addActionListener(e -> {
        selecionarBotao(btnSub_15);
        atualizarTotalJogadores("Sub-15");
        });
        
        btnSub_15.addActionListener(e -> {
        selecionarBotao(btnSub_15);
        atualizarTotalEquipe("Sub-15");
        });
        
        btnSub_15.addActionListener(e -> {
        selecionarBotao(btnSub_15);
        atualizarTotalConvocados("Sub-15");
        });
        //------------------------------------
        
        // SENIORES
                      
        btnSeniores.addActionListener(e -> {
        selecionarBotao(btnSeniores);
        atualizarTotalJogadores("Seniores");
        });
        
        btnSeniores.addActionListener(e -> {
        selecionarBotao(btnSeniores);
        atualizarTotalEquipe("Seniores");
        });
        
        btnSeniores.addActionListener(e -> {
        selecionarBotao(btnSeniores);
        atualizarTotalConvocados("Seniores");
        });
        //------------------------------------
        // SUB-20
        
        btnSub_20.addActionListener(e -> {
        selecionarBotao(btnSub_20);
        atualizarTotalJogadores("Sub-20");
        });
        
        btnSub_20.addActionListener(e -> {
        selecionarBotao(btnSub_20);
        atualizarTotalEquipe("Sub-20");
        });
        
        btnSub_20.addActionListener(e -> {
        selecionarBotao(btnSub_20);
        atualizarTotalConvocados("Sub-20");
        });
        //---------------------------------
        // SUB-17
        
        btnSub_17.addActionListener(e -> {
        selecionarBotao(btnSub_17);
        atualizarTotalJogadores("Sub-17");
        });
        
        btnSub_17.addActionListener(e -> {
        selecionarBotao(btnSub_17);
        atualizarTotalEquipe("Sub-17");
        });
        
        btnSub_17.addActionListener(e -> {
        selecionarBotao(btnSub_17);
        atualizarTotalConvocados("Sub-17");
        });
        //---------------------------------
        // TODOS
        
         btnTodos.addActionListener(e -> {
        selecionarBotao(btnTodos);
        atualizarTotalJogadores("Todos");
        });
        
        btnTodos.addActionListener(e -> {
        selecionarBotao(btnTodos);
        atualizarTotalEquipe("Todos");
        });
        
        btnTodos.addActionListener(e -> {
        selecionarBotao(btnTodos);
        atualizarTotalConvocados("Todos");
        });
}
    private void selecionarBotao(JButton botaoSelecionado) {
        
    btnTodos.setForeground(new Color(255, 255, 255));
    btnTodos.setBackground(Color.LIGHT_GRAY);
    
    btnEscolinha.setForeground(new Color(255, 255, 255));
    btnEscolinha.setBackground(Color.LIGHT_GRAY);
    
    btnSub_13.setForeground(new Color(255, 255, 255));
    btnSub_13.setBackground(Color.LIGHT_GRAY);
    
    btnSub_15.setForeground(new Color(255, 255, 255));
    btnSub_15.setBackground(Color.LIGHT_GRAY);
    
    btnSub_17.setForeground(new Color(255, 255, 255));
    btnSub_17.setBackground(Color.LIGHT_GRAY);
    
    btnSub_20.setForeground(new Color(255, 255, 255));
    btnSub_20.setBackground(Color.LIGHT_GRAY);
    
    btnSeniores.setForeground(new Color(255, 255, 255));
    btnSeniores.setBackground(Color.LIGHT_GRAY);

    botaoSelecionado.setBackground(new Color(45, 59, 90)); // azul ativo
}
    
    public void abrirCadastroJogador() throws SQLException, ParseException {
  
            
    main.showForm(new Teste_Cadastro_Jogadores());                
                      
    }
    
     private JLabel Título(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(255, 255, 255)); // cor padrão
    label.setFont(new Font("Poppins", Font.BOLD, 24));
    return label;
}
     private JLabel subTítulo(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(31, 41, 55)); // cor padrão
    label.setFont(new Font("Poppins", Font.PLAIN, 24));
    return label;
    }
    
     private JSeparator criarSeparador() {
    JSeparator s = new JSeparator();
    s.setPreferredSize(new Dimension(1, 1));
    s.setForeground(new Color(220, 220, 220));
    return s;
    }
    
    private void criarCard () {

     // PANEL CARD CADASTRO DOS JOGADORES
    // =========================
    Card_Cadastro_Jogadores.removeAll();

    Card_Cadastro_Jogadores.setLayout(new MigLayout(
        "wrap 2, insets 10, gap 10",
        "[80!][grow]",   // 🔥 imagem menor (80px)
        "[][][]"         
    ));

    // 🔥 Ajustar tamanho da imagem
    lblFoto_Cadastro_Jogadores.setPreferredSize(new Dimension(80, 70));

    // FOTO (lado esquerdo)
    Card_Cadastro_Jogadores.add(lblFoto_Cadastro_Jogadores, "spany 2, aligny center");

    // TÍTULO
    //Card_Cadastro_Jogadores.add(Título(""), "align left");
    Card_Cadastro_Jogadores.add(lblTotal_Cadastro, "align left");
    Card_Cadastro_Jogadores.add(Título("Jogadores"), "align left");

    // SUBTÍTULO (mais próximo do título)
    //Card_Cadastro_Jogadores.add(Título("de Jogadores"), "align left, gaptop -5");
    
    
    //Card_Cadastro_Jogadores.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 BOTÃO ocupando toda largura
    //Card_Cadastro_Jogadores.add(btnCad_Jogadores, "span 2, growx, h 40!");

    Card_Cadastro_Jogadores.revalidate();
    Card_Cadastro_Jogadores.repaint();
    
     // PANEL CARD EQUIPE TÉCNICA
    // =========================
    Card_Equipe_Técnica.removeAll();

    Card_Equipe_Técnica.setLayout(new MigLayout(
        "wrap 2, insets 10, gap 10",
        "[80!][grow]",   // 🔥 imagem menor (80px)
        "[][][]"         
    ));

    // 🔥 Ajustar tamanho da imagem
    lblFoto_Equipe_Técnica.setPreferredSize(new Dimension(80, 70));

    // FOTO (lado esquerdo)
    Card_Equipe_Técnica.add(lblFoto_Equipe_Técnica, "spany 2, aligny center");

    // TÍTULO
    Card_Equipe_Técnica.add(lblTotal_Equipe, "align left");
    Card_Equipe_Técnica.add(Título("Staff"), "align left");

    // SUBTÍTULO (mais próximo do título)
   /* Card_Equipe_Técnica.add(Título("Técnica"), "align center, gaptop -5");
    Card_Equipe_Técnica.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 BOTÃO ocupando toda largura
    Card_Equipe_Técnica.add(btnEquipe_Técnica, "span 2, growx, h 40!");*/

    Card_Equipe_Técnica.revalidate();
    Card_Equipe_Técnica.repaint();
    
     // PANEL CARD PESQUISE E BUSCA
    // =========================
    /*Card_Pesquise_e_Busca.removeAll();

    Card_Pesquise_e_Busca.setLayout(new MigLayout(
        "wrap 2, insets 10, gap 10",
        "[80!][grow]",   // 🔥 imagem menor (80px)
        "[][][]"         
    ));

    // 🔥 Ajustar tamanho da imagem
    lblFoto_Pesquise_e_Busca.setPreferredSize(new Dimension(80, 70));

    // FOTO (lado esquerdo)
    Card_Pesquise_e_Busca.add(lblFoto_Pesquise_e_Busca, "spany 2, aligny center");

    // TÍTULO
    Card_Pesquise_e_Busca.add(Título("Pesquise"), "align left, gapbottom 0");

    // SUBTÍTULO (mais próximo do título)
    Card_Pesquise_e_Busca.add(Título("E Busca"), "align left, gaptop -5");
    Card_Pesquise_e_Busca.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 BOTÃO ocupando toda largura
    Card_Pesquise_e_Busca.add(comboPesquise, "span 2, growx, h 40!");

    Card_Pesquise_e_Busca.revalidate();
    Card_Pesquise_e_Busca.repaint();*/
    
     // PANEL CARD CAMPEONATO PROVINCIAL
    // =========================
    /*Card_Provincial.removeAll();

    Card_Provincial.setLayout(new MigLayout(
        "wrap 2, insets 10, gap 10",
        "[80!][grow]",   // 🔥 imagem menor (80px)
        "[][][]"         
    ));

    // 🔥 Ajustar tamanho da imagem
    lblFoto_Provincial.setPreferredSize(new Dimension(80, 70));

    // FOTO (lado esquerdo)
    Card_Provincial.add(lblFoto_Provincial, "spany 2, aligny center");

    // TÍTULO
    Card_Provincial.add(Título("Campeonato"), "align left, gapbottom 0");

    // SUBTÍTULO (mais próximo do título)
    Card_Provincial.add(Título("Provincial"), "align left, gaptop -5");
    Card_Provincial.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 BOTÃO ocupando toda largura
    Card_Provincial.add(btnProvincial, "span 2, growx, h 40!");

    Card_Provincial.revalidate();
    Card_Provincial.repaint();*/
    
     // PANEL CARD TORNEIO
    // =========================
    Card_Torneio.removeAll();

    Card_Torneio.setLayout(new MigLayout(
        "wrap 2, insets 10, gap 10",
        "[80!][grow]",   // 🔥 imagem menor (80px)
        "[][][]"         
    ));

    // 🔥 Ajustar tamanho da imagem
    lblFoto_Torneio.setPreferredSize(new Dimension(80, 70));

    // FOTO (lado esquerdo)
    Card_Torneio.add(lblFoto_Torneio, "spany 2, aligny center");

    // TÍTULO
    Card_Torneio.add(lblTotal_Torneio, "span 2, align left");
    Card_Torneio.add(Título("Torneio"), "align left, gapbottom 0");
    /*Card_Torneio.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 BOTÃO ocupando toda largura
    Card_Torneio.add(btnTorneio, "span 2, growx, h 40!");*/

    Card_Torneio.revalidate();
    Card_Torneio.repaint();
    
     // PANEL CARD CONVOCADOS
    // =========================
    Card_Convocados.removeAll();

    Card_Convocados.setLayout(new MigLayout(
        "wrap 2, insets 10, gap 10",
        "[80!][grow]",   // 🔥 imagem menor (80px)
        "[][][]"         
    ));

    // 🔥 Ajustar tamanho da imagem
    lblFoto_Convocados.setPreferredSize(new Dimension(80, 70));

    // FOTO (lado esquerdo)
    Card_Convocados.add(lblFoto_Convocados, "spany 2, aligny center");

    // TÍTULO
    Card_Convocados.add(lblTotal_Convocados, "span 2, align left");
    Card_Convocados.add(Título("Convocados"), "align left, gapbottom 0");
   /* Card_Convocados.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 BOTÃO ocupando toda largura
    Card_Convocados.add(btnConvocados, "span 2, growx, h 40!");*/

    Card_Convocados.revalidate();
    Card_Convocados.repaint();


}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelCentral = new javax.swing.JPanel();
        panelCard_Principal = new JPanelRounder.PanelRound();
        Card_Cadastro_Jogadores = new JPanelRounder.PanelRound();
        lblFoto_Cadastro_Jogadores = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnCad_Jogadores = new javax.swing.JButton();
        lblTotal_Cadastro = new javax.swing.JLabel();
        Card_Equipe_Técnica = new JPanelRounder.PanelRound();
        lblFoto_Equipe_Técnica = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblTotal_Equipe = new javax.swing.JLabel();
        btnEquipe_Técnica = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        Card_Torneio = new JPanelRounder.PanelRound();
        lblFoto_Torneio = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnTorneio = new javax.swing.JButton();
        lblTotal_Torneio = new javax.swing.JLabel();
        Card_Convocados = new JPanelRounder.PanelRound();
        lblFoto_Convocados = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        btnConvocados = new javax.swing.JButton();
        lblTotal_Convocados = new javax.swing.JLabel();
        panelTags = new javax.swing.JPanel();
        btnEscolinha = new controle.ButtonBadges();
        btnSub_13 = new controle.ButtonBadges();
        btnSub_15 = new controle.ButtonBadges();
        btnSeniores = new controle.ButtonBadges();
        btnSub_20 = new controle.ButtonBadges();
        btnSub_17 = new controle.ButtonBadges();
        btnTodos = new controle.ButtonBadges();

        setBackground(new java.awt.Color(204, 204, 204));
        setLayout(new java.awt.BorderLayout());

        panelCard_Principal.setPreferredSize(new java.awt.Dimension(238, 24));

        lblFoto_Cadastro_Jogadores.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblFoto_Cadastro_Jogadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_inicio/football-player.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("Cadastro");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("de Jogadores");

        btnCad_Jogadores.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCad_Jogadores.setText("Registre os  Jogadores");
        btnCad_Jogadores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCad_JogadoresActionPerformed(evt);
            }
        });

        lblTotal_Cadastro.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        javax.swing.GroupLayout Card_Cadastro_JogadoresLayout = new javax.swing.GroupLayout(Card_Cadastro_Jogadores);
        Card_Cadastro_Jogadores.setLayout(Card_Cadastro_JogadoresLayout);
        Card_Cadastro_JogadoresLayout.setHorizontalGroup(
            Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_Cadastro_JogadoresLayout.createSequentialGroup()
                .addGroup(Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnCad_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(Card_Cadastro_JogadoresLayout.createSequentialGroup()
                        .addComponent(lblFoto_Cadastro_Jogadores)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblTotal_Cadastro, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        Card_Cadastro_JogadoresLayout.setVerticalGroup(
            Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Cadastro_JogadoresLayout.createSequentialGroup()
                .addGroup(Card_Cadastro_JogadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFoto_Cadastro_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(Card_Cadastro_JogadoresLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(10, 10, 10)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotal_Cadastro)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCad_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblFoto_Equipe_Técnica.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblFoto_Equipe_Técnica.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_inicio/whistle.png"))); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Equipe");

        lblTotal_Equipe.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTotal_Equipe.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btnEquipe_Técnica.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEquipe_Técnica.setText("Cadastro da Equipe Técnica");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Técnica");

        javax.swing.GroupLayout Card_Equipe_TécnicaLayout = new javax.swing.GroupLayout(Card_Equipe_Técnica);
        Card_Equipe_Técnica.setLayout(Card_Equipe_TécnicaLayout);
        Card_Equipe_TécnicaLayout.setHorizontalGroup(
            Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_Equipe_TécnicaLayout.createSequentialGroup()
                .addComponent(btnEquipe_Técnica, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                .addComponent(lblFoto_Equipe_Técnica)
                .addGap(18, 18, 18)
                .addGroup(Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTotal_Equipe, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_Equipe_TécnicaLayout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        Card_Equipe_TécnicaLayout.setVerticalGroup(
            Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                .addGroup(Card_Equipe_TécnicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFoto_Equipe_Técnica, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(Card_Equipe_TécnicaLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotal_Equipe)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEquipe_Técnica, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblFoto_Torneio.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblFoto_Torneio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_inicio/trophy.png"))); // NOI18N

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel11.setText("Torneio");

        btnTorneio.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTorneio.setText("Registre os  Jogadores");

        lblTotal_Torneio.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N

        javax.swing.GroupLayout Card_TorneioLayout = new javax.swing.GroupLayout(Card_Torneio);
        Card_Torneio.setLayout(Card_TorneioLayout);
        Card_TorneioLayout.setHorizontalGroup(
            Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_TorneioLayout.createSequentialGroup()
                .addGroup(Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnTorneio, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(Card_TorneioLayout.createSequentialGroup()
                        .addComponent(lblFoto_Torneio)
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotal_Torneio, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        Card_TorneioLayout.setVerticalGroup(
            Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_TorneioLayout.createSequentialGroup()
                .addGroup(Card_TorneioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFoto_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(Card_TorneioLayout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotal_Torneio)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTorneio, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblFoto_Convocados.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblFoto_Convocados.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_inicio/checklist.png"))); // NOI18N

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel17.setText("Convocados");

        btnConvocados.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnConvocados.setText("Ver Convocados");

        lblTotal_Convocados.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N

        javax.swing.GroupLayout Card_ConvocadosLayout = new javax.swing.GroupLayout(Card_Convocados);
        Card_Convocados.setLayout(Card_ConvocadosLayout);
        Card_ConvocadosLayout.setHorizontalGroup(
            Card_ConvocadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_ConvocadosLayout.createSequentialGroup()
                .addGroup(Card_ConvocadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_ConvocadosLayout.createSequentialGroup()
                        .addComponent(lblFoto_Convocados)
                        .addGap(18, 18, 18)
                        .addGroup(Card_ConvocadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel17)
                            .addComponent(lblTotal_Convocados))
                        .addGap(0, 13, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_ConvocadosLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnConvocados, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        Card_ConvocadosLayout.setVerticalGroup(
            Card_ConvocadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_ConvocadosLayout.createSequentialGroup()
                .addGroup(Card_ConvocadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFoto_Convocados, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(Card_ConvocadosLayout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotal_Convocados)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnConvocados, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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

        javax.swing.GroupLayout panelCard_PrincipalLayout = new javax.swing.GroupLayout(panelCard_Principal);
        panelCard_Principal.setLayout(panelCard_PrincipalLayout);
        panelCard_PrincipalLayout.setHorizontalGroup(
            panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCard_PrincipalLayout.createSequentialGroup()
                .addGap(275, 275, 275)
                .addComponent(Card_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Card_Convocados, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelCard_PrincipalLayout.createSequentialGroup()
                .addGroup(panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelCard_PrincipalLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(panelTags, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelCard_PrincipalLayout.createSequentialGroup()
                        .addComponent(Card_Cadastro_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Card_Equipe_Técnica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelCard_PrincipalLayout.setVerticalGroup(
            panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCard_PrincipalLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(panelTags, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addGroup(panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Card_Equipe_Técnica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card_Cadastro_Jogadores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Card_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card_Convocados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23))
        );

        javax.swing.GroupLayout panelCentralLayout = new javax.swing.GroupLayout(panelCentral);
        panelCentral.setLayout(panelCentralLayout);
        panelCentralLayout.setHorizontalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addComponent(panelCard_Principal, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 5, Short.MAX_VALUE))
        );
        panelCentralLayout.setVerticalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelCard_Principal, javax.swing.GroupLayout.PREFERRED_SIZE, 578, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        add(panelCentral, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCad_JogadoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCad_JogadoresActionPerformed
     
    }//GEN-LAST:event_btnCad_JogadoresActionPerformed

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
    private JPanelRounder.PanelRound Card_Convocados;
    private JPanelRounder.PanelRound Card_Equipe_Técnica;
    private JPanelRounder.PanelRound Card_Torneio;
    private javax.swing.JButton btnCad_Jogadores;
    private javax.swing.JButton btnConvocados;
    private javax.swing.JButton btnEquipe_Técnica;
    private controle.ButtonBadges btnEscolinha;
    private controle.ButtonBadges btnSeniores;
    private controle.ButtonBadges btnSub_13;
    private controle.ButtonBadges btnSub_15;
    private controle.ButtonBadges btnSub_17;
    private controle.ButtonBadges btnSub_20;
    private controle.ButtonBadges btnTodos;
    private javax.swing.JButton btnTorneio;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel lblFoto_Cadastro_Jogadores;
    private javax.swing.JLabel lblFoto_Convocados;
    private javax.swing.JLabel lblFoto_Equipe_Técnica;
    private javax.swing.JLabel lblFoto_Torneio;
    private javax.swing.JLabel lblTotal_Cadastro;
    private javax.swing.JLabel lblTotal_Convocados;
    private javax.swing.JLabel lblTotal_Equipe;
    private javax.swing.JLabel lblTotal_Torneio;
    private JPanelRounder.PanelRound panelCard_Principal;
    private javax.swing.JPanel panelCentral;
    private javax.swing.JPanel panelTags;
    // End of variables declaration//GEN-END:variables
}
