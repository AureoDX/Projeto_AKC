
package janelas;

import Notification.Notification;
import UTIL.FotoPerfil;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.raven.chart.Chart;
import com.raven.chart.ModelChart;
import conexaoBD.ConnectionFactory;
import controle.ScrollBarCustom;
import controleDao.Cad_Provincial_Dao;
import controleDao.Cad_Torneio_Dao;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.Window;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.System.Logger.Level;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JViewport;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import modelo.Cad_Provincial_Bean;
import net.miginfocom.swing.MigLayout;
import org.springframework.util.StringUtils;
import java.sql.ResultSet;
import javax.imageio.ImageIO;
import javax.swing.JComponent;
import javax.swing.SwingUtilities;
import modelo.Cad_Torneio_Bean;
import visao.TelaPrincipal;

public class Janela_Convocado_Torneio extends javax.swing.JPanel {
    
    DefaultTableModel modelo;
    BufferedImage imagem;
    File arquivoSelecionado;
    FotoPerfil foto;
    private byte[] fotoAtual;
    private boolean[] linhasEditaveis;
    Chart chart = new Chart();
    
    public Janela_Convocado_Torneio() throws SQLException {
        initComponents();
        setOpaque(false); 
        
        // =========================
        // LISTENER (SEGURO)
        // =========================
        Window window = SwingUtilities.getWindowAncestor(panelCentral);
        if (window != null) {
            window.addComponentListener(new ComponentAdapter() {
                @Override
                public void componentResized(ComponentEvent e) {
                    SwingUtilities.invokeLater(() -> {
                        panelCentral.revalidate();
                        panelCentral.repaint();
                    });
                }
            });
        }


        // =========================
        // PANEL CENTRAL
        // =========================
        panelCentral.setLayout(new MigLayout(
            "insets 0, fill, align center top",
            "[grow]",
            "[grow]"
        ));
        panelCentral.setBackground(new Color(245, 247, 250));
        panelCentral.setOpaque(false);

        // 🔥 CORRIGIDO
        //panelCentral.add(panelDesign, "grow, push");


        // =========================
        // WRAPPERSCROLL
        // =========================
        JPanel wrapperScroll = new JPanel(new MigLayout(
            "insets 0, fill",
            "[grow]",
            "[grow]"
        ));
        wrapperScroll.setOpaque(false);
        
       lblPesquisa.setIcon(new FlatSVGIcon(getClass().getResource("/icon/procurar_small_s.svg")));
       lblProcurar.setIcon(new FlatSVGIcon(getClass().getResource("/icon/procurar_s.svg")));
       lblDeletar.setIcon(new FlatSVGIcon(getClass().getResource("/icon/delete_tudo_ss.svg")));


        // =========================
        // PANEL DESIGN
        // =========================
        panelDesign.setLayout(new MigLayout(
        "wrap 1, insets 0, fill",
        "[grow]",
        "[]10[]15[]15[]15[grow]"
        ));
        panelDesign.setBackground(new Color(245, 247, 250));
        panelDesign.setOpaque(false);


        // =========================
        // PANEL PROCURAR
        // =========================
        panelProcurar.setLayout(new MigLayout(
            "insets 5, fillx",
            "[left][grow][]",
            "[]"
        ));

        panelProcurar.add(lblPesquisa, "split 2");
        panelProcurar.add(txtProcurar, "growx");

        JPanel panelDireita = new JPanel(new MigLayout("insets 0", "[]5[]5[]", "[]"));
        panelDireita.setOpaque(false);

        panelDireita.add(lblIconeFechar);
        panelDireita.add(lblProcurar, " gap 15");
        panelDireita.add(lblDeletar, " gap 15");

        panelProcurar.add(panelDireita, "right");


        // =========================
        // ADD COMPONENTES
        // =========================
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
        
        // =========================
        // PANEL CONTEÚDO (RESPONSIVO)
        // =========================
        JPanel panelConteudo = new JPanel(new MigLayout(
            "wrap 2, gap 10 10, insets 0",
            "[250!][grow]",
            "[][grow][][grow]"
        ));
        panelConteudo.setOpaque(false);

        panelDesign.add(panelConteudo, "growx, growy, pushy");


        // 🔹 LINHA 1
        panelConteudo.add(panelFotodoJogador, "w 250!, growy");
        panelConteudo.add(panelCard_Principal, "w min(100%,900px)");


        // 🔹 LINHA 2
        panelConteudo.add(panelDadosGerais, "span 2, growx");


        // 🔹 LINHA 3 (CHART CONTROLADO)
        panelChart.setLayout(new MigLayout("insets 0, fill", "[grow]", "[grow]"));

        // 🔥 mantém controle sem travar layout
        panelChart.setMinimumSize(new Dimension(0, 200));
        panelChart.setPreferredSize(new Dimension(0, 250));

        chart = new Chart();
        panelChart.removeAll();
        panelChart.add(chart, "center");

        panelConteudo.add(panelChart, "span 2, growx, h 300!");


        // 🔹 LINHA 4
        panelConteudo.add(panelDadosJogador, "span 2, grow, push");

        table.setPreferredScrollableViewportSize(new Dimension(750, 370));
        table.setFillsViewportHeight(true);
        
        spTable.revalidate();
        spTable.repaint();
        panelDadosJogador.revalidate();
        panelDadosJogador.repaint();


        // =========================
        // FINAL
        // =========================
        wrapperScroll.add(panelDesign, "growx, pushx, w min(90%,900px)");
        
        
        criarPainelFormulario();

        // COLOR GRADIENT ----------------------
        // PANEL DADOS GERAIS -------------------
        
        panelDadosGerais.setBackground(Color.WHITE);
        panelDadosGerais.setGradientColor(Color.WHITE);
        
        // PANEL FOTO DO JOGADOR -----------------------
        
        panelFotodoJogador.setBackground(Color.WHITE);
        panelFotodoJogador.setGradientColor(Color.WHITE);
        
        panelRound2.setBackground(new Color(255, 255, 255));
        panelRound2.setGradientColor(new Color(255, 255, 255));
        
        // PANEL CARD PRINCIPAL -------------------------
        
        panelCard_Principal.setBackground(Color.WHITE);
        panelCard_Principal.setGradientColor(Color.WHITE);
        
        // CARD OFENSIVO --------------------------------
        
        Card_Ofensivo.setBackground(new Color(233, 239, 254));
        Card_Ofensivo.setGradientColor(new Color(233, 239, 254));
        
        // CARD DEFESA ---------------------------------
        
        Card_Defesa.setBackground(new Color(239, 233, 254));
        Card_Defesa.setGradientColor(new Color(239, 233, 254));
        
        // CARD DISCIPLINA ---------------------------------
        
        Card_Disciplina.setBackground(new Color(254, 235, 237));
        Card_Disciplina.setGradientColor(new Color(254, 235, 237));
        
        // CARD PASSES ---------------------------------
        
        Card_Passes.setBackground(new Color(239, 233, 253));
        Card_Passes.setGradientColor(new Color(239, 233, 253));
        
        // PANEL PROCURAR--------------------------------
        
        panelProcurar.setBackground(Color.WHITE);
        panelProcurar.setGradientColor(Color.WHITE);
        
        
        // PANELDADOS JOGADOR (TABELA)-------------------
        
        panelDadosJogador.setBackground(Color.WHITE);
        panelDadosJogador.setGradientColor(Color.WHITE);
        
        // PANEL CHART (GRÁFICO)---------------------------
        
        panelChart.setBackground(new Color(255, 255, 255));
        panelChart.setGradientColor(new Color(255, 255, 255));
        chart.setBackground(Color.WHITE);
        chart.setForeground(new Color(45, 59, 90));
       // -------------------------------------------------
        lblFoto.setHorizontalAlignment(JLabel.CENTER);
        lblFoto.setVerticalAlignment(JLabel.CENTER);
        //lblFoto.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 3));
        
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
            resetChart();
            estilizarLabels(
            lblGolos,
            lblAssis,
            lblRemates_Certos,
            lblRemates_Errados,
            lblPerdas,
            lblCruz_Certos,
            lblCruz_Errados,
            lblDuelos_Ganhos,
            lblDuelos_Perdidos,
            lblFalta_Cometidas,
            lblFaltas_Sofridas,
            lblAmarelos,
            lblVermelhos,
            lblOpt,       
            lblLicença,
            lblPasses_Certos,
            lblPasses_Errados
            
            );
            
            estilizarLabelsJogador(
                    
            lblPé_Dominante,
            lblPosição,
            lblNº_Camisa,
            lblConvocado,
            lblFoto_do_Jogador,
            lbl_Posição,
            lblPé,
            lblN_Camisa
            
            );
            
            criarPanelTopo();
            selecionarBotao(btnTodos);
            botãoTags();
    }
    
