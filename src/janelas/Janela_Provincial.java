package janelas;

import Notification.Notification;
import UTIL.FotoPerfil;
import UTIL.ManipularImagem;
import static UTIL.ManipularImagem.redimensionarProporcional;
import borda_arredondada.RoundedBorder;
import com.formdev.flatlaf.FlatLightLaf;
import static com.lowagie.text.SpecialSymbol.index;
import com.raven.chart.LegendItem;
import com.raven.chart.ModelChart;
import com.raven.chart.ModelLegend;
import com.raven.chart.blankchart.BlankPlotChart;
import com.raven.chart.blankchart.BlankPlotChatRender;
import com.raven.chart.blankchart.SeriesSize;
import conexaoBD.ConnectionFactory;
import controle.ImagensDao;
import controle.LimiteNumeros;
import controle.LimiteTexto;
import controle.ScrollBarCustom;
import controleDao.Cad_Jogadores_Dao;
import controleDao.Cad_Provincial_Dao;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.Timer;
import modelo.Cad_Jogadores_Bean;
import modelo.Cad_Provincial_Bean;
import net.miginfocom.swing.MigLayout;
import visao.TelaPrincipal;
import controle.LimiteTexto;
import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JSeparator;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;


public class Janela_Provincial extends javax.swing.JPanel {
    File arquivoSelecionado;
    private boolean ajustando = false;
    private String ultimoTexto = "";
    private List<Cad_Jogadores_Bean> resultados = new ArrayList<>();
    private int index = 0;
    private JButton btnAdicionar;
    private JPanel panelTags;
    byte[] licencaBytes = null;
    private byte[] fotoAtual;
    
    public Janela_Provincial() {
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
    
        panelCentral.setLayout(new MigLayout(
        "insets 0, fill",
        "[grow]",
        "[top]"
        ));
        panelCentral.setBackground(new Color(245, 247, 250));
        panelCentral.setOpaque(false);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        comboEpoca.setPreferredSize(new Dimension(140, 35));
        comboJornada.setPreferredSize(new Dimension(140, 35));
        
        JPanel wrapperScroll = new JPanel(new MigLayout(
        "insets 0, fill",
        "[grow]",
        "[top]"
        )) {
           /* @Override
            public Dimension getPreferredSize() {
                if (getParent() != null) {
                    return new Dimension(getParent().getWidth(), super.getPreferredSize().height);
                }
                return super.getPreferredSize();
            }*/
        };
        wrapperScroll.setOpaque(false);
        
        panelTopo.removeAll();
        panelTopo.setLayout(new MigLayout(
            "insets 10, fillx",
            "[left][grow][right]",
            "[]"
        ));

    panelTopo.add(TítuloTopo("Provincial-Dados Estatísticos"), "align left");

    panelTopo.add(new JLabel(), "growx, pushx"); // ESPAÇO FLEXÍVEL

    panelTopo.add(comboEpoca, "align right, w 150!, h 35!");
    panelTopo.add(comboJornada, "align right, w 150!, h 35!");
    
    
        // CONTEÚDO ==========================

        JPanel panelConteudo = new JPanel(new MigLayout(
        "insets 10, gap 10, fill",
        "[215!][grow]",   // 👈 foto fixa + body flexível
        "[top][top]"      // 👈 linha 0 = topo, linha 1 = conteúdo
        ));

        panelConteudo.setBackground(Color.RED);
        panelConteudo.setOpaque(false);
        // TOPO ocupa as 2 colunas
        panelConteudo.add(panelTopo, "span 2, growx, wrap");

        // FOTO (coluna 0)
        panelConteudo.add(panelFoto, "w 215!, top");

        // BODY (coluna 1)
        panelConteudo.add(panelBody, "growx");
        wrapperScroll.add(panelConteudo, "alignx center, top, w min(90%,900px)");
        //panelCentral.add(panelConteudo,"alignx center, top, w 900!");
    
    
       criarPainelForm();
    
        /*txtNomeCompleto.setText("Nome de um Jogador...");
        txtNomeCompleto.setForeground(Color.GRAY);*/
        
    // 🔥 RECRIA LAYOUT
        panelTopo.setBackground(new Color(255, 255, 255));
        panelFoto.setBackground(new Color(255, 255, 255));
        panelFoto.setGradientColor(new Color(255, 255, 255));
        panelRound2.setBackground(new Color(255, 255, 255));
        panelRound2.setGradientColor(new Color(255, 255, 255));
        panelBody.setBackground(new Color(255, 255, 255));
        panelBody.setGradientColor(new Color(255, 255, 255));
        
        
        panelResumo_do_Jogo.setBackground(new Color(255, 255, 255));
        panelPosse_de_Bola.setBackground(new Color(255, 255, 255));
        panelDisputa_Física.setBackground(new Color(255, 255, 255));
        panelProdução_Ofensiva.setBackground(new Color(255, 255, 255));
        panelDisciplinar.setBackground(new Color(255, 255, 255));
        panelFooter.setBackground(new Color(255, 255, 255));
        
        lblFoto.setIcon(iconePadrao);        
        lblFoto.setHorizontalAlignment(JLabel.CENTER);
        lblFoto.setVerticalAlignment(JLabel.CENTER);
        //lblFoto.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 3));
        
        // BOTÃO CANCELAR
        btnCancelar.setColor2(new Color(255, 255, 255));
        btnCancelar.setColor1(new Color(255, 255, 255));
        btnCancelar.setForeground(new Color(37, 99, 235));
        btnCancelar.setRadius(30);
        btnCancelar.setBorder(
        new RoundedBorder(30, new Color(44, 98, 225), 1.5f)
        );
        // BOTÃO CONFIRMAR
        btnConfirmar.setColor2(new Color(44, 98, 225));
        btnConfirmar.setColor1(new Color(44, 98, 225));
        btnConfirmar.setForeground(new Color(255, 255, 255));
        btnConfirmar.setRadius(20);
        
        // BOTÃO VER ARQUIVO PDF
        btnVerArquivo.setBackground(new Color(44, 98, 225));
        btnVerArquivo.setForeground(new Color(255, 255, 255));
        btnVerArquivo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        txtNomeCompleto.setDocument(new LimiteTexto(25));      
        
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
        
        somenteNumeros();
                   
        }
    