    private void resetChart() {
    panelChart.removeAll();

    chart = new Chart();

    panelChart.setLayout(new MigLayout(
        "insets 0, fill",
        "[grow]",
        "[grow]"
    ));

    panelChart.add(chart, "center"); // 🔥 centralizado

    panelChart.revalidate();
    panelChart.repaint();
    }
     
     private JLabel Título(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(45, 59, 100)); // cor padrão
    label.setFont(new Font("Poppins", Font.BOLD, 15));
    return label;
}
     private JLabel subTítulo(String texto) {
    JLabel label = new JLabel(texto);
    //label.setForeground(new Color(255, 255, 255)); // cor padrão
    label.setFont(new Font("Poppins", Font.BOLD, 13));
    return label;
    }
     
    private void estilizarLabels(JLabel... labels) {

    Font fonte = new Font("Poppins", Font.PLAIN, 14);
    Color cor = new Color(45, 59, 100);

    for (JLabel lbl : labels) {
        lbl.setFont(fonte);
        lbl.setForeground(cor);
    }
   
}
    private void estilizarLabelsJogador(JLabel... labels) {

    Font fonte = new Font("Poppins", Font.PLAIN, 14);

    for (JLabel lbl : labels) {
        lbl.setFont(fonte);
        lbl.setForeground(new Color(45, 59, 100));
    }
   
}
     
  private void carregarGraficoDoJogador(int id) {

    chart.clear();

    Cad_Torneio_Dao dao = new Cad_Torneio_Dao();
    Cad_Torneio_Bean j = dao.buscarJogadorGráfico(id);

    if (j != null) {

        // ✅ PEGAR NOME (STRING)
        String Performance = "Performance";

        /*if (nomeJogador == null || nomeJogador.isEmpty()) {
            nomeJogador = "Sem Nome";
        }*/


        // 🔹 SECÇÃO ESQUERDA (OFENSIVO)
        chart.addLegend("Golos", Color.BLUE, new Color(0, 153, 255));
        chart.addLegend("Assistências", Color.GREEN, new Color(0, 200, 150));
        chart.addLegend("Remates Certos", Color.YELLOW, new Color(221, 221, 0));
        chart.addLegend("Passes Certos", Color.ORANGE, new Color(255, 170, 0));
        chart.addLegend("Duelos Ganhos", Color.PINK, new Color(255, 80, 80));  
        
        // 🔸 SEPARADOR VISUAL (truque)
       // chart.addLegend(" ", new Color(240,240,240), new Color(241, 100, 120));

        // 🔥 VALORES (TEM QUE BATER COM AS LEGENDAS)
        double[] Valores1 = new double[]{
            // esquerda
            j.getGolo(),
            j.getAssis(),
            j.getPasse_certo(),
            j.getRemates_certos(),
            j.getDuelos_ganhos(),
            };     
       
        chart.addData(new ModelChart(Performance, Valores1));
        chart.start();
}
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

    // Nome do Torneio
    JPanel panelNomeTorneio = new JPanel(new MigLayout(
        "insets 0",
        "[][grow]",
        "[]"
    ));
    panelNomeTorneio.setOpaque(false);

    panelNomeTorneio.add(new JLabel("Nome do Torneio:"));
    panelNomeTorneio.add(txt_Nome_Torneio, "w 180!, h 38!");   

    // Época
    JPanel panelEpoca = new JPanel(new MigLayout(
        "insets 0",
        "[][grow]",
        "[]"
    ));
    panelEpoca.setOpaque(false);
    panelEpoca.add(jLabel1);
    panelEpoca.add(lblEpoca, "w 80!, h 35!");

    // adiciona lado a lado (direita)
    JPanel painelDireito = new JPanel(new MigLayout(
        "insets 0, gapx 20",
        "[][grow]",
        "[]"
    ));
    painelDireito.setOpaque(false);

    painelDireito.add(panelNomeTorneio);
    painelDireito.add(panelEpoca);

    panelTopo.add(painelDireito, "cell 2 0, align right");

    panelTopo.revalidate();
    panelTopo.repaint();
}
    
    private void criarPainelFormulario() {

    Dimension tamanho = new Dimension(0, 35);

    lblPosição.setPreferredSize(new Dimension(0, 20));
    txtLicença.setPreferredSize(tamanho);
    lblAnexarPDFLicença.setPreferredSize(new Dimension(120, 35));

    // =========================
    // PANEL IDENTIFICAÇÃO
    // =========================
    panelDadosGerais.removeAll();

    panelDadosGerais.setLayout(new MigLayout(
        "wrap 1, insets 10, gap 10",
        "[grow]"
    ));

    // TÍTULO
    panelDadosGerais.add(Título("Dados Gerais"));
    panelDadosGerais.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // LICENÇA
    panelDadosGerais.add(subTítulo("Licença"));

    // PAINEL PARA INPUT + BOTÃO NA MESMA LINHA
    JPanel linhadoc = new JPanel(new MigLayout(
        "insets 0, gap 10",
        "[grow][pref]"   // campo cresce | botão tamanho normal
    ));
    linhadoc.setOpaque(false);

    linhadoc.add(txtLicença, "growx");
    linhadoc.add(lblAnexarPDFLicença);

    // adiciona no painel principal
    panelDadosGerais.add(linhadoc, "growx");

    // =========================
    // REFRESH
    // =========================
    panelDadosGerais.revalidate();
    panelDadosGerais.repaint();
    
    // PANEL CARDS-----------------
    
    // =========================
// PANEL CARD PRINCIPAL
// =========================
    panelCard_Principal.removeAll();

        panelCard_Principal.setLayout(new MigLayout(
            "insets 3, gap 15 15, fillx",
            "[grow]",     // 👈 apenas UMA coluna
            "[][2!][grow]" // título, separador, cards
        ));

        // TÍTULO
        panelCard_Principal.add(Título("Estatísticas"), "align left, wrap");

        // SEPARADOR
        panelCard_Principal.add(criarSeparador(), "growx, h 2!, wrap");

        // =========================
        // PAINEL DOS CARDS
        // =========================
        JPanel panelCards = new JPanel(new MigLayout(
        "insets 5, gap 10, fill",
        "[grow, fill][grow, fill]",   // colunas iguais
        "[grow, fill][grow, fill]"    // linhas iguais
        ));
        panelCards.setOpaque(false);

        // tamanho
        /*Dimension tamanhoCard = new Dimension(195, 200);

        Card_Ofensivo.setPreferredSize(tamanhoCard);
        Card_Passes.setPreferredSize(tamanhoCard);
        Card_Defesa.setPreferredSize(tamanhoCard);
        Card_Disciplina.setPreferredSize(tamanhoCard);*/
        
        Dimension baseSize = new Dimension(190, 210);

        JComponent[] cards = {
            Card_Ofensivo,
            Card_Passes,
            Card_Defesa,
            Card_Disciplina
        };

        for (JComponent c : cards) {
            c.setPreferredSize(baseSize);
            c.setMinimumSize(new Dimension(190, 210)); // evita ficar pequeno demais
            c.setMaximumSize(new Dimension(500, 300)); // evita esticar demais
        }

        // CARDS
        panelCards.add(Card_Ofensivo, "grow");
        panelCards.add(Card_Passes, "grow, wrap");
        panelCards.add(Card_Defesa, "grow");
        panelCards.add(Card_Disciplina, "grow");

        // adiciona
        panelCard_Principal.add(panelCards, "growx");

        panelCard_Principal.revalidate();
        panelCard_Principal.repaint();
    
    // PANEL CARD OFENSIVO
    // =========================
    Card_Ofensivo.removeAll();

    Card_Ofensivo.setLayout(new MigLayout(
    "wrap 2, insets 5, gap 15 10",
    "[grow][grow]"
    ));

  
    Card_Ofensivo.add(Título("Ofensivo"), "span 2, align center, gapbottom 5");
          
    Card_Ofensivo.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
    
    Card_Ofensivo.add(subTítulo("Golos:"));
    Card_Ofensivo.add(lblGolos, "align right, gapright 10");

    Card_Ofensivo.add(subTítulo("Assistências:"));
    Card_Ofensivo.add(lblAssis, "align right, gapright 10");

    Card_Ofensivo.add(subTítulo("Remates Certos:"));
    Card_Ofensivo.add(lblRemates_Certos, "align right, gapright 10");

    Card_Ofensivo.add(subTítulo("Remates Errados:"));
    Card_Ofensivo.add(lblRemates_Errados, "align right, gapright 10, wrap");

    Card_Ofensivo.revalidate();
    Card_Ofensivo.repaint();
    
    // PANEL CARD PASSES
    // =========================
    Card_Passes.removeAll();

    Card_Passes.setLayout(new MigLayout(
          "wrap 2, insets 5, gap 15 10",
        "[grow][grow]"
    ));

    // TÍTULO
    Card_Passes.add(Título("Passes"), "span 2, align center, gapbottom 5");
    
    Card_Passes.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // PASSES CERTOS
    Card_Passes.add(subTítulo("Certos:"));
    Card_Passes.add(lblPasses_Certos, "align right, gapright 10");

    // PASSES ERRADOS
    Card_Passes.add(subTítulo("Errados:"));
    Card_Passes.add(lblPasses_Errados, "align right, gapright 10");
    
    // CRUZ CERTOS
    Card_Passes.add(subTítulo("Cruz Certos:"));
    Card_Passes.add(lblCruz_Certos, "align right, gapright 10");
    
    // CRUZ ERRADOS
    Card_Passes.add(subTítulo("Cruz Errados:"));
    Card_Passes.add(lblCruz_Errados, "align right, gapright 10, wrap");

    // =========================
    // REFRESH
    // =========================
    Card_Passes.revalidate();
    Card_Passes.repaint();
    
    // PANEL CARD DEFESA
    // =========================
    Card_Defesa.removeAll();

    Card_Defesa.setLayout(new MigLayout(
        "wrap 2, insets 5, gap 15 10",
        "[grow][grow]"
    ));

    // TÍTULO
    Card_Defesa.add(Título("Defesa"), "span 2, align center, gapbottom 5");

    Card_Defesa.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // CAMPOS
    Card_Defesa.add(subTítulo("Duelos Ganhos:"));
    Card_Defesa.add(lblDuelos_Ganhos, "align right, gapright 10");

    Card_Defesa.add(subTítulo("Duelos Perdidos:"));
    Card_Defesa.add(lblDuelos_Perdidos, "align right, gapright 10");

    Card_Defesa.add(subTítulo("Perdas:"));
    Card_Defesa.add(lblPerdas, "align right, gapright 10");

    Card_Defesa.add(subTítulo("Opt. Golos:"));
    Card_Defesa.add(lblOpt, "align right, , gapright 10, wrap");

    // REFRESH
    Card_Defesa.revalidate();
    Card_Defesa.repaint();
    
    // PANEL CARD DEFESA
    // =========================
    Card_Disciplina.removeAll();

    Card_Disciplina.setLayout(new MigLayout(
          "wrap 2, insets 5, gap 15 10",
        "[grow][grow]"
    ));

    // TÍTULO
    Card_Disciplina.add(Título("Disciplina"), "span 2, align center, gapbottom 5");
    
    Card_Disciplina.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // FALTAS COMETIDAS
    Card_Disciplina.add(subTítulo("Faltas Cometidas:"));
    Card_Disciplina.add(lblFalta_Cometidas, "align right, gapright 10");

    // FALTAS SOFRIDAS
    Card_Disciplina.add(subTítulo("Faltas Sofridas:"));
    Card_Disciplina.add(lblFaltas_Sofridas, "align right, gapright 10");
    
    // AMARELO
    Card_Disciplina.add(subTítulo("Amarelos:"));
    Card_Disciplina.add(lblAmarelos, "align right, gapright 10");
    
    // VERMELHOS
    Card_Disciplina.add(subTítulo("Vermelhos:"));
    Card_Disciplina.add(lblVermelhos, "align right, gapright 10, wrap");

    // =========================
    // REFRESH
    // =========================
    Card_Disciplina.revalidate();
    Card_Disciplina.repaint();
    
    // PANEL FOTO
    // =========================
    panelFotodoJogador.removeAll();

    panelFotodoJogador.setLayout(new MigLayout(
        "wrap 2, insets 3, gap 10 15",
        "[left][grow]"
    ));
    
    panelFotodoJogador.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
    
    // 🔥 TÍTULO
    panelFotodoJogador.add(Título("Foto do Jogador"), "span 2, align center");
    panelFotodoJogador.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // =========================
    // FOTO
    // =========================
    panelRound2.removeAll();
    panelRound2.setLayout(new MigLayout("insets 0, fill","[grow]","[grow]"));

    // 🔥 TAMANHO FIXO DO CONTAINER
    //panelRound2.setMinimumSize(new Dimension(180, 180));
    panelRound2.setPreferredSize(new Dimension(180, 180));
    //panelRound2.setMaximumSize(new Dimension(180, 180));

    // 🔥 FOTO FIXA
    panelFotodoJogador.add(panelRound2, "span 2, align center, gapbottom 10");
    //panelRound2.add(lblFoto, "center");
    panelRound2.add(lblFoto, "center, h 180!, growx");

    // =========================
    // DADOS EM 2 COLUNAS
    // =========================

    // POSIÇÃO
    panelFotodoJogador.add(subTítulo("Posição:"));
    panelFotodoJogador.add(lblPosição, "growx");

    // PÉ DOMINANTE
    panelFotodoJogador.add(subTítulo("Pé Dominante:"));
    panelFotodoJogador.add(lblPé_Dominante, "growx");

    // Nº CAMISA
    panelFotodoJogador.add(subTítulo("Nº da Camisa:"));
    panelFotodoJogador.add(lblNº_Camisa, "growx");
    
    // CONVOCADO
    panelFotodoJogador.add(subTítulo("Convocado:"));
    panelFotodoJogador.add(lblConvocado, "growx");

    // REFRESH
    panelFotodoJogador.revalidate();
    panelFotodoJogador.repaint();
    
    
    }
    
     // ===== Abrir PDF =====
    private void abrirPDF() {

    String caminho = txtLicença.getText();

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

        stmt = (PreparedStatement) conn.prepareStatement("DELETE FROM tbl_cad_torneio");
        stmt.executeUpdate();

    } finally {
        ConnectionFactory.closeConnection(conn, stmt);
    }
    }
    
   private void deletarNoBancoConvocado(int id) {
    TelaPrincipal frame = new TelaPrincipal();
    try {

        Connection conn = ConnectionFactory.getConnection();

        PreparedStatement stmt = conn.prepareStatement(
            "DELETE FROM tbl_cad_torneio WHERE id=?"
        );

        stmt.setInt(1, id);

        int ok = stmt.executeUpdate();

        if (ok > 0) {
            //System.out.println("Deletado no banco com sucesso");
            
             Notification nt = new Notification(frame, Notification.Type.SUCCESS,
             Notification.Location.CENTER, "Jogador deletado!");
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
    modelo.addColumn("Escalão");
    modelo.addColumn("Nome Completo");
    modelo.addColumn("Tempo");
    modelo.addColumn("Jogos");
    modelo.addColumn("Fora de Jogo");
    modelo.addColumn("Livres Certos");
    modelo.addColumn("Livres Errados");
    modelo.addColumn("Cantos Certos");
    modelo.addColumn("Cantos Errados");
    modelo.addColumn("Data");
    modelo.addColumn("Deletar"); // delete

    table.setModel(modelo);

    linhasEditaveis = new boolean[modelo.getRowCount()];

    // =========================
    // ÍCONE DELETE
    // =========================
    FlatSVGIcon iconDelete = new FlatSVGIcon(getClass().getResource("/icon/delete_s.svg"));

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
                        "Deseja eliminar este Jogador?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    int id = Integer.parseInt(modelo.getValueAt(row, 1).toString());

                    deletarNoBancoConvocado(id);

                    modelo.removeRow(row);

                    //JOptionPane.showMessageDialog(null, "Eliminado com sucesso!");
                    limparCamposDadosPessoais();
                }
            }
        }
    });
}
    
    // Mostrar Jogadores na Tabela:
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
        Cad_Torneio_Dao jdao = new Cad_Torneio_Dao();
        List<Cad_Torneio_Bean> torneio = jdao.Cadastro();

        System.out.println("================================");
        System.out.println("TOTAL NO BANCO: " + torneio.size());
        System.out.println("================================");
        
        // Adicionar Jogadores a tabela
        for (Cad_Torneio_Bean p : jdao.Cadastro()) {
            // Adicionar linha com checkbox (false por padrão) e os dados
            modelo.addRow(new Object[]{
                false, // Checkbox desmarcado por padrão
                p.getId(),
                p.getJornadas(),
                p.getEscalão(),
                p.getNomecompleto(),
                p.getTempo(),
                p.getJogos(),
                p.getFora_de_jogo(),
                p.getLivres_certos(),
                p.getLivres_errados(),
                p.getCantos_certos(),
                p.getCantos_errados(),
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
    public List<Cad_Torneio_Bean> getJogadoresSelecionados() throws SQLException {
        List<Cad_Torneio_Bean> selecionados = new ArrayList<>();
        modelo = (DefaultTableModel) table.getModel();
        
        // Buscar todos os dados dos Jogadores novamente para referência
        Cad_Torneio_Dao jdao = new Cad_Torneio_Dao();
        List<Cad_Torneio_Bean> jogadores = jdao.Cadastro();
        
        // Verificar quais linhas estão selecionadas
        for (int i = 0; i < modelo.getRowCount(); i++) {
            boolean selecionado = (boolean) modelo.getValueAt(i, 0);
            if (selecionado) {
                // Adicionar equipa tecnica correspondente à lista
                selecionados.add(jogadores.get(i));
            }
        }
        
        return selecionados;
    }

    
    //Buscar o Resultado da Tabela de Pesquisa:
    
    public void buscarResult(String nomecompleto) throws SQLException {
    modelo = (DefaultTableModel) table.getModel(); 
    modelo.setNumRows(0);
    Cad_Torneio_Dao pdao = new Cad_Torneio_Dao();

    for(Cad_Torneio_Bean p: pdao.buscar(nomecompleto)) {
        // Se tiver algum critério para vir marcado
        boolean marcado = false;
        
        modelo.addRow(new Object[]{
            marcado,  // Primeira coluna - Boolean           
                p.getId(),
                p.getJornadas(),
                p.getEscalão(),
                p.getNomecompleto(),
                p.getJogos(),
                p.getTempo(),
                p.getFora_de_jogo(),
                p.getLivres_certos(),
                p.getLivres_errados(),
                p.getCantos_certos(),
                p.getCantos_errados(),
                p.getData_registo(),
        });
            
    }
}
     private void limparCamposDadosPessoais () {
        
    lblEpoca.setText("");            
    txt_Nome_Torneio.setText("");            
    lblGolos.setText("");            
    lblAssis.setText("");
    lblRemates_Certos.setText("");
    lblRemates_Errados.setText("");
    lblPasses_Certos.setText("");
    lblPasses_Errados.setText("");
    lblPerdas.setText("");
    lblCruz_Certos.setText("");
    lblCruz_Errados.setText("");
    lblDuelos_Ganhos.setText("");
    lblDuelos_Perdidos.setText("");
    lblFalta_Cometidas.setText(""); 
    lblFaltas_Sofridas.setText("");
    lblAmarelos.setText("");
    lblVermelhos.setText("");
    lblPé_Dominante.setText("");
    lblPosição.setText("");
    lblOpt.setText("");
    lblNº_Camisa.setText("");
    lblConvocado.setText("");
    txtLicença.setText("");
    chart.clear();
    lblFoto.setIcon(iconePadrao);
    txtProcurar.setText("");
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
      
        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 3)); 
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
        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 3));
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

        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 3));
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
        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 3));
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

        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 3));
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

        sorter.setRowFilter(RowFilter.regexFilter(filtro1, 3));
        limparCampos();
        });
        
        //---------------------------------
        // TODOS
        
         btnTodos.addActionListener(e -> {
        selecionarBotao(btnTodos);
            try {
                mostrarTodos();
            } catch (SQLException ex) {
                System.getLogger(Janela_Convocado_Torneio.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
        limparCampos();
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

    int larguraOriginal = img.getWidth();
    int alturaOriginal = img.getHeight();

    double proporcao = Math.min((double) maxLargura / larguraOriginal,
                                (double) maxAltura / alturaOriginal);

    int novaLargura = (int) (larguraOriginal * proporcao);
    int novaAltura = (int) (alturaOriginal * proporcao);

    return redimensionarImagemHQ(img, novaLargura, novaAltura);
}
    private void limparCampos() {
        txtProcurar.setText("");
        lblIconeFechar.setIcon(null);
        lblFoto.setIcon(iconePadrao);
        lblPosição.setText("");
        txtLicença.setText("");
        lblPé_Dominante.setText("");
        lblNº_Camisa.setText("");
        lblConvocado.setText("");
        lblGolos.setText("");
        lblAssis.setText("");
        lblRemates_Certos.setText("");
        lblRemates_Errados.setText("");
        lblPasses_Certos.setText("");
        lblPasses_Errados.setText("");
        lblCruz_Certos.setText("");
        lblCruz_Errados.setText("");
        lblDuelos_Ganhos.setText("");
        lblDuelos_Perdidos.setText("");
        lblPerdas.setText("");
        lblFalta_Cometidas.setText("");
        lblFaltas_Sofridas.setText("");
        lblOpt.setText("");
        lblAmarelos.setText("");
        lblVermelhos.setText("");
        chart.clear();
        txt_Nome_Torneio.setText("");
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
        jLabel1 = new javax.swing.JLabel();
        lblEpoca = new javax.swing.JLabel();
        txt_Nome_Torneio = new textfield.CampoTexto();
        panelProcurar = new JPanelRounder.PanelRound();
        lblProcurar = new javax.swing.JLabel();
        lblDeletar = new javax.swing.JLabel();
        txtProcurar = new controle.SearchText();
        lblIconeFechar = new javax.swing.JLabel();
        lblPesquisa = new javax.swing.JLabel();
        panelTags = new javax.swing.JPanel();
        btnEscolinha = new controle.ButtonBadges();
        btnSub_13 = new controle.ButtonBadges();
        btnSub_15 = new controle.ButtonBadges();
        btnSeniores = new controle.ButtonBadges();
        btnSub_20 = new controle.ButtonBadges();
        btnSub_17 = new controle.ButtonBadges();
        btnTodos = new controle.ButtonBadges();
        panelCard_Principal = new JPanelRounder.PanelRound();
        Card_Ofensivo = new JPanelRounder.PanelRound();
        jLabel20 = new javax.swing.JLabel();
        lblGolos = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        lblAssis = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        lblRemates_Errados = new javax.swing.JLabel();
        lblRemates_Certos = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        lbl_Bola = new javax.swing.JLabel();
        Card_Defesa = new JPanelRounder.PanelRound();
        lblPerdas = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        lblDuelos_Perdidos = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        lblDuelos_Ganhos = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        lblOpt = new javax.swing.JLabel();
        lbl_Força = new javax.swing.JLabel();
        Card_Passes = new JPanelRounder.PanelRound();
        lblCruz_Errados = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        lblCruz_Certos = new javax.swing.JLabel();
        lblPasses_Errados = new javax.swing.JLabel();
        lblPasses_Certos = new javax.swing.JLabel();
        lbl_Alvo = new javax.swing.JLabel();
        Card_Disciplina = new JPanelRounder.PanelRound();
        jLabel34 = new javax.swing.JLabel();
        lblVermelhos = new javax.swing.JLabel();
        lblAmarelos = new javax.swing.JLabel();
        lblFaltas_Sofridas = new javax.swing.JLabel();
        lblFalta_Cometidas = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        lbl_Disciplina = new javax.swing.JLabel();
        panelFotodoJogador = new JPanelRounder.PanelRound();
        lblFoto_do_Jogador = new javax.swing.JLabel();
        lbl_Posição = new javax.swing.JLabel();
        lblPosição = new javax.swing.JLabel();
        lbl_Convocado = new javax.swing.JLabel();
        lblConvocado = new javax.swing.JLabel();
        lblPé_Dominante = new javax.swing.JLabel();
        lblPé = new javax.swing.JLabel();
        lblNº_Camisa = new javax.swing.JLabel();
        lblN_Camisa = new javax.swing.JLabel();
        panelRound2 = new JPanelRounder.PanelRound();
        lblFoto = new javax.swing.JLabel();
        panelDadosGerais = new JPanelRounder.PanelRound();
        lblLicença = new javax.swing.JLabel();
        lblAnexarPDFLicença = new javax.swing.JLabel();
        txtLicença = new textfield.CampoTexto();
        panelChart = new JPanelRounder.PanelRound();
        panelLegend = new javax.swing.JPanel();
        blankPlotChart = new com.raven.chart.blankchart.BlankPlotChart();
        panelDadosJogador = new JPanelRounder.PanelRound();
        spTable = new javax.swing.JScrollPane();
        table = new controle.Table();

        setLayout(new java.awt.BorderLayout());

        sp.setPreferredSize(new java.awt.Dimension(744, 1471));

        panelCentral.setBackground(new java.awt.Color(255, 255, 255));

        panelDesign.setBackground(new java.awt.Color(255, 255, 255));
        panelDesign.setOpaque(false);
        panelDesign.setPreferredSize(new java.awt.Dimension(700, 772));

        panelTopo.setOpaque(false);

        lblCadastro_Equipa_Técnica.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblCadastro_Equipa_Técnica.setText("Convocados ");

        jLabel1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel1.setText("EPOCA");

        lblEpoca.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txt_Nome_Torneio.setEditable(false);

        javax.swing.GroupLayout panelTopoLayout = new javax.swing.GroupLayout(panelTopo);
        panelTopo.setLayout(panelTopoLayout);
        panelTopoLayout.setHorizontalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTopoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCadastro_Equipa_Técnica)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 336, Short.MAX_VALUE)
                .addComponent(txt_Nome_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelTopoLayout.setVerticalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTopoLayout.createSequentialGroup()
                .addContainerGap(6, Short.MAX_VALUE)
                .addGroup(panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCadastro_Equipa_Técnica)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_Nome_Torneio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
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
        lblPesquisa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/search_small.png"))); // NOI18N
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
                .addContainerGap(17, Short.MAX_VALUE)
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
                .addGap(102, 102, 102))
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

        javax.swing.GroupLayout panelDesignLayout = new javax.swing.GroupLayout(panelDesign);
        panelDesign.setLayout(panelDesignLayout);
        panelDesignLayout.setHorizontalGroup(
            panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDesignLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelTags, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelDesignLayout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(panelTopo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelDesignLayout.createSequentialGroup()
                            .addComponent(panelProcurar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addContainerGap(56, Short.MAX_VALUE)))))
        );
        panelDesignLayout.setVerticalGroup(
            panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDesignLayout.createSequentialGroup()
                .addGap(143, 143, 143)
                .addComponent(panelTags, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(1223, Short.MAX_VALUE))
            .addGroup(panelDesignLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelDesignLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(panelProcurar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(1291, Short.MAX_VALUE)))
        );

        Card_Ofensivo.setPreferredSize(new java.awt.Dimension(180, 176));

        jLabel20.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel20.setText("Golos:");

        jLabel21.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("Ofensivo");

        jLabel22.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel22.setText("Assistências:");

        jLabel23.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel23.setText("Remates errados:");

        jLabel24.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel24.setText("Remates certos:");

        lbl_Bola.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_convocados/bola-de-futebol.png"))); // NOI18N

        javax.swing.GroupLayout Card_OfensivoLayout = new javax.swing.GroupLayout(Card_Ofensivo);
        Card_Ofensivo.setLayout(Card_OfensivoLayout);
        Card_OfensivoLayout.setHorizontalGroup(
            Card_OfensivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_OfensivoLayout.createSequentialGroup()
                .addGroup(Card_OfensivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Card_OfensivoLayout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblGolos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_OfensivoLayout.createSequentialGroup()
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblAssis, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_OfensivoLayout.createSequentialGroup()
                        .addComponent(jLabel24)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblRemates_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_OfensivoLayout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblRemates_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_OfensivoLayout.createSequentialGroup()
                        .addComponent(lbl_Bola)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)))
                .addContainerGap())
        );
        Card_OfensivoLayout.setVerticalGroup(
            Card_OfensivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_OfensivoLayout.createSequentialGroup()
                .addGroup(Card_OfensivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_Bola, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(Card_OfensivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblGolos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_OfensivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblAssis, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_OfensivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblRemates_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_OfensivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblRemates_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        Card_Defesa.setPreferredSize(new java.awt.Dimension(180, 176));

        jLabel30.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel30.setText("Perdas:");

        jLabel31.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel31.setText("Duelos Perdidos:");

        jLabel32.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel32.setText("Duelos Ganhos:");

        jLabel33.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel33.setText("Defesa");

        jLabel39.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel39.setText("Oportunidades:");

        lbl_Força.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_convocados/forca.png"))); // NOI18N

        javax.swing.GroupLayout Card_DefesaLayout = new javax.swing.GroupLayout(Card_Defesa);
        Card_Defesa.setLayout(Card_DefesaLayout);
        Card_DefesaLayout.setHorizontalGroup(
            Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_DefesaLayout.createSequentialGroup()
                .addGroup(Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Card_DefesaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(Card_DefesaLayout.createSequentialGroup()
                                .addComponent(jLabel32)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblDuelos_Ganhos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(Card_DefesaLayout.createSequentialGroup()
                                .addComponent(jLabel31)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblDuelos_Perdidos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(Card_DefesaLayout.createSequentialGroup()
                                .addComponent(jLabel30)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblPerdas, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(Card_DefesaLayout.createSequentialGroup()
                                .addComponent(jLabel39)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblOpt, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_DefesaLayout.createSequentialGroup()
                        .addComponent(lbl_Força)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25)))
                .addContainerGap())
        );
        Card_DefesaLayout.setVerticalGroup(
            Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_DefesaLayout.createSequentialGroup()
                .addGroup(Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_Força))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblDuelos_Ganhos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblDuelos_Perdidos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblPerdas, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Card_DefesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblOpt, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        Card_Passes.setPreferredSize(new java.awt.Dimension(180, 176));

        jLabel25.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("Passes");

        jLabel26.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel26.setText("Certos:");

        jLabel27.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel27.setText("Errados:");

        jLabel28.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel28.setText("Cruz. Certos:");

        jLabel29.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel29.setText("Cruz_Errados:");

        lbl_Alvo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_convocados/alvo.png"))); // NOI18N

        javax.swing.GroupLayout Card_PassesLayout = new javax.swing.GroupLayout(Card_Passes);
        Card_Passes.setLayout(Card_PassesLayout);
        Card_PassesLayout.setHorizontalGroup(
            Card_PassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_PassesLayout.createSequentialGroup()
                .addGroup(Card_PassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Card_PassesLayout.createSequentialGroup()
                        .addComponent(jLabel26)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblPasses_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_PassesLayout.createSequentialGroup()
                        .addComponent(jLabel27)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblPasses_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_PassesLayout.createSequentialGroup()
                        .addComponent(jLabel28)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCruz_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_PassesLayout.createSequentialGroup()
                        .addComponent(jLabel29)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCruz_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_PassesLayout.createSequentialGroup()
                        .addComponent(lbl_Alvo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)))
                .addContainerGap())
        );
        Card_PassesLayout.setVerticalGroup(
            Card_PassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_PassesLayout.createSequentialGroup()
                .addGroup(Card_PassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_Alvo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(Card_PassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblPasses_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_PassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblPasses_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_PassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblCruz_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_PassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblCruz_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        Card_Disciplina.setPreferredSize(new java.awt.Dimension(180, 176));

        jLabel34.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel34.setText("Vermelhos:");

        jLabel35.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel35.setText("Disciplina");

        jLabel36.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel36.setText("Faltas Cometidas:");

        jLabel37.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel37.setText("Faltas Sofridas:");

        jLabel38.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel38.setText("Amarelos:");

        lbl_Disciplina.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons_convocados/proibido.png"))); // NOI18N

        javax.swing.GroupLayout Card_DisciplinaLayout = new javax.swing.GroupLayout(Card_Disciplina);
        Card_Disciplina.setLayout(Card_DisciplinaLayout);
        Card_DisciplinaLayout.setHorizontalGroup(
            Card_DisciplinaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_DisciplinaLayout.createSequentialGroup()
                .addGroup(Card_DisciplinaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Card_DisciplinaLayout.createSequentialGroup()
                        .addComponent(jLabel36)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblFalta_Cometidas, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_DisciplinaLayout.createSequentialGroup()
                        .addComponent(jLabel37)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblFaltas_Sofridas, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_DisciplinaLayout.createSequentialGroup()
                        .addComponent(jLabel38)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblAmarelos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Card_DisciplinaLayout.createSequentialGroup()
                        .addComponent(jLabel34)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblVermelhos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Card_DisciplinaLayout.createSequentialGroup()
                        .addComponent(lbl_Disciplina)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21)))
                .addContainerGap())
        );
        Card_DisciplinaLayout.setVerticalGroup(
            Card_DisciplinaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Card_DisciplinaLayout.createSequentialGroup()
                .addGroup(Card_DisciplinaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_Disciplina))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(Card_DisciplinaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblFalta_Cometidas, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_DisciplinaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblFaltas_Sofridas, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_DisciplinaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblAmarelos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Card_DisciplinaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblVermelhos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout panelCard_PrincipalLayout = new javax.swing.GroupLayout(panelCard_Principal);
        panelCard_Principal.setLayout(panelCard_PrincipalLayout);
        panelCard_PrincipalLayout.setHorizontalGroup(
            panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCard_PrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Card_Ofensivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card_Defesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Card_Passes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card_Disciplina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        panelCard_PrincipalLayout.setVerticalGroup(
            panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCard_PrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Card_Ofensivo, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                    .addComponent(Card_Passes, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelCard_PrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(Card_Disciplina, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                    .addComponent(Card_Defesa, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)))
        );

        lblFoto_do_Jogador.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblFoto_do_Jogador.setText("Foto do Jogador");

        lbl_Posição.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lbl_Posição.setText("Posição");

        lbl_Convocado.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lbl_Convocado.setText("Convocado");

        lblPé.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblPé.setText("Pé Dominante");

        lblN_Camisa.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblN_Camisa.setText("Nº da Camisa");

        lblFoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout panelRound2Layout = new javax.swing.GroupLayout(panelRound2);
        panelRound2.setLayout(panelRound2Layout);
        panelRound2Layout.setHorizontalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        panelRound2Layout.setVerticalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout panelFotodoJogadorLayout = new javax.swing.GroupLayout(panelFotodoJogador);
        panelFotodoJogador.setLayout(panelFotodoJogadorLayout);
        panelFotodoJogadorLayout.setHorizontalGroup(
            panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                        .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblPé)
                                    .addComponent(lblPé_Dominante, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(32, 32, 32)
                                .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblN_Camisa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblNº_Camisa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lblFoto_do_Jogador, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                                        .addComponent(lblPosição, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(74, 74, 74))
                                    .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                                        .addComponent(lbl_Posição, javax.swing.GroupLayout.DEFAULT_SIZE, 97, Short.MAX_VALUE)
                                        .addGap(32, 32, 32)))
                                .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lbl_Convocado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblConvocado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(panelRound2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelFotodoJogadorLayout.setVerticalGroup(
            panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblFoto_do_Jogador)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                        .addComponent(lbl_Convocado, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblConvocado, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                        .addComponent(lbl_Posição, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPosição, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                        .addComponent(lblN_Camisa, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNº_Camisa, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                        .addComponent(lblPé, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPé_Dominante, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12))
        );

        lblLicença.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblLicença.setText("Licença");

        lblAnexarPDFLicença.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblAnexarPDFLicença.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblAnexarPDFLicença.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        lblAnexarPDFLicença.setText("Ver Arquivo");
        lblAnexarPDFLicença.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblAnexarPDFLicençaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblAnexarPDFLicençaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblAnexarPDFLicençaMouseExited(evt);
            }
        });

        txtLicença.setEditable(false);
        txtLicença.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        javax.swing.GroupLayout panelDadosGeraisLayout = new javax.swing.GroupLayout(panelDadosGerais);
        panelDadosGerais.setLayout(panelDadosGeraisLayout);
        panelDadosGeraisLayout.setHorizontalGroup(
            panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                        .addComponent(txtLicença, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblAnexarPDFLicença))
                    .addComponent(lblLicença))
                .addGap(0, 376, Short.MAX_VALUE))
        );
        panelDadosGeraisLayout.setVerticalGroup(
            panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblLicença, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblAnexarPDFLicença, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtLicença, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        panelLegend.setOpaque(false);
        panelLegend.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        javax.swing.GroupLayout panelChartLayout = new javax.swing.GroupLayout(panelChart);
        panelChart.setLayout(panelChartLayout);
        panelChartLayout.setHorizontalGroup(
            panelChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelChartLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(blankPlotChart, javax.swing.GroupLayout.PREFERRED_SIZE, 652, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelChartLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(panelLegend, javax.swing.GroupLayout.DEFAULT_SIZE, 652, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        panelChartLayout.setVerticalGroup(
            panelChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelChartLayout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addComponent(blankPlotChart, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52))
            .addGroup(panelChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelChartLayout.createSequentialGroup()
                    .addContainerGap(188, Short.MAX_VALUE)
                    .addComponent(panelLegend, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap()))
        );

        spTable.setBackground(new java.awt.Color(255, 255, 255));
        spTable.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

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

        javax.swing.GroupLayout panelDadosJogadorLayout = new javax.swing.GroupLayout(panelDadosJogador);
        panelDadosJogador.setLayout(panelDadosJogadorLayout);
        panelDadosJogadorLayout.setHorizontalGroup(
            panelDadosJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDadosJogadorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(spTable, javax.swing.GroupLayout.DEFAULT_SIZE, 644, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelDadosJogadorLayout.setVerticalGroup(
            panelDadosJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDadosJogadorLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(spTable, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );

        javax.swing.GroupLayout panelCentralLayout = new javax.swing.GroupLayout(panelCentral);
        panelCentral.setLayout(panelCentralLayout);
        panelCentralLayout.setHorizontalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.CENTER, panelCentralLayout.createSequentialGroup()
                            .addComponent(panelCard_Principal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(panelFotodoJogador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(panelDadosJogador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(panelChart, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelDadosGerais, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(49, Short.MAX_VALUE))
            .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelCentralLayout.createSequentialGroup()
                    .addComponent(panelDesign, javax.swing.GroupLayout.PREFERRED_SIZE, 694, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 50, Short.MAX_VALUE)))
        );
        panelCentralLayout.setVerticalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCentralLayout.createSequentialGroup()
                .addContainerGap(243, Short.MAX_VALUE)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelCard_Principal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelFotodoJogador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(28, 28, 28)
                .addComponent(panelDadosGerais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelChart, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDadosJogador, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(71, 71, 71))
            .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelCentralLayout.createSequentialGroup()
                    .addComponent(panelDesign, javax.swing.GroupLayout.PREFERRED_SIZE, 1430, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 41, Short.MAX_VALUE)))
        );

        sp.setViewportView(panelCentral);

        add(sp, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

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
                System.getLogger(Janela_Pesquisa_Jogadores.class.getName()).log(Level.ERROR, (String) null, ex);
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

        Cad_Torneio_Dao esdao = new Cad_Torneio_Dao();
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
                "Deseja deletar o jogador(s) selecionado?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION
            );

            if (opcao == JOptionPane.YES_OPTION) {

                try {

                    for (int i = 0; i < table.getRowCount(); i++) {

                        Boolean marcado = (Boolean) table.getValueAt(i, 0);

                        if (marcado != null && marcado) {

                            Cad_Torneio_Bean esc = new Cad_Torneio_Bean();

                            esc.setNomecompleto((String) table.getValueAt(i, 1));

                            esdao.delete(esc);
                        }
                    }

                    Notification nt = new Notification(frame, Notification.Type.SUCCESS,
                        Notification.Location.CENTER, "Jogadores deletados!");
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
                "Deseja excluir todos os jogadores?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION
            );

            if (opcao == JOptionPane.YES_OPTION) {

                try {
                    deleteTodos();
                } catch (SQLException ex) {
                    System.getLogger(Janela_Convocado_Torneio.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }

                Notification nt = new Notification(frame, Notification.Type.SUCCESS,
                    Notification.Location.CENTER, "Jogadores deletados!");
                nt.showNotification();

                try {
                    Listar();
                } catch (SQLException ex) {
                    System.getLogger(Janela_Convocado_Torneio.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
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
                System.getLogger(Janela_Pesquisa_Jogadores.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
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
                System.getLogger(Janela_Convocado.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

            lblIconeFechar.setIcon(new FlatSVGIcon(getClass().getResource("/icon/close_s.svg")));
        }
    }//GEN-LAST:event_txtProcurarKeyReleased

    private void lblIconeFecharMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblIconeFecharMouseClicked
        // TODO add your handling code here:
        lblIconeFechar.setCursor(new Cursor(Cursor.HAND_CURSOR));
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

    private void lblAnexarPDFLicençaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarPDFLicençaMouseClicked
        // TODO add your handling code here:
        abrirPDF();
    }//GEN-LAST:event_lblAnexarPDFLicençaMouseClicked

    private void lblAnexarPDFLicençaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarPDFLicençaMouseEntered
        // TODO add your handling code here:
        lblAnexarPDFLicença.setOpaque(true);
        lblAnexarPDFLicença.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblAnexarPDFLicença.setForeground(new Color(0,120,215));
    }//GEN-LAST:event_lblAnexarPDFLicençaMouseEntered

    private void lblAnexarPDFLicençaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarPDFLicençaMouseExited
        // TODO add your handling code here:
        lblAnexarPDFLicença.setOpaque(false);
        lblAnexarPDFLicença.setForeground(Color.BLACK);
    }//GEN-LAST:event_lblAnexarPDFLicençaMouseExited

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        // TODO add your handling code here:
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rst = null;

        try {
            conn = ConnectionFactory.getConnection();

            if (table.getSelectedRow() != -1) {

                //txtProcurar.setText(table.getValueAt(table.getSelectedRow(), 3).toString());
                int idjogador = Integer.parseInt(table.getValueAt(table.getSelectedRow(), 1).toString());
                //String nome = txtProcurar.getText();

                stmt = conn.prepareStatement(
                    "SELECT posicao, convocado, escalao, pe_dominante, assis, opt, num_camisa, golos, passe_certo, passe_errado, perdas, duelos_ganhos, duelos_perdidos, falta_cometida, falta_sofrida, remates_certos, remates_errados,cruz_certos, cruz_errados,amarelo, vermelho, nome_torneio, epoca, licenca, foto FROM tbl_cad_torneio WHERE id = ?"
                );

                stmt.setInt(1, idjogador);
                rst = stmt.executeQuery();

                if (rst.next()) {

                    // POSIÇÃO
                    lblPosição.setText(rst.getString("posicao"));

                    // CONVOCADO
                    lblConvocado.setText(rst.getString("convocado"));
                    // PÉ DOMINANTE
                    lblPé_Dominante.setText(rst.getString("pe_dominante"));
                    // ASSISTÊNCIA
                    lblAssis.setText(rst.getString("assis"));
                    // NUM CAMISA
                    lblNº_Camisa.setText(rst.getString("num_camisa"));
                    // GOLOS
                    lblGolos.setText(rst.getString("golos"));
                    // PASSES CERTOS
                    lblPasses_Certos.setText(rst.getString("passe_certo"));
                    // PASSES ERRADOS
                    lblPasses_Errados.setText(rst.getString("passe_errado"));
                    // PERDAS
                    lblPerdas.setText(rst.getString("perdas"));
                    // DUELOS GANHOS
                    lblDuelos_Ganhos.setText(rst.getString("duelos_ganhos"));
                    // DUELOS PERDIDOS
                    lblDuelos_Perdidos.setText(rst.getString("duelos_perdidos"));
                    // FALTAS COMETIDAS
                    lblFalta_Cometidas.setText(rst.getString("falta_cometida"));
                    // FALTAS SOFRIDAS
                    lblFaltas_Sofridas.setText(rst.getString("falta_sofrida"));
                    // CRUZ CERTOS
                    lblCruz_Certos.setText(rst.getString("cruz_certos"));
                    // CRUZ ERRADOS
                    lblCruz_Errados.setText(rst.getString("cruz_errados"));
                    // REMATES CERTOS
                    lblRemates_Certos.setText(rst.getString("remates_certos"));
                    // REMATES ERRADOS
                    lblRemates_Errados.setText(rst.getString("remates_errados"));
                    // OPORTUNIDADES
                    lblOpt.setText(rst.getString("opt"));
                    // AMARELO
                    lblAmarelos.setText(rst.getString("amarelo"));
                    // VERMELHO
                    lblVermelhos.setText(rst.getString("vermelho"));

                    // Época
                    txt_Nome_Torneio.setText(rst.getString("nome_torneio"));
                    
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

                } else {
                    lblFoto.setIcon(iconePadrao);
                }

                // PDF (LICENÇA)
                byte[] pdfBytes = rst.getBytes("licenca");

                if (pdfBytes != null && pdfBytes.length > 0) {
                    File arquivoTemp = File.createTempFile("licenca_", ".pdf");
                    try (FileOutputStream fos = new FileOutputStream(arquivoTemp)) {
                        fos.write(pdfBytes);
                    }
                    txtLicença.setText(arquivoTemp.getAbsolutePath());
                } else {
                    txtLicença.setText("Sem Licença");
                }

                resetChart();
                carregarGraficoDoJogador(idjogador);

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(null, "Erro ao buscar dados!\nErro: " + ex.getMessage());
            ex.printStackTrace();

        } finally {

            ConnectionFactory.closeConnection(conn, stmt);

        }
    }//GEN-LAST:event_tableMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JPanelRounder.PanelRound Card_Defesa;
    private JPanelRounder.PanelRound Card_Disciplina;
    private JPanelRounder.PanelRound Card_Ofensivo;
    private JPanelRounder.PanelRound Card_Passes;
    private com.raven.chart.blankchart.BlankPlotChart blankPlotChart;
    private controle.ButtonBadges btnEscolinha;
    private controle.ButtonBadges btnSeniores;
    private controle.ButtonBadges btnSub_13;
    private controle.ButtonBadges btnSub_15;
    private controle.ButtonBadges btnSub_17;
    private controle.ButtonBadges btnSub_20;
    private controle.ButtonBadges btnTodos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel lblAmarelos;
    private javax.swing.JLabel lblAnexarPDFLicença;
    private javax.swing.JLabel lblAssis;
    private javax.swing.JLabel lblCadastro_Equipa_Técnica;
    private javax.swing.JLabel lblConvocado;
    private javax.swing.JLabel lblCruz_Certos;
    private javax.swing.JLabel lblCruz_Errados;
    private javax.swing.JLabel lblDeletar;
    private javax.swing.JLabel lblDuelos_Ganhos;
    private javax.swing.JLabel lblDuelos_Perdidos;
    private javax.swing.JLabel lblEpoca;
    private javax.swing.JLabel lblFalta_Cometidas;
    private javax.swing.JLabel lblFaltas_Sofridas;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JLabel lblFoto_do_Jogador;
    private javax.swing.JLabel lblGolos;
    private javax.swing.JLabel lblIconeFechar;
    private javax.swing.JLabel lblLicença;
    private javax.swing.JLabel lblN_Camisa;
    private javax.swing.JLabel lblNº_Camisa;
    private javax.swing.JLabel lblOpt;
    private javax.swing.JLabel lblPasses_Certos;
    private javax.swing.JLabel lblPasses_Errados;
    private javax.swing.JLabel lblPerdas;
    private javax.swing.JLabel lblPesquisa;
    private javax.swing.JLabel lblPosição;
    private javax.swing.JLabel lblProcurar;
    private javax.swing.JLabel lblPé;
    private javax.swing.JLabel lblPé_Dominante;
    private javax.swing.JLabel lblRemates_Certos;
    private javax.swing.JLabel lblRemates_Errados;
    private javax.swing.JLabel lblVermelhos;
    private javax.swing.JLabel lbl_Alvo;
    private javax.swing.JLabel lbl_Bola;
    private javax.swing.JLabel lbl_Convocado;
    private javax.swing.JLabel lbl_Disciplina;
    private javax.swing.JLabel lbl_Força;
    private javax.swing.JLabel lbl_Posição;
    private JPanelRounder.PanelRound panelCard_Principal;
    private javax.swing.JPanel panelCentral;
    private JPanelRounder.PanelRound panelChart;
    private JPanelRounder.PanelRound panelDadosGerais;
    private JPanelRounder.PanelRound panelDadosJogador;
    private javax.swing.JPanel panelDesign;
    private JPanelRounder.PanelRound panelFotodoJogador;
    private javax.swing.JPanel panelLegend;
    private JPanelRounder.PanelRound panelProcurar;
    private JPanelRounder.PanelRound panelRound2;
    private javax.swing.JPanel panelTags;
    private javax.swing.JPanel panelTopo;
    private javax.swing.JScrollPane sp;
    private javax.swing.JScrollPane spTable;
    private controle.Table table;
    private textfield.CampoTexto txtLicença;
    private controle.SearchText txtProcurar;
    private textfield.CampoTexto txt_Nome_Torneio;
    // End of variables declaration//GEN-END:variables
}