    private JLabel TítuloTopo(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(75, 85, 99)); // cor padrão
    label.setFont(new Font("Poppins", Font.BOLD, 18));
    return label;
    }
    
     private JLabel Título(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(75, 85, 99)); // cor padrão
    label.setFont(new Font("Poppins", Font.BOLD, 15));
    return label;
}
     private JLabel subTítulo(String texto) {
    JLabel label = new JLabel(texto);
    label.setForeground(new Color(31, 41, 55)); // cor padrão
    label.setFont(new Font("Poppins", Font.PLAIN, 13));
    return label;
} 
    
    private void somenteNumeros(){
    
    ((AbstractDocument) txtTempo.getDocument()).setDocumentFilter(new DocumentFilter() {
    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
            throws BadLocationException {

        if (string.matches("[0-9 ]+")) {
            super.insertString(fb, offset, string, attr);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
            throws BadLocationException {

        if (text.matches("[0-9 ]*")) {
            super.replace(fb, offset, length, text, attrs);
        }
    }
    });
       
    }
    // ===== Abrir PDF =====
    private void abrirPDF() {

      if (licencaBytes != null) {
        try {
            File temp = File.createTempFile("licenca_", ".pdf");
            Files.write(temp.toPath(), licencaBytes);
            Desktop.getDesktop().open(temp); // abre no visualizador padrão
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao abrir licença");
        }
    } else {
        JOptionPane.showMessageDialog(null, "Nenhuma licença disponível");
    } 
    }
    
     private JSeparator criarSeparador() {
    JSeparator s = new JSeparator();
    s.setPreferredSize(new Dimension(1, 1));
    s.setForeground(new Color(220, 220, 220));
    return s;
}

private void criarPainelForm() {

    String campo = "w min(100%,900px)";
    //String campo2Colunas = "w min(100%,900px)";
    String campoBotão = "w 100%, h 38!";
    String campoSpinner = "w 100%, h 38!";

    panelBody.removeAll();

    // =========================
    // 🔥 PANEL BODY (VERTICAL)
    // =========================
    panelBody.setLayout(new MigLayout(
    "insets 0, gap 20, fillx, wrap 1",
    "[grow, fill]"
    ));

    // =========================
    // 🔹 IDENTIFICAÇÃO (LISTA)
    // =========================
    JPanel panelIden = new JPanel(new MigLayout(
        "wrap 1, insets 0, gap 10, fillx",
        "[grow]"
    ));
    //panelIden.setBackground(new Color(255, 255, 255));
    panelIden.setOpaque(false);
    panelIden.add(Título("Identificação"), "h 40!, wrap");
    panelIden.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    panelIden.add(subTítulo("Pé Dominante"));
    panelIden.add(comboPé, campo);

    panelIden.add(subTítulo("Posição"));
    panelIden.add(comboPosição, campo);

    panelIden.add(subTítulo("Nº Camisa"));
    panelIden.add(spinnerNº_da_Camisa, campoSpinner);
    panelIden.add(criarSeparador(), "growx, h 2!, gapbottom 3");

    panelBody.add(panelIden, "growx");

    // =========================
    // 🔹 RESUMO DO JOGO (LISTA)
    // =========================
    JPanel panelResumo = new JPanel(new MigLayout(
        "wrap 1, insets 0, gap 10, fillx",
        "[grow]"
    ));
 
    panelResumo.setOpaque(false);
    panelResumo.add(Título("Resumo do Jogo"));
    panelResumo.add(criarSeparador(), "growx, h 2!, gapbottom 3");

    panelResumo.add(subTítulo("Jogos"));
    panelResumo.add(spinnerJogos, campoSpinner);

    panelResumo.add(subTítulo("Golos"));
    panelResumo.add(spinnerGolos, campoSpinner);

    panelResumo.add(subTítulo("Tempo (min)"));
    panelResumo.add(txtTempo, campo);
    panelResumo.add(criarSeparador(), "growx, h 2!, gapbottom 3");

    panelBody.add(panelResumo, "growx");

    // =========================
    // 🔧 FUNÇÃO 2 COLUNAS
    // =========================
    java.util.function.Function<String, JPanel> secao = (titulo) -> {
        JPanel p = new JPanel(new MigLayout(
            "wrap 2, insets 0, gap 10, fillx",
            "[grow, fill][grow, fill]"
        ));
        p.add(Título(titulo), "wrap");
        p.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
        p.setBackground(new Color(255, 255, 255));
        p.setOpaque(false);
        return p;
    };

    // =========================
    // 🔹 POSSE DE BOLA
    // =========================
    JPanel posse = secao.apply("Posse de Bola");

    posse.add(subTítulo("Passe Certo"));
    posse.add(subTítulo("Passe Errado"));

    posse.add(spinnerPasse_Certo, campoSpinner);
    posse.add(spinnerPasse_Errado, campoSpinner);

    posse.add(subTítulo("Perdas"));
    posse.add(subTítulo("Fora de Jogo"));

    posse.add(spinnerPerdas, campoSpinner);
    posse.add(spinnerFora_de_Jogo, campoSpinner);
    posse.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 3");

    panelBody.add(posse, "growx");

    // =========================
    // 🔹 DISPUTA FÍSICA
    // =========================
    JPanel disputa = secao.apply("Disputa Física");

    disputa.add(subTítulo("Duelos Ganhos"));
    disputa.add(subTítulo("Duelos Perdidos"));

    disputa.add(spinnerDuelos_Ganhos, campoSpinner);
    disputa.add(spinnerDuelos_Perdidos, campoSpinner);

    disputa.add(subTítulo("Falta Cometida"));
    disputa.add(subTítulo("Falta Sofrida"));

    disputa.add(spinnerFalta_Cometida, campoSpinner);
    disputa.add(spinnerFalta_Sofrida, campoSpinner);
    disputa.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 3");

    panelBody.add(disputa, "growx");

    // =========================
    // 🔹 PRODUÇÃO OFENSIVA
    // =========================
    JPanel ofensiva = secao.apply("Produção Ofensiva");

    ofensiva.add(subTítulo("Remates Certos"));
    ofensiva.add(subTítulo("Remates Errados"));

    ofensiva.add(spinnerRemates_Certos, campoSpinner);
    ofensiva.add(spinnerRemates_Errados, campoSpinner);

    ofensiva.add(subTítulo("Oportunidades"));
    ofensiva.add(subTítulo("Cruzamentos Certos"));

    ofensiva.add(comboOpt, campoSpinner);
    ofensiva.add(spinnerCruz_Certos, campoSpinner);

    ofensiva.add(subTítulo("Cruzamentos Errados"));
    ofensiva.add(subTítulo("Livres Certos"));

    ofensiva.add(spinnerCruz_Errados, campoSpinner);
    ofensiva.add(spinnerLivres_Certos, campoSpinner);
       
    ofensiva.add(subTítulo("Livres Errados"));
    ofensiva.add(subTítulo("Cantos Certos"));

    ofensiva.add(spinnerLivres_Errados, campoSpinner);
    ofensiva.add(spinnerCantos_Certos, campoSpinner);
    
    ofensiva.add(subTítulo("Cantos Errados"));
    ofensiva.add(subTítulo("Assistência"));

    ofensiva.add(spinnerCantos_Errados, campoSpinner);
    ofensiva.add(spinnerAssis, campoSpinner);
    
    ofensiva.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 3");

    panelBody.add(ofensiva, "growx");

    // =========================
    // 🔹 DISCIPLINAR
    // =========================
    JPanel disciplinar = secao.apply("Disciplinar");

    disciplinar.add(subTítulo("Amarelos"));
    disciplinar.add(subTítulo("Vermelhos"));

    disciplinar.add(spinnerAmarelo, campoSpinner);
    disciplinar.add(spinnerVermelho, campoSpinner);
    disciplinar.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 3");

    panelBody.add(disciplinar, "growx");

    // =========================
    // 🔹 BOTÕES
    // =========================
    JPanel footer = new JPanel(new MigLayout(
        "insets 0, gap 10, fillx",
        "[grow][grow]"
    ));
    footer.setOpaque(false);
    footer.add(btnConfirmar, campoBotão);
    footer.add(btnCancelar, campoBotão);

    panelBody.add(footer, "growx");
//================================================
    panelFoto.removeAll();

    panelFoto.setLayout(new MigLayout(
        "wrap 1, insets 0, gap 10, fillx",
        "[grow]"
    ));

    panelFoto.add(Título("Foto do Jogador"), "h 40!, align center, wrap");
    panelFoto.add(criarSeparador(), "growx, h 2!, wrap");

    panelRound2.removeAll();
    panelRound2.setLayout(new MigLayout("wrap 1", "[grow]"));
    panelRound2.setPreferredSize(new Dimension(180, 180));

    panelFoto.add(panelRound2, "center");
    panelRound2.add(lblFoto, "w 145!, h 180!");
    
    panelFoto.add(new JLabel("Nome do Jogador"), "align center");
    txtNomeCompleto.setPreferredSize(new Dimension(180, 38));
    panelFoto.add(txtNomeCompleto, "growx, h 38!");

    panelFoto.add(new JLabel("ID"), "center");
    //lblID.setPreferredSize(new Dimension(0, 20));
    panelFoto.add(lblID, "h 10!, center");

    panelFoto.add(new JLabel("Licença"), "align center");
    btnVerArquivo.setPreferredSize(new Dimension(80, 38));
    panelFoto.add(txtLicença, "w 190!, h 38!");
    panelFoto.add(btnVerArquivo, "growx, h 38!");
    
    panelFoto.add(new JLabel("Escalão"), "align center");
    lblEscalão.setPreferredSize(new Dimension(0, 38));
    panelFoto.add(lblEscalão, "center, h 38!");
    
    panelFoto.add(new JLabel("Convocado"),"align center");
    panelFoto.add(comboConvocado, "growx, h 38!");
    comboConvocado.setPreferredSize(new Dimension(180, 38));
    // =========================
    // 🔄 REFRESH PANELFOTO
    // =========================
    
    panelFoto.revalidate();
    panelFoto.repaint();
    
    // 🔄 REFRESH PANEL BODY
    // =========================
    
    panelBody.revalidate();
    panelBody.repaint();
    
}

    private void limparCamposDadosPessoais () {
        
    comboEpoca.setSelectedIndex(0);
    comboConvocado.setSelectedIndex(0);
    comboJornada.setSelectedIndex(0);
    txtNomeCompleto.setText("");
    lblEscalão.setText("");
    lblID.setText("");
    comboPé.setSelectedIndex(0);
    spinnerNº_da_Camisa.setValue(0);
    comboPosição.setSelectedIndex(0);
    txtLicença.setText(""); 
    lblFoto.setIcon(iconePadrao);
    spinnerJogos.setValue(0);
    spinnerGolos.setValue(0);
    txtTempo.setText("");
    spinnerDuelos_Ganhos.setValue(0);
    spinnerDuelos_Perdidos.setValue(0);
    spinnerPasse_Certo.setValue(0);
    spinnerPasse_Errado.setValue(0);
    spinnerLivres_Certos.setValue(0);
    spinnerLivres_Errados.setValue(0);
    spinnerCruz_Certos.setValue(0);
    spinnerCruz_Errados.setValue(0);
    comboOpt.setSelectedIndex(0);
    spinnerRemates_Certos.setValue(0);
    spinnerRemates_Errados.setValue(0);
    spinnerCantos_Certos.setValue(0);
    spinnerCantos_Errados.setValue(0);
    spinnerFalta_Cometida.setValue(0);
    spinnerFalta_Sofrida.setValue(0);
    spinnerFora_de_Jogo.setValue(0);
    spinnerAssis.setValue(0);
    spinnerPerdas.setValue(0);
    spinnerAmarelo.setValue(0);
    spinnerVermelho.setValue(0);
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
    // Ícone padrão da foto
    Icon iconePadrao = new ImageIcon(getClass().getResource("/icon/icons8-convidado-masculino-100.png"));
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sp = new javax.swing.JScrollPane();
        panelCentral = new javax.swing.JPanel();
        panelTopo = new javax.swing.JPanel();
        comboJornada = new combo_suggestion.ComboBoxSuggestion();
        lblCadastroProvincial = new javax.swing.JLabel();
        comboEpoca = new combo_suggestion.ComboBoxSuggestion();
        panelFoto = new JPanelRounder.PanelRound();
        panelRound2 = new JPanelRounder.PanelRound();
        lblFoto = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblID = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        txtLicença = new textfield.CampoTexto();
        jLabel14 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        lblEscalão = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        txtNomeCompleto = new textfield.CampoTexto();
        comboConvocado = new combo_suggestion.ComboBoxSuggestion();
        jLabel76 = new javax.swing.JLabel();
        btnVerArquivo = new javax.swing.JButton();
        panelBody = new JPanelRounder.PanelRound();
        jLabel45 = new javax.swing.JLabel();
        panelPosse_de_Bola = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        spinnerPasse_Certo = new javax.swing.JSpinner();
        spinnerPasse_Errado = new javax.swing.JSpinner();
        jLabel49 = new javax.swing.JLabel();
        spinnerPerdas = new javax.swing.JSpinner();
        spinnerFora_de_Jogo = new javax.swing.JSpinner();
        jLabel52 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        panelResumo_do_Jogo = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        spinnerJogos = new javax.swing.JSpinner();
        spinnerGolos = new javax.swing.JSpinner();
        jLabel60 = new javax.swing.JLabel();
        txtTempo = new textfield.CampoTexto();
        panelFooter = new javax.swing.JPanel();
        btnConfirmar = new buttonGradient.ButtonGradient();
        btnCancelar = new buttonGradient.ButtonGradient();
        jLabel19 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        panelDisputa_Física = new javax.swing.JPanel();
        jLabel50 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        spinnerDuelos_Ganhos = new javax.swing.JSpinner();
        spinnerDuelos_Perdidos = new javax.swing.JSpinner();
        jLabel55 = new javax.swing.JLabel();
        spinnerFalta_Cometida = new javax.swing.JSpinner();
        spinnerFalta_Sofrida = new javax.swing.JSpinner();
        jLabel57 = new javax.swing.JLabel();
        panelProdução_Ofensiva = new javax.swing.JPanel();
        jLabel63 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        spinnerRemates_Certos = new javax.swing.JSpinner();
        spinnerRemates_Errados = new javax.swing.JSpinner();
        jLabel65 = new javax.swing.JLabel();
        spinnerCruz_Certos = new javax.swing.JSpinner();
        jLabel66 = new javax.swing.JLabel();
        spinnerCruz_Errados = new javax.swing.JSpinner();
        jLabel68 = new javax.swing.JLabel();
        spinnerLivres_Certos = new javax.swing.JSpinner();
        jLabel69 = new javax.swing.JLabel();
        spinnerLivres_Errados = new javax.swing.JSpinner();
        jLabel70 = new javax.swing.JLabel();
        spinnerCantos_Certos = new javax.swing.JSpinner();
        jLabel71 = new javax.swing.JLabel();
        spinnerCantos_Errados = new javax.swing.JSpinner();
        jLabel75 = new javax.swing.JLabel();
        spinnerAssis = new javax.swing.JSpinner();
        jLabel80 = new javax.swing.JLabel();
        comboOpt = new combo_suggestion.ComboBoxSuggestion();
        jLabel67 = new javax.swing.JLabel();
        panelDisciplinar = new javax.swing.JPanel();
        jLabel72 = new javax.swing.JLabel();
        spinnerAmarelo = new javax.swing.JSpinner();
        spinnerVermelho = new javax.swing.JSpinner();
        jLabel73 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        spinnerNº_da_Camisa = new javax.swing.JSpinner();
        comboPosição = new combo_suggestion.ComboBoxSuggestion();
        comboPé = new combo_suggestion.ComboBoxSuggestion();
        jLabel56 = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(765, 1590));
        setLayout(new java.awt.BorderLayout());

        sp.setPreferredSize(new java.awt.Dimension(765, 1550));

        panelCentral.setPreferredSize(new java.awt.Dimension(765, 1550));

        panelTopo.setOpaque(false);

        comboJornada.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Jornada", "1º Jornada", "2º Jornada", "3º Jornada", "4º Jornada", "5º Jornada", "6º Jornada", "7º Jornada", "8º Jornada", "9º Jornada", "10º Jornada", "11º Jornada", "12º Jornada", "13º Jornada", "14º Jornada", "15º Jornada", "16º Jornada", "17º Jornada", "18º Jornada", "19º Jornada", "20º Jornada", "21º Jornada", "22º Jornada", "23º Jornada", "24º Jornada", "25º Jornada", "26º Jornada", "27º Jornada", "28º Jornada", "29º Jornada", "30º Jornada", "31º Jornada", "32º Jornada", "33º Jornada", "34º Jornada", "35º Jornada", "36º Jornada", "37º Jornada", "38º Jornada", "39º Jornada", "40º Jornada", "41º Jornada", "42º Jornada", "43º Jornada", "44º Jornada", "45º Jornada", "46º Jornada", "47º Jornada", "48º Jornada", "49º Jornada", "50º Jornada" }));
        comboJornada.addActionListener(this::comboJornadaActionPerformed);

        lblCadastroProvincial.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblCadastroProvincial.setText("Cadastro Provincial");

        comboEpoca.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Epoca", "2026/27", "2027/28", "2028/29", "2029/30" }));
        comboEpoca.addActionListener(this::comboEpocaActionPerformed);

        javax.swing.GroupLayout panelTopoLayout = new javax.swing.GroupLayout(panelTopo);
        panelTopo.setLayout(panelTopoLayout);
        panelTopoLayout.setHorizontalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTopoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCadastroProvincial)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 203, Short.MAX_VALUE)
                .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboJornada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelTopoLayout.setVerticalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTopoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboJornada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCadastroProvincial)
                    .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelFoto.setPreferredSize(new java.awt.Dimension(214, 581));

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

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Foto do Jogador");

        lblID.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel15.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel15.setText("ID:");

        txtLicença.setEditable(false);
        txtLicença.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setText("Licença");

        jLabel16.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel16.setText("Escalão");

        lblEscalão.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel46.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel46.setText("Nome do Jogador");

        txtNomeCompleto.setBackground(new java.awt.Color(242, 242, 242));
        txtNomeCompleto.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtNomeCompletoFocusLost(evt);
            }
        });
        txtNomeCompleto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtNomeCompletoMouseClicked(evt);
            }
        });
        txtNomeCompleto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNomeCompletoKeyReleased(evt);
            }
        });

        comboConvocado.setBackground(new java.awt.Color(242, 242, 242));
        comboConvocado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Convocado", "Sim", "Não" }));

        jLabel76.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel76.setText("Convocado");

        btnVerArquivo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        btnVerArquivo.setText("Ver Arquivo");
        btnVerArquivo.addActionListener(this::btnVerArquivoActionPerformed);

        javax.swing.GroupLayout panelFotoLayout = new javax.swing.GroupLayout(panelFoto);
        panelFoto.setLayout(panelFotoLayout);
        panelFotoLayout.setHorizontalGroup(
            panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel14)
                    .addGroup(panelFotoLayout.createSequentialGroup()
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblID, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel46)
                    .addComponent(jLabel16)
                    .addComponent(jLabel76)
                    .addComponent(lblEscalão, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(comboConvocado, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtNomeCompleto, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtLicença, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(btnVerArquivo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelFotoLayout.setVerticalGroup(
            panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotoLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel2)
                .addGap(6, 6, 6)
                .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNomeCompleto, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblID, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelFotoLayout.createSequentialGroup()
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtLicença, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(21, 21, 21)
                .addComponent(btnVerArquivo)
                .addGap(18, 18, 18)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblEscalão, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboConvocado, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(899, Short.MAX_VALUE))
        );

        panelBody.setPreferredSize(new java.awt.Dimension(509, 594));

        jLabel45.setBackground(new java.awt.Color(0, 0, 0));
        jLabel45.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel45.setText("Identificação");

        panelPosse_de_Bola.setBackground(new java.awt.Color(153, 102, 255));

        jLabel47.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel47.setText("Passe Certo");

        jLabel51.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel51.setText("Perdas");

        spinnerPasse_Certo.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerPasse_Certo.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        spinnerPasse_Errado.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerPasse_Errado.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        jLabel49.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel49.setText("Passe Errado");

        spinnerPerdas.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerPerdas.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        spinnerFora_de_Jogo.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerFora_de_Jogo.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel52.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel52.setText("Fora de Jogo");

        javax.swing.GroupLayout panelPosse_de_BolaLayout = new javax.swing.GroupLayout(panelPosse_de_Bola);
        panelPosse_de_Bola.setLayout(panelPosse_de_BolaLayout);
        panelPosse_de_BolaLayout.setHorizontalGroup(
            panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPosse_de_BolaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPosse_de_BolaLayout.createSequentialGroup()
                        .addGroup(panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel47)
                            .addComponent(spinnerPasse_Certo, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                        .addGroup(panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel49)
                            .addComponent(spinnerPasse_Errado, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPosse_de_BolaLayout.createSequentialGroup()
                        .addGroup(panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spinnerPerdas, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel51))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spinnerFora_de_Jogo, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel52))))
                .addContainerGap())
        );
        panelPosse_de_BolaLayout.setVerticalGroup(
            panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPosse_de_BolaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelPosse_de_BolaLayout.createSequentialGroup()
                        .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerPasse_Certo, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelPosse_de_BolaLayout.createSequentialGroup()
                        .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerPasse_Errado, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelPosse_de_BolaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spinnerPerdas, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spinnerFora_de_Jogo, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel48.setBackground(new java.awt.Color(0, 0, 0));
        jLabel48.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel48.setText("Posse de Bola");

        panelResumo_do_Jogo.setBackground(new java.awt.Color(255, 151, 50));

        jLabel13.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(153, 153, 153));
        jLabel13.setText("Tempo");

        jLabel59.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel59.setForeground(new java.awt.Color(153, 153, 153));
        jLabel59.setText("Jogos");

        spinnerJogos.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerJogos.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        spinnerGolos.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerGolos.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel60.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel60.setForeground(new java.awt.Color(153, 153, 153));
        jLabel60.setText("Golos");

        txtTempo.setName(""); // NOI18N

        javax.swing.GroupLayout panelResumo_do_JogoLayout = new javax.swing.GroupLayout(panelResumo_do_Jogo);
        panelResumo_do_Jogo.setLayout(panelResumo_do_JogoLayout);
        panelResumo_do_JogoLayout.setHorizontalGroup(
            panelResumo_do_JogoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelResumo_do_JogoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelResumo_do_JogoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel13)
                    .addComponent(jLabel59)
                    .addComponent(spinnerJogos, javax.swing.GroupLayout.DEFAULT_SIZE, 187, Short.MAX_VALUE)
                    .addComponent(spinnerGolos)
                    .addComponent(jLabel60)
                    .addComponent(txtTempo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelResumo_do_JogoLayout.setVerticalGroup(
            panelResumo_do_JogoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelResumo_do_JogoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel59, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(spinnerJogos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(txtTempo, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel60, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(spinnerGolos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnConfirmar.setText("Confirmar");
        btnConfirmar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnConfirmar.addActionListener(this::btnConfirmarActionPerformed);

        btnCancelar.setText("Cancelar");
        btnCancelar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        javax.swing.GroupLayout panelFooterLayout = new javax.swing.GroupLayout(panelFooter);
        panelFooter.setLayout(panelFooterLayout);
        panelFooterLayout.setHorizontalGroup(
            panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFooterLayout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelFooterLayout.setVerticalGroup(
            panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFooterLayout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addGroup(panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jLabel19.setBackground(new java.awt.Color(0, 0, 0));
        jLabel19.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel19.setText("Resumo do Jogo");

        jLabel62.setBackground(new java.awt.Color(0, 0, 0));
        jLabel62.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel62.setText("Disputa Física");

        panelDisputa_Física.setBackground(new java.awt.Color(153, 102, 255));

        jLabel50.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel50.setText("Duelos Ganhos");

        jLabel53.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel53.setText("Falta Cometida");

        spinnerDuelos_Ganhos.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerDuelos_Ganhos.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        spinnerDuelos_Perdidos.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerDuelos_Perdidos.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        jLabel55.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel55.setText("Duelos Perdidos");

        spinnerFalta_Cometida.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerFalta_Cometida.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        spinnerFalta_Sofrida.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerFalta_Sofrida.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel57.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel57.setText("Falta Sofrida");

        javax.swing.GroupLayout panelDisputa_FísicaLayout = new javax.swing.GroupLayout(panelDisputa_Física);
        panelDisputa_Física.setLayout(panelDisputa_FísicaLayout);
        panelDisputa_FísicaLayout.setHorizontalGroup(
            panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDisputa_FísicaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDisputa_FísicaLayout.createSequentialGroup()
                        .addGroup(panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel50)
                            .addComponent(spinnerDuelos_Ganhos, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel55)
                            .addComponent(spinnerDuelos_Perdidos, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDisputa_FísicaLayout.createSequentialGroup()
                        .addGroup(panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spinnerFalta_Cometida, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel53))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spinnerFalta_Sofrida, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel57))))
                .addContainerGap())
        );
        panelDisputa_FísicaLayout.setVerticalGroup(
            panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDisputa_FísicaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelDisputa_FísicaLayout.createSequentialGroup()
                        .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerDuelos_Ganhos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDisputa_FísicaLayout.createSequentialGroup()
                        .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerDuelos_Perdidos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDisputa_FísicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spinnerFalta_Cometida, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spinnerFalta_Sofrida, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelProdução_Ofensiva.setBackground(new java.awt.Color(153, 102, 255));

        jLabel63.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel63.setText("Remates Certos");

        jLabel64.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel64.setText("Oportunidades");

        spinnerRemates_Certos.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerRemates_Certos.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        spinnerRemates_Errados.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerRemates_Errados.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        jLabel65.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel65.setText("Remates Errados");

        spinnerCruz_Certos.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerCruz_Certos.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel66.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel66.setText("Cruzamentos Certos");

        spinnerCruz_Errados.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerCruz_Errados.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel68.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel68.setText("Cruzamentos Errados");

        spinnerLivres_Certos.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerLivres_Certos.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel69.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel69.setText("Livres Certos");

        spinnerLivres_Errados.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerLivres_Errados.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel70.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel70.setText("Livres Errados");

        spinnerCantos_Certos.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerCantos_Certos.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel71.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel71.setText("Cantos Certos");

        spinnerCantos_Errados.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerCantos_Errados.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel75.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel75.setText("Cantos Errados");

        spinnerAssis.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerAssis.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        jLabel80.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel80.setText("Assistência");

        comboOpt.setBackground(new java.awt.Color(242, 242, 242));
        comboOpt.setForeground(new java.awt.Color(204, 204, 204));
        comboOpt.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1º P", "2º P", "2" }));

        javax.swing.GroupLayout panelProdução_OfensivaLayout = new javax.swing.GroupLayout(panelProdução_Ofensiva);
        panelProdução_Ofensiva.setLayout(panelProdução_OfensivaLayout);
        panelProdução_OfensivaLayout.setHorizontalGroup(
            panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel63)
                            .addComponent(spinnerRemates_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel65)
                            .addComponent(spinnerRemates_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelProdução_OfensivaLayout.createSequentialGroup()
                        .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel64)
                            .addComponent(comboOpt, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                                .addComponent(jLabel66)
                                .addGap(70, 70, 70))
                            .addComponent(spinnerCruz_Certos)))
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spinnerCruz_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel68))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spinnerLivres_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel69)))
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spinnerLivres_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel70)
                            .addComponent(spinnerCantos_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel75))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(spinnerCantos_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel71))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(spinnerAssis, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel80)))))
                .addContainerGap())
        );
        panelProdução_OfensivaLayout.setVerticalGroup(
            panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerRemates_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addComponent(jLabel65, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerRemates_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel64, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel66, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spinnerCruz_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboOpt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addComponent(jLabel68, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerCruz_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addComponent(jLabel69, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerLivres_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelProdução_OfensivaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addComponent(jLabel70, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerLivres_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel75, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerCantos_Errados, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelProdução_OfensivaLayout.createSequentialGroup()
                        .addComponent(jLabel71, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerCantos_Certos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel80, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerAssis, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        jLabel67.setBackground(new java.awt.Color(0, 0, 0));
        jLabel67.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel67.setText("Produção Ofensiva");

        panelDisciplinar.setBackground(new java.awt.Color(255, 0, 153));

        jLabel72.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel72.setText("Amarelo");

        spinnerAmarelo.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        spinnerVermelho.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel73.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel73.setText("Vermelho");

        javax.swing.GroupLayout panelDisciplinarLayout = new javax.swing.GroupLayout(panelDisciplinar);
        panelDisciplinar.setLayout(panelDisciplinarLayout);
        panelDisciplinarLayout.setHorizontalGroup(
            panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDisciplinarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spinnerAmarelo, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel72))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel73)
                    .addComponent(spinnerVermelho, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        panelDisciplinarLayout.setVerticalGroup(
            panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDisciplinarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDisciplinarLayout.createSequentialGroup()
                        .addComponent(jLabel72, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerAmarelo, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDisciplinarLayout.createSequentialGroup()
                        .addComponent(jLabel73, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerVermelho, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        jLabel74.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel74.setText("Disciplinar");

        jLabel54.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(102, 102, 102));
        jLabel54.setText("Pé Dominante");

        jLabel58.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(153, 153, 153));
        jLabel58.setText("Nº da Camisa");

        spinnerNº_da_Camisa.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        spinnerNº_da_Camisa.setModel(new javax.swing.SpinnerNumberModel(0, 0, 99, 1));

        comboPosição.setBackground(new java.awt.Color(242, 242, 242));
        comboPosição.setForeground(new java.awt.Color(204, 204, 204));
        comboPosição.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Posição", "Goleiro", "Defesa Central", "Lateral Direito", "Lateral Esquerdo", "Trinco", "Médio Ofensivo", "Extremo Direito", "Extremo Esquerdo", "Ponta de Lança" }));

        comboPé.setBackground(new java.awt.Color(242, 242, 242));
        comboPé.setForeground(new java.awt.Color(204, 204, 204));
        comboPé.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Pé Dominante", "E", "D" }));

        jLabel56.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel56.setForeground(new java.awt.Color(153, 153, 153));
        jLabel56.setText("Posição");

        javax.swing.GroupLayout panelBodyLayout = new javax.swing.GroupLayout(panelBody);
        panelBody.setLayout(panelBodyLayout);
        panelBodyLayout.setHorizontalGroup(
            panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBodyLayout.createSequentialGroup()
                .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelDisciplinar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelProdução_Ofensiva, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(panelBodyLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(panelFooter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelBodyLayout.createSequentialGroup()
                            .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel48)
                                .addComponent(jLabel67)
                                .addComponent(jLabel62)
                                .addComponent(jLabel74)
                                .addComponent(jLabel19)
                                .addComponent(jLabel45))
                            .addGap(487, 487, 487)))
                    .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel58, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(spinnerNº_da_Camisa, javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel56)
                            .addComponent(comboPosição, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboPé, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel54)))
                    .addComponent(panelDisputa_Física, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(panelResumo_do_Jogo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelPosse_de_Bola, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelBodyLayout.setVerticalGroup(
            panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBodyLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboPé, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboPosição, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(spinnerNº_da_Camisa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelResumo_do_Jogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel48)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelPosse_de_Bola, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel62)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDisputa_Física, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel67)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelProdução_Ofensiva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel74)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDisciplinar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelFooter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelCentralLayout = new javax.swing.GroupLayout(panelCentral);
        panelCentral.setLayout(panelCentralLayout);
        panelCentralLayout.setHorizontalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelCentralLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(panelFoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelBody, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );
        panelCentralLayout.setVerticalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelBody, javax.swing.GroupLayout.DEFAULT_SIZE, 1559, Short.MAX_VALUE)
                    .addComponent(panelFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 1552, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        sp.setViewportView(panelCentral);

        add(sp, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void comboJornadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboJornadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboJornadaActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:

        // Verificar os campos se estão vazios Cad_Jogadores:

        Cad_Provincial_Bean cpb = new Cad_Provincial_Bean();
        Cad_Provincial_Dao cpdao = new Cad_Provincial_Dao();
        
        int nº_camisa = (int) spinnerNº_da_Camisa.getValue();
        int jogos = (int) spinnerJogos.getValue();
        int golos = (int) spinnerGolos.getValue();
        String tempo = txtTempo.getText();
        int passe_certo = (int) spinnerPasse_Certo.getValue();
        int passe_errado = (int) spinnerPasse_Errado.getValue();
        int perdas = (int) spinnerPerdas.getValue();
        int fora_de_jogo = (int) spinnerFora_de_Jogo.getValue();
        int duelos_ganhos = (int) spinnerDuelos_Ganhos.getValue();
        int duelos_perdidos = (int) spinnerDuelos_Perdidos.getValue();
        int falta_cometida = (int) spinnerFalta_Cometida.getValue();
        int falta_sofrida = (int) spinnerFalta_Sofrida.getValue();
        int remates_certos = (int) spinnerRemates_Certos.getValue();
        int remates_errados = (int) spinnerRemates_Errados.getValue();
        String opt = (String) comboOpt.getSelectedItem();
        int cruz_certos = (int) spinnerCruz_Certos.getValue();
        int cruz_errados = (int) spinnerCruz_Errados.getValue();
        int livres_certos = (int) spinnerLivres_Certos.getValue();
        int livres_errados = (int) spinnerLivres_Errados.getValue();
        int cantos_certos = (int) spinnerCantos_Certos.getValue();
        int cantos_errados = (int) spinnerCantos_Errados.getValue();
        int assis = (int) spinnerAssis.getValue();
        
        TelaPrincipal frame = null;
        frame = new TelaPrincipal();

        /*if (lblFoto.getIcon() == iconePadrao) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione a foto do Jogador!");
            nt.showNotification();

            return; // interrompe a ação até o usuário escolher a foto
        }*/

        if(comboEpoca.getSelectedIndex()== 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Epoca! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Epoca! ");
            nt.showNotification();

            comboEpoca.requestFocus();
            return;
        }
        
        if(comboJornada.getSelectedIndex()== 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Jornada! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Jornada! ");
            nt.showNotification();

            comboJornada.requestFocus();
            return;
        }
        if(comboConvocado.getSelectedIndex()== 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Convocado! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Convocado! ");
            nt.showNotification();

            comboConvocado.requestFocus();
            return;
        }
        //-----------------------------------------------
        
        // IDENTIFICAÇÃO---------------------------------

        if (txtNomeCompleto.getText().trim().isEmpty()) {

            //JOptionPane.showMessageDialog(null, "Preencha o campo NomeCompleto! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Ecreve o nome do Jogador! ");
            nt.showNotification();

            txtNomeCompleto.requestFocus();
        }

        else if(comboPé.getSelectedIndex()== 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Pé Dominante! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Pé Dominante! ");
            nt.showNotification();

            comboPé.requestFocus();}
  

        else if(nº_camisa == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Nº da Camisa! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Nº da Camisa! ");
            nt.showNotification();

            spinnerNº_da_Camisa.requestFocus();}
        
        else if(comboPosição.getSelectedIndex()== 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Posição! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Posição! ");
            nt.showNotification();

            comboPosição.requestFocus();}
        
        // RESUMO DO JOGO---------------------
        
       /* else if(jogos == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Jogos! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Jogos! ");
            nt.showNotification();

            spinnerJogos.requestFocus();}
        
        else if(golos == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Golos! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Golos! ");
            nt.showNotification();

            spinnerGolos.requestFocus();}
        
        else if(txtTempo.getText().trim().isEmpty()) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Tempo! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Tempo! ");
            nt.showNotification();

            txtTempo.requestFocus();}
        
        // POSSE DE BOLA------------------
        
        else if(passe_certo == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Passe Certo! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Passe Certo! ");
            nt.showNotification();

            spinnerPasse_Certo.requestFocus();}
        
        else if(passe_errado == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Passe Errado! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Passe Errado! ");
            nt.showNotification();

            spinnerPasse_Errado.requestFocus();}
        
        else if(perdas == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Perdas! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Perdas! ");
            nt.showNotification();

            spinnerPerdas.requestFocus();}
        
        else if(fora_de_jogo == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Fora de Jogo! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Fora de Jogo! ");
            nt.showNotification();

            spinnerFora_de_Jogo.requestFocus();}
        //-------------------------------------
        
        // DISPUTA FÍSICA-----------------
        
        else if(duelos_ganhos == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Duelos Ganhos! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Duelos Ganhos! ");
            nt.showNotification();

            spinnerDuelos_Ganhos.requestFocus();}
        
        else if(duelos_perdidos == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Duelos Perdidos! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Duelos Perdidos! ");
            nt.showNotification();

            spinnerDuelos_Perdidos.requestFocus();}
        
        else if(falta_cometida == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Falta cometida! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Falta Cometida! ");
            nt.showNotification();

            spinnerFalta_Cometida.requestFocus();}
        
        else if(falta_sofrida == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Falta sofrida! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Falta Sofrida! ");
            nt.showNotification();

            spinnerFalta_Sofrida.requestFocus();}
        //--------------------------------------
        
        // PRODUÇÃO OFENSIVA
        
        else if(remates_certos == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Remates Certos! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Remates Certos! ");
            nt.showNotification();

            spinnerRemates_Certos.requestFocus();}
        
        else if(remates_errados == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Remates Errados! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Remates Errados! ");
            nt.showNotification();

            spinnerRemates_Errados.requestFocus();}
        
        else if(opt == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Oportunidades! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Oportunidades! ");
            nt.showNotification();

            spinnerOportunidades.requestFocus();}
        
        else if(cruz_certos == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Cruz Certos! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Cruzamentos Certos! ");
            nt.showNotification();

            spinnerCantos_Certos.requestFocus();}
        
        else if(cruz_errados == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Cruzamentos Errados! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Cruzamentos Errados! ");
            nt.showNotification();

            spinnerCruz_Errados.requestFocus();}
        
        else if(livres_certos == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Livres Certos! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Livres Certos! ");
            nt.showNotification();

            spinnerLivres_Certos.requestFocus();}
        
        else if(livres_errados == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Livres Errados! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Livres Errados! ");
            nt.showNotification();

            spinnerLivres_Errados.requestFocus();}
        
        else if(cantos_certos == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Cantos Certos! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Cantos Certos! ");
            nt.showNotification();

            spinnerCantos_Certos.requestFocus();}
        
        else if(cantos_errados == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Cantos Errados! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Cantos Errados! ");
            nt.showNotification();

            spinnerCantos_Errados.requestFocus();}
        
        else if(assis == 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Assis! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Assistência! ");
            nt.showNotification();

            spinnerAssis.requestFocus();}*/

        else {
            // Salvar PDF na Tabela Provincial

            // Salvar Licença:

           String caminho = txtLicença.getText();

            try {
                if (caminho != null && !caminho.isEmpty() && !caminho.equals("Sem Licença")) {

                    File file = new File(caminho);

                    if (file.exists()) {
                        licencaBytes = Files.readAllBytes(file.toPath());
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();
            }

            

            cpb.setEpoca((String) comboEpoca.getSelectedItem());
            cpb.setJornadas((String) comboJornada.getSelectedItem());
            cpb.setConvocado((String) comboConvocado.getSelectedItem());
            cpb.setId(Integer.parseInt(lblID.getText()));
            cpb.setNomecompleto(txtNomeCompleto.getText().trim());
            cpb.setEscalão(lblEscalão.getText().trim());
            cpb.setPé_dominante((String) comboPé.getSelectedItem());
            cpb.setPosição((String) comboPosição.getSelectedItem());
            cpb.setNº_camisa(nº_camisa);
            cpb.setJogos(jogos);
            cpb.setTempo(tempo);
            cpb.setGolo(golos);
            cpb.setPasse_certo(passe_certo);
            cpb.setPasse_errado(passe_errado);
            cpb.setPerdas(perdas);
            cpb.setFora_de_jogo(fora_de_jogo);
            cpb.setDuelos_ganhos(duelos_ganhos);
            cpb.setDuelos_perdidos(duelos_perdidos);
            cpb.setFalta_cometida(falta_cometida);
            cpb.setFalta_sofrida(falta_sofrida);
            cpb.setRemates_certos(remates_certos);
            cpb.setRemates_errados(remates_errados);
            cpb.setOportunidade(opt);
            cpb.setCruz_certos(cruz_certos);
            cpb.setCruz_errados(cruz_errados);
            cpb.setLivres_certos(livres_certos);
            cpb.setLivres_errados(livres_errados);
            cpb.setCantos_certos(cantos_certos);
            cpb.setCantos_errados(cantos_errados);
            cpb.setAssis(assis);
            cpb.setLicença(licencaBytes);

            // Enviar foto para Tabela Provincial :

            if(lblFoto != null){

                Image img = ((ImageIcon)lblFoto.getIcon()).getImage();
                BufferedImage bi = new BufferedImage(//é a imagem na memória e que pode ser alterada
                    img.getWidth(null),
                    img.getHeight(null),
                    BufferedImage.TYPE_INT_RGB);
                Graphics2D g2 = bi.createGraphics();
                g2.drawImage(img, 0, 0, null);
                ByteArrayOutputStream buffer1 = new ByteArrayOutputStream();
                try {
                    ImageIO.write(bi, "jpg", buffer1);
                } catch (IOException ex) {
                    System.getLogger(Janela_Provincial.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }

                cpb.setFoto(buffer1.toByteArray());

            }           
                
            cpdao.Salvar(cpb);
            
            File file = new File(txtLicença.getText());

            if (!file.exists()) {
                JOptionPane.showMessageDialog(null, "Arquivo não existe!");
                return;
            }

            byte[] licencaBytes1 = licencaBytes;
                        try {
                            licencaBytes = Files.readAllBytes(file.toPath());
                        } catch (IOException ex) {
                            System.getLogger(Janela_Provincial.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                        }

            System.out.println("Bytes para salvar: " + licencaBytes.length);
                
           
            //JOptionPane.showMessageDialog(null, "Dados salvos com sucesso! ");

            Notification nt = new Notification(frame, Notification.Type.SUCCESS, Notification.Location.CENTER, "Dados salvos com sucesso! ");
            nt.showNotification();

            // Limpar os campos e a Imagem:

            lblFoto.setIcon(iconePadrao);

            // Limpar todos os campos:

            limparCamposDadosPessoais();

        }
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:

        limparCamposDadosPessoais();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void comboEpocaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboEpocaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboEpocaActionPerformed

    private void txtNomeCompletoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNomeCompletoKeyReleased
        // TODO add your handling code here:
        
       if (ajustando) return;

        String texto = txtNomeCompleto.getText().trim();

        if (texto.length() < 3) return;

        
            try {
         Cad_Jogadores_Dao dao = new Cad_Jogadores_Dao();
        // 🔥 só busca se o texto mudou
        if (!texto.equals(ultimoTexto)) {
             try {
                 resultados = dao.buscar(texto);
             } catch (SQLException ex) {
                 System.getLogger(Janela_Provincial.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
             }
            index = 0;
            ultimoTexto = texto;
        }
        } catch (Exception ex) {

            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
            ex.printStackTrace();

        } 


        try {
            

            if (resultados != null && !resultados.isEmpty())  {
                
                Cad_Jogadores_Bean jogador = resultados.get(index);

                ajustando = true;
                
                // 🔥 AUTO COMPLETE
                txtNomeCompleto.setText(jogador.getNomecompleto());
                txtNomeCompleto.setSelectionStart(texto.length());
                txtNomeCompleto.setSelectionEnd(jogador.getNomecompleto().length());      

                    // ID
                    lblID.setText(String.valueOf(jogador.getId()));

                    // Época
                    comboEpoca.setSelectedItem(jogador.getEpoca());
                    
                    lblEscalão.setText(jogador.getEscalão());

                    // FOTO ✅
                    byte[] foto = jogador.getFoto();

                    if (foto != null) {
                        ByteArrayInputStream bis = new ByteArrayInputStream(foto);
                        Image img = ImageIO.read(bis);

                        ImageIcon icon = new ImageIcon(img);
                        lblFoto.setIcon(icon);
                    } else {
                        lblFoto.setIcon(iconePadrao); // ou imagem padrão
}

                    // PDF (LICENÇA)
                   // byte[] pdfBytes = jogador.getLicença();
                    
                    licencaBytes = jogador.getLicença();
                    
                    if (licencaBytes != null && licencaBytes.length > 0) {

                    File arquivoTemp = File.createTempFile("licenca_", ".pdf");

                    try (FileOutputStream fos = new FileOutputStream(arquivoTemp)) {
                        fos.write(licencaBytes);
                    }

                    txtLicença.setText(arquivoTemp.getAbsolutePath());

                } else {

                    txtLicença.setText("Sem Licença");
                }
                  
                ajustando = false;
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(null, "Erro ao buscar dados!\nErro: " + ex.getMessage());
            ex.printStackTrace();}
        
        
        txtLicença.setPreferredSize(new Dimension(150, 38));
        txtLicença.setMinimumSize(new Dimension(150, 38));
        txtLicença.setMaximumSize(new Dimension(150, 38));
    }//GEN-LAST:event_txtNomeCompletoKeyReleased

    private void txtNomeCompletoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeCompletoFocusLost
        // TODO add your handling code here:
       
    }//GEN-LAST:event_txtNomeCompletoFocusLost

    private void txtNomeCompletoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNomeCompletoMouseClicked
        // TODO add your handling code here:
        
    }//GEN-LAST:event_txtNomeCompletoMouseClicked

    private void btnVerArquivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerArquivoActionPerformed
        // TODO add your handling code here:
        abrirPDF();
    }//GEN-LAST:event_btnVerArquivoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private buttonGradient.ButtonGradient btnCancelar;
    private buttonGradient.ButtonGradient btnConfirmar;
    private javax.swing.JButton btnVerArquivo;
    private combo_suggestion.ComboBoxSuggestion comboConvocado;
    private combo_suggestion.ComboBoxSuggestion comboEpoca;
    private combo_suggestion.ComboBoxSuggestion comboJornada;
    private combo_suggestion.ComboBoxSuggestion comboOpt;
    private combo_suggestion.ComboBoxSuggestion comboPosição;
    private combo_suggestion.ComboBoxSuggestion comboPé;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel80;
    private javax.swing.JLabel lblCadastroProvincial;
    private javax.swing.JLabel lblEscalão;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JLabel lblID;
    private JPanelRounder.PanelRound panelBody;
    private javax.swing.JPanel panelCentral;
    private javax.swing.JPanel panelDisciplinar;
    private javax.swing.JPanel panelDisputa_Física;
    private javax.swing.JPanel panelFooter;
    private JPanelRounder.PanelRound panelFoto;
    private javax.swing.JPanel panelPosse_de_Bola;
    private javax.swing.JPanel panelProdução_Ofensiva;
    private javax.swing.JPanel panelResumo_do_Jogo;
    private JPanelRounder.PanelRound panelRound2;
    private javax.swing.JPanel panelTopo;
    private javax.swing.JScrollPane sp;
    private javax.swing.JSpinner spinnerAmarelo;
    private javax.swing.JSpinner spinnerAssis;
    private javax.swing.JSpinner spinnerCantos_Certos;
    private javax.swing.JSpinner spinnerCantos_Errados;
    private javax.swing.JSpinner spinnerCruz_Certos;
    private javax.swing.JSpinner spinnerCruz_Errados;
    private javax.swing.JSpinner spinnerDuelos_Ganhos;
    private javax.swing.JSpinner spinnerDuelos_Perdidos;
    private javax.swing.JSpinner spinnerFalta_Cometida;
    private javax.swing.JSpinner spinnerFalta_Sofrida;
    private javax.swing.JSpinner spinnerFora_de_Jogo;
    private javax.swing.JSpinner spinnerGolos;
    private javax.swing.JSpinner spinnerJogos;
    private javax.swing.JSpinner spinnerLivres_Certos;
    private javax.swing.JSpinner spinnerLivres_Errados;
    private javax.swing.JSpinner spinnerNº_da_Camisa;
    private javax.swing.JSpinner spinnerPasse_Certo;
    private javax.swing.JSpinner spinnerPasse_Errado;
    private javax.swing.JSpinner spinnerPerdas;
    private javax.swing.JSpinner spinnerRemates_Certos;
    private javax.swing.JSpinner spinnerRemates_Errados;
    private javax.swing.JSpinner spinnerVermelho;
    private textfield.CampoTexto txtLicença;
    private textfield.CampoTexto txtNomeCompleto;
    private textfield.CampoTexto txtTempo;
    // End of variables declaration//GEN-END:variables
}
