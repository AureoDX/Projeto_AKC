
package janelas;

import JPanelRounder.PanelRound;
import UTIL.ManipularImagem;
import controle.LimiteTexto;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import Notification.Notification;
import UTIL.FotoPerfil;
import controle.ScrollBarCustom;
import controleDao.Cad_equipa_tecnica_Dao;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.datatransfer.DataFlavor;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.TransferHandler;
import visao.TelaPrincipal;
import modelo.Cad_equipa_tecnica_Bean;
import org.springframework.util.StringUtils;
import spinner.SpinnerFifaUI;
import textfield.CampoTexto;
import java.awt.GridLayout;
import javax.swing.Box;
import javax.swing.BoxLayout;


public class Janela_Cad_Equipa_Tecnica extends javax.swing.JPanel {
    
    BufferedImage imagem;
    File arquivoSelecionado;
   
    public Janela_Cad_Equipa_Tecnica() throws ParseException {
        initComponents();
         setOpaque(false);
         //centralizarConteudo();
         // 1. Definir o layout do painel principal (esta classe)
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbcPrincipal = new GridBagConstraints();
        gbcPrincipal.gridx = 0;
        gbcPrincipal.gridy = 0;
        gbcPrincipal.anchor = GridBagConstraints.CENTER; // Centraliza o painelCentral
        gbcPrincipal.weightx = 1;
        gbcPrincipal.weighty = 1;
        gbcPrincipal.fill = GridBagConstraints.BOTH;  // Não deixa ele esticar e perder o design
    
        // 2. Adicionar o painel central ao JFrame/JPanel pai usando as coordenadas do GridBag
        // Se o NetBeans já adicionou o panelCentral, podes precisar de re-adicioná-lo:
        this.add(sp, gbcPrincipal);
        
        panelCentralizado.setLayout(new GridBagLayout());

        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.gridx = 0;
        gbc2.gridy = 0;
        gbc2.anchor = GridBagConstraints.NORTH; // ou CENTER

        panelCentralizado.add(panelSP, gbc2);
        panelCadastroEquipa.add(spForm);
        panelCadastroEquipa.setLayout(new BorderLayout());
        panelCadastroEquipa.add(panelHeader, BorderLayout.NORTH);
        JPanel containerBody = new JPanel(new BorderLayout());
        containerBody.setPreferredSize(new Dimension(900, 350));
        containerBody.add(spForm, BorderLayout.CENTER);

        panelCadastroEquipa.add(containerBody, BorderLayout.CENTER);
        //panelCentralizado.setLayout(new BoxLayout(panelCentralizado, BoxLayout.Y_AXIS));
        //panelHeader.setPreferredSize(new Dimension(740, 814));
           
       // 🔥 RECRIA LAYOUT
       // criarPainelFormulario();
        panelSP.setBackground(new Color(255, 255, 255));
        //panelSP.setGradientColor(new Color(255, 255, 255));
        panelHeader.setBackground(new Color(255, 255, 255));
        panelHeader.setGradientColor(new Color(255, 255, 255));
        cardFoto.setBackground(new Color(255, 255, 255));
        cardFoto.setGradientColor(new Color(255, 255, 255));
       // panelRound.setBackground(new Color(255, 255, 255));
        //panelRound.setGradientColor(new Color(255, 255, 255));
        panelCadastroEquipa.setBackground(new Color(255, 255, 255));
        panelCadastroEquipa.setGradientColor(new Color(255, 255, 255));
        
        //panelCentral.setPreferredSize(new Dimension(720, 812));
        //panelFotodoMembrosEquipa.setPreferredSize(new Dimension(265, 247));
        //panelDadosGerais2.setPreferredSize(new Dimension(410, 215));
        //panelDadosdoEquipaTécnica.setPreferredSize(new Dimension(630, 285));   

        lblFoto.setHorizontalAlignment(JLabel.CENTER);
        lblFoto.setVerticalAlignment(JLabel.CENTER);
        //lblFoto.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 3));
        lblFoto.setPreferredSize(new Dimension(150, 150));
        
        // Configurar scroll Principal
        ScrollBarCustom sc = new ScrollBarCustom();
        sp.setVerticalScrollBar(new ScrollBarCustom());
        sp.setHorizontalScrollBar(new ScrollBarCustom());
        sp.getViewport().setBackground(Color.WHITE);
        sp.setViewportView(panelCentralizado); // 🔥 obrigatório
        sp.setBorder(BorderFactory.createEmptyBorder()); // sem borda 
        sp.setVerticalScrollBar(sc);
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setOpaque(false);
        sp.setCorner(JScrollPane.UPPER_RIGHT_CORNER, p);
        
        // Configurar scroll Form
        ScrollBarCustom sf = new ScrollBarCustom();
        spForm.setVerticalScrollBar(new ScrollBarCustom());
        spForm.setHorizontalScrollBar(new ScrollBarCustom());
        spForm.getViewport().setBackground(Color.WHITE);
        spForm.setViewportView(panelBody); // 🔥 obrigatório
        spForm.setBorder(BorderFactory.createEmptyBorder()); // sem borda 
        spForm.setVerticalScrollBar(sf);
        panelBody.setLayout(new BoxLayout(panelBody, BoxLayout.Y_AXIS));
        //panelBody.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        JPanel pf = new JPanel();
        pf.setBackground(Color.WHITE);
        pf.setOpaque(false);
        spForm.setCorner(JScrollPane.UPPER_RIGHT_CORNER, pf);
        spForm.setPreferredSize(new Dimension(900, 300)); // 🔥 altura do scroll interno
        
                // conteúdo grande
        panelBody.removeAll();

        panelBody.add(panelIdentificação);
        panelBody.add(Box.createVerticalStrut(10));

        panelBody.add(panelLocalização_e_Função);
        panelBody.add(Box.createVerticalStrut(10));

        panelBody.add(panelDisciplinar);

        panelBody.revalidate();
        panelBody.repaint();
        
        panelIdentificação.setMaximumSize(new Dimension(Integer.MAX_VALUE, panelIdentificação.getPreferredSize().height));
        panelLocalização_e_Função.setMaximumSize(new Dimension(Integer.MAX_VALUE, panelLocalização_e_Função.getPreferredSize().height));
        panelDisciplinar.setMaximumSize(new Dimension(Integer.MAX_VALUE, panelDisciplinar.getPreferredSize().height));
        
        panelIdentificação.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelLocalização_e_Função.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelDisciplinar.setAlignmentX(Component.LEFT_ALIGNMENT);

        for (int i = 0; i < 20; i++) {
            //panelBody.add(new panelIdentificação());
            //panelBody.add(new panel());
            //panelBody.add(new panelDisciplinar());
            /**panelBody.add(criarPainelTeste("Identificação " + i));
            panelBody.add(Box.createVerticalStrut(10));*/
        }

        
        //panelCentralizado.setPreferredSize(null);
        //panelSP.setPreferredSize(new Dimension(900, panelSP.getPreferredSize().height));
        
        panelSP.setMaximumSize(new Dimension(900, Integer.MAX_VALUE));
        panelSP.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCadastroEquipa.setPreferredSize(new Dimension(900, 600));
        panelBody.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelBody.revalidate();
        panelBody.repaint();
        
        /*panelSP.setBackground(Color.RED);
        panelCadastroEquipa.setBackground(Color.GREEN);
        panelBody.setBackground(Color.YELLOW);*/
        
        
        txtNomeCompleto.setDocument(new LimiteTexto(25)); 
        //txtApelido.setDocument(new LimiteTexto(25)); 
       // txtMorada.setDocument(new LimiteTexto(25));    
        lblFoto.setIcon(iconePadrao);
        spinnerAmarelo.setUI(new SpinnerFifaUI());
        spinnerVermelho.setUI(new SpinnerFifaUI());
      
    }
    
    private JPanel criarPainelTeste(String texto) {
    JPanel p = new JPanel();
    p.setPreferredSize(new Dimension(800, 100));
    p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
    p.setBackground(new Color(240, 240, 240));
    p.setBorder(BorderFactory.createLineBorder(Color.GRAY));

    p.add(new JLabel(texto));

    return p;
    }
    
    private void centralizarConteudo() {

    // 🔹 painel que segura tudo no centro
    JPanel wrapper = new JPanel(new GridBagLayout());
    wrapper.setBackground(Color.WHITE);

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.NORTH; // topo centralizado

    // 🔥 define largura máxima do teu sistema
    panelCentralizado.setPreferredSize(new Dimension(900, panelCentralizado.getPreferredSize().height));

    wrapper.add(panelCentralizado, gbc);

    // 🔹 coloca no scroll
    sp.setViewportView(wrapper);

    // 🔹 fundo bonito
    wrapper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }
    
    private void configurarLayoutCentral() {

    panelSP.removeAll();
    panelSP.setLayout(new GridBagLayout());

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 20, 10, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.anchor = GridBagConstraints.CENTER;

    // 🔹 TÍTULO
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 2;
    //panelSP.add(, gbc);

    // 🔹 PAINEL ESQUERDO (DADOS GERAIS)
    gbc.gridy = 1;
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.weightx = 0.5;

    panelHeader.setPreferredSize(new Dimension(300, 285));
    panelSP.add(panelHeader, gbc);

    // 🔹 PAINEL DIREITO (FOTO)
    gbc.gridx = 1;
    cardFoto.setPreferredSize(new Dimension(300, 215));
    panelSP.add(cardFoto, gbc);

    // 🔹 TÍTULO FORMULÁRIO
    gbc.gridx = 0;
    gbc.gridy = 2;
    gbc.gridwidth = 2;
    panelSP.add(jLabel45, gbc);

    // 🔹 FORMULÁRIO GRANDE
    gbc.gridy = 3;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1;

    panelCadastroEquipa.setPreferredSize(new Dimension(650, 320));
    panelSP.add(panelCadastroEquipa, gbc);

    // 🔹 BOTÕES
    gbc.gridy = 4;
    gbc.gridwidth = 2;

    JPanel painelBotoes = new JPanel();
    painelBotoes.setOpaque(false);
    painelBotoes.add(btnConfirmar);
    painelBotoes.add(btnCancelar);

    panelSP.add(painelBotoes, gbc);

    panelSP.revalidate();
    panelSP.repaint();
    }
    
    private JPanel criarTopo() {

    JPanel topo = new JPanel(new GridBagLayout());
    topo.setOpaque(false);

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridy = 0;
    gbc.fill = GridBagConstraints.BOTH;
    gbc.insets = new Insets(0, 10, 0, 10);

    // 🔹 ESQUERDA (Dados Gerais)
    gbc.gridx = 0;
    gbc.weightx = 0.5; // metade do espaço
    panelHeader.setPreferredSize(null); // 🔥 remove tamanho fixo
    topo.add(panelHeader, gbc);

    // 🔹 DIREITA (Foto)
    gbc.gridx = 1;
    gbc.weightx = 0.5; // metade do espaço
    cardFoto.setPreferredSize(null); // 🔥 remove tamanho fixo
    topo.add(cardFoto, gbc);

    return topo;
    }
    
    private void organizarDadosGerais() {

    panelHeader.removeAll();
    panelHeader.setLayout(new GridBagLayout());

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridx = 0;
    gbc.anchor = GridBagConstraints.WEST;
    gbc.insets = new Insets(5, 10, 5, 10);

    // título
    gbc.gridy = 0;
    panelHeader.add(jLabel17, gbc);

    // Epoca
    gbc.gridy++;
    panelHeader.add(jLabel18, gbc);

    gbc.gridy++;
    comboEpoca.setPreferredSize(new Dimension(200, 35));
    panelHeader.add(comboEpoca, gbc);

    // Bilhete
    gbc.gridy++;
    panelHeader.add(jLabel19, gbc);

    gbc.gridy++;
    JPanel linha = new JPanel(new BorderLayout(5, 0));
    linha.setOpaque(false);
    linha.add(txtBilhete, BorderLayout.CENTER);
    linha.add(lblAnexarPDBilhete, BorderLayout.EAST);

    txtBilhete.setPreferredSize(new Dimension(150, 35));

    panelHeader.add(linha, gbc);

    panelHeader.revalidate();
    panelHeader.repaint();
    }
    private void organizarLayout() {

    panelCentralizado.removeAll();
    panelCentralizado.setLayout(new GridBagLayout());

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(15, 20, 15, 20);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    // 🔹 TÍTULO
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 3;
    panelCentralizado.add(jLabel51, gbc);

    // 🔹 TOPO (3 COLUNAS)
    gbc.gridy = 1;
    gbc.gridwidth = 1;

    // ESQUERDA (DADOS GERAIS)
    gbc.gridx = 0;
    gbc.weightx = 0.5;
    panelHeader.setPreferredSize(new Dimension(300, 200));
    panelCentralizado.add(panelHeader, gbc);

    // CENTRO (ESPAÇO)
    gbc.gridx = 1;
    gbc.weightx = 0.2;
    panelCentralizado.add(new JLabel(), gbc);

    // DIREITA (FOTO)
    gbc.gridx = 2;
    gbc.weightx = 0.5;
    cardFoto.setPreferredSize(new Dimension(300, 200));
    panelCentralizado.add(cardFoto, gbc);

    // 🔹 TÍTULO FORMULÁRIO
    gbc.gridx = 0;
    gbc.gridy = 2;
    gbc.gridwidth = 3;
    panelCentralizado.add(jLabel45, gbc);

    // 🔹 FORMULÁRIO
    gbc.gridy = 3;
    panelCentralizado.add(panelCadastroEquipa, gbc);

    // 🔹 BOTÕES
    gbc.gridy = 4;
    JPanel botoes = new JPanel();
    botoes.setOpaque(false);
    botoes.add(btnConfirmar);
    botoes.add(btnCancelar);

    panelCentralizado.add(botoes, gbc);

    panelCentralizado.revalidate();
    panelCentralizado.repaint();
}
    
    private void criarPainelFormulario() {

    panelCadastroEquipa.removeAll();
    panelCadastroEquipa.setLayout(new GridBagLayout());

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1;

    Dimension tamanho = new Dimension(180, 35);

    // LINHA 1
    addCampo("Nome Completo", txtNomeCompleto, 0, 0, gbc, tamanho);
    addCampo("Morada", txtMorada, 1, 0, gbc, tamanho);
    addCombo("Escalão", comboEscalão, 2, 0, gbc, tamanho);

    // LINHA 2
    addCampo("Apelido", txtApelido, 0, 1, gbc, tamanho);
    addCombo("Província", comboProvíncia, 1, 1, gbc, tamanho);
    addCombo("Função", comboFunção, 2, 1, gbc, tamanho);

    // LINHA 3
    addCampo("Nascimento", jData_de_Nasc, 0, 2, gbc, tamanho);
    addCampo("Contacto", jContacto, 1, 2, gbc, tamanho);

    // 🔥 SPINNERS NA MESMA LARGURA DO CAMPO
    gbc.gridx = 2;
    gbc.gridy = 4;

    JPanel painelSpinners = new JPanel();
    painelSpinners.setLayout(new GridLayout(1, 2, 10, 0));

    spinnerAmarelo.setPreferredSize(new Dimension(85, 35));
    spinnerVermelho.setPreferredSize(new Dimension(85, 35));

    painelSpinners.add(spinnerAmarelo);
    painelSpinners.add(spinnerVermelho);

    panelCadastroEquipa.add(new JLabel("Cartões"), gbc);

    gbc.gridy = 5;
    panelCadastroEquipa.add(painelSpinners, gbc);

    panelCadastroEquipa.revalidate();
    panelCadastroEquipa.repaint();
}

// 🔹 Campos de texto
private void addCampo(String label, JComponent comp, int x, int y,
                      GridBagConstraints gbc, Dimension tamanho) {

    gbc.gridx = x;
    gbc.gridy = y * 2;

    JLabel lbl = new JLabel(label);
    lbl.setHorizontalAlignment(SwingConstants.LEFT);
    panelCadastroEquipa.add(lbl, gbc);

    gbc.gridy++;
    comp.setPreferredSize(tamanho);
    panelCadastroEquipa.add(comp, gbc);
}

// 🔹 Combos
private void addCombo(String label, JComboBox<?> combo, int pos, JPanel panel, GridBagConstraints gbc, Dimension tamanho) {
    gbc.gridx = pos % 3;
    gbc.gridy = (pos / 3) * 2;

    JLabel lbl = new JLabel(label);
    panel.add(lbl, gbc);

    gbc.gridy++;
    combo.setPreferredSize(tamanho);
    panel.add(combo, gbc);
}
    
    // 🔹 Campos com botão PDF usando JSpinner
private void addSpinner(String label, JSpinner spinner, JLabel pdf, int pos, JPanel panel, GridBagConstraints gbc, Dimension tamanho) {
    gbc.gridx = pos % 3;
    gbc.gridy = (pos / 3) * 2;

    JLabel lbl = new JLabel(label);
    panel.add(lbl, gbc);

    gbc.gridy++;
    JPanel linha = new JPanel(new BorderLayout(8, 0));
    linha.setOpaque(false);

    spinner.setPreferredSize(new Dimension(64, 22)); // deixa espaço para o botão
    //pdf.setPreferredSize(new Dimension(64, tamanho.height));
   // pdf.setHorizontalAlignment(SwingConstants.CENTER);

    linha.add(spinner, BorderLayout.CENTER);
    //linha.add(pdf, BorderLayout.EAST);

    panel.add(linha, gbc);
    }

    private void addCombo(String label, JComboBox<?> combo, int x, int y,
                      GridBagConstraints gbc, Dimension tamanho) {

    gbc.gridx = x;
    gbc.gridy = y * 2;

    JLabel lbl = new JLabel(label);
    lbl.setHorizontalAlignment(SwingConstants.LEFT);
    panelCadastroEquipa.add(lbl, gbc);

    gbc.gridy++;
    combo.setPreferredSize(tamanho);
    panelCadastroEquipa.add(combo, gbc);
}

  private void limparCamposDadosPessoais () {
        
    txtNomeCompleto.setText("");
    txtApelido.setText("");            
    jData_de_Nasc.setText("");
    txtMorada.setText("");
    comboProvíncia.setSelectedIndex(-1);
    comboEscalão.setSelectedIndex(-1);
    comboEpoca.setSelectedIndex(-1);
    comboFunção.setSelectedIndex(-1);
    spinnerAmarelo.setValue(0);
    spinnerVermelho.setValue(0);
    jContacto.setText("");
    txtBilhete.setText(""); 
    lblFoto.setIcon(iconePadrao);
     }
    // Ícone padrão da foto
    Icon iconePadrao = new ImageIcon(getClass().getResource("/icon/icons8-convidado-masculino-100.png")); 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sp = new javax.swing.JScrollPane();
        panelCentralizado = new javax.swing.JPanel();
        panelSP = new javax.swing.JPanel();
        panelCadastroEquipa = new JPanelRounder.PanelRound();
        panelHeader = new JPanelRounder.PanelRound();
        cardDadosGerais = new javax.swing.JPanel();
        txtBilhete = new textfield.CampoTexto();
        jLabel19 = new javax.swing.JLabel();
        lblAnexarPDBilhete = new javax.swing.JLabel();
        comboEpoca = new combo_suggestion.ComboBoxSuggestion();
        jLabel18 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        cardFoto = new JPanelRounder.PanelRound();
        jLabel20 = new javax.swing.JLabel();
        btnSelecionarImagem = new buttonGradient.ButtonGradient();
        lblFoto = new UTIL.FotoPerfil();
        jLabel51 = new javax.swing.JLabel();
        btnCancelar = new buttonGradient.ButtonGradient();
        btnConfirmar = new buttonGradient.ButtonGradient();
        spForm = new javax.swing.JScrollPane();
        panelBody = new javax.swing.JPanel();
        jLabel45 = new javax.swing.JLabel();
        panelIdentificação = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        txtNomeCompleto = new textfield.CampoTexto();
        jLabel49 = new javax.swing.JLabel();
        txtApelido = new textfield.CampoTexto();
        jContacto = new textfield.CampoFormatado();
        jLabel53 = new javax.swing.JLabel();
        jData_de_Nasc = new textfield.CampoFormatado();
        jLabel50 = new javax.swing.JLabel();
        panelLocalização_e_Função = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        txtMorada = new textfield.CampoTexto();
        comboProvíncia = new combo_suggestion.ComboBoxSuggestion();
        comboEscalão = new combo_suggestion.ComboBoxSuggestion();
        comboFunção = new combo_suggestion.ComboBoxSuggestion();
        jLabel48 = new javax.swing.JLabel();
        jLabel60 = new javax.swing.JLabel();
        panelDisciplinar = new javax.swing.JPanel();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        spinnerAmarelo = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        spinnerVermelho = new javax.swing.JSpinner();

        setPreferredSize(new java.awt.Dimension(740, 814));
        setLayout(new java.awt.BorderLayout());

        sp.setPreferredSize(new java.awt.Dimension(740, 900));
        add(sp, java.awt.BorderLayout.CENTER);

        panelCentralizado.setPreferredSize(new java.awt.Dimension(740, 1250));

        panelSP.setPreferredSize(new java.awt.Dimension(740, 864));

        panelCadastroEquipa.setPreferredSize(new java.awt.Dimension(740, 864));

        panelHeader.setPreferredSize(new java.awt.Dimension(450, 230));

        txtBilhete.setEditable(false);

        jLabel19.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel19.setText("Bilhete Pessoal");

        lblAnexarPDBilhete.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblAnexarPDBilhete.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAnexarPDBilhete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        lblAnexarPDBilhete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblAnexarPDBilheteMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblAnexarPDBilheteMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblAnexarPDBilheteMouseExited(evt);
            }
        });

        comboEpoca.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Epoca", "2026/27", "2027/28", "2028/29", "2029/30" }));

        jLabel18.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel18.setText("Epoca");

        jLabel17.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel17.setText("Dados Gerais");

        javax.swing.GroupLayout cardDadosGeraisLayout = new javax.swing.GroupLayout(cardDadosGerais);
        cardDadosGerais.setLayout(cardDadosGeraisLayout);
        cardDadosGeraisLayout.setHorizontalGroup(
            cardDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 341, Short.MAX_VALUE)
            .addGroup(cardDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(cardDadosGeraisLayout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(cardDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel17)
                        .addComponent(jLabel18)
                        .addGroup(cardDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.CENTER, cardDadosGeraisLayout.createSequentialGroup()
                                .addComponent(txtBilhete, javax.swing.GroupLayout.DEFAULT_SIZE, 244, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lblAnexarPDBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel19))
                        .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(29, Short.MAX_VALUE)))
        );
        cardDadosGeraisLayout.setVerticalGroup(
            cardDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(cardDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(cardDadosGeraisLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel17)
                    .addGap(12, 12, 12)
                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(cardDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblAnexarPDBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(58, Short.MAX_VALUE)))
        );

        cardFoto.setPreferredSize(new java.awt.Dimension(250, 230));

        jLabel20.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel20.setText("Foto membro Técnico");

        btnSelecionarImagem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Galeria+add.png"))); // NOI18N
        btnSelecionarImagem.setText("Selecione");
        btnSelecionarImagem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSelecionarImagem.addActionListener(this::btnSelecionarImagemActionPerformed);

        javax.swing.GroupLayout cardFotoLayout = new javax.swing.GroupLayout(cardFoto);
        cardFoto.setLayout(cardFotoLayout);
        cardFotoLayout.setHorizontalGroup(
            cardFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardFotoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(cardFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(cardFotoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(cardFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblFoto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSelecionarImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel20))
                .addContainerGap(41, Short.MAX_VALUE))
        );
        cardFotoLayout.setVerticalGroup(
            cardFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardFotoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSelecionarImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13))
        );

        javax.swing.GroupLayout panelHeaderLayout = new javax.swing.GroupLayout(panelHeader);
        panelHeader.setLayout(panelHeaderLayout);
        panelHeaderLayout.setHorizontalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cardDadosGerais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cardFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelHeaderLayout.setVerticalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addGroup(panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cardFoto, javax.swing.GroupLayout.DEFAULT_SIZE, 247, Short.MAX_VALUE)
                    .addComponent(cardDadosGerais, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel51.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel51.setText("Cadastro Equipa Técnica");

        btnCancelar.setText("Cancelar");
        btnCancelar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        btnConfirmar.setText("Confirmar");
        btnConfirmar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnConfirmar.addActionListener(this::btnConfirmarActionPerformed);

        panelBody.setBackground(new java.awt.Color(255, 255, 255));
        panelBody.setPreferredSize(new java.awt.Dimension(640, 586));

        jLabel45.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel45.setText("Identificação");

        panelIdentificação.setBackground(new java.awt.Color(204, 204, 0));

        jLabel46.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel46.setText("Nome Completo");

        jLabel49.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel49.setText("Apelido");

        jContacto.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jContacto.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        try {
            jContacto.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("### ### ###")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        jLabel53.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel53.setText("Contacto");

        jData_de_Nasc.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jData_de_Nasc.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        try {
            jData_de_Nasc.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        jLabel50.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel50.setText("Data de Nascimento");

        javax.swing.GroupLayout panelIdentificaçãoLayout = new javax.swing.GroupLayout(panelIdentificação);
        panelIdentificação.setLayout(panelIdentificaçãoLayout);
        panelIdentificaçãoLayout.setHorizontalGroup(
            panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelIdentificaçãoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel46)
                    .addComponent(txtNomeCompleto, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                    .addComponent(jLabel50)
                    .addComponent(jData_de_Nasc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel53)
                    .addComponent(jLabel49)
                    .addComponent(txtApelido, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                    .addComponent(jContacto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(33, 33, 33))
        );
        panelIdentificaçãoLayout.setVerticalGroup(
            panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelIdentificaçãoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(txtApelido, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNomeCompleto, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jData_de_Nasc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        panelLocalização_e_Função.setBackground(new java.awt.Color(204, 102, 0));

        jLabel47.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel47.setText("Morada");

        jLabel52.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel52.setText("Província");

        jLabel54.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel54.setText("Função");

        jLabel55.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel55.setText("Escalão");

        comboProvíncia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Província", "Bengo", "Benguela", "Bié", "Cabinda", "Cuando", "Cuanza Norte", "Cuanza Sul", "Cubango", "Cunene", "Huambo", "Huíla", "Ícolo e Bengo", "Luanda\t", "Lunda Norte\t", "Lunda Sul\t", "Malanje\t", "Moxico\t", "Moxico Leste\t", "Namibe", "Uíge", "Zaire" }));

        comboEscalão.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Escalão", "Escolinha", "Sub-13", "Sub-15", "Sub-17", "Sub-20", "Seniores" }));

        comboFunção.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Função", "Treinador", "Adjunto", "Delegado", "Preparador Físico" }));

        javax.swing.GroupLayout panelLocalização_e_FunçãoLayout = new javax.swing.GroupLayout(panelLocalização_e_Função);
        panelLocalização_e_Função.setLayout(panelLocalização_e_FunçãoLayout);
        panelLocalização_e_FunçãoLayout.setHorizontalGroup(
            panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLocalização_e_FunçãoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtMorada, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel55, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comboEscalão, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel54)
                    .addComponent(jLabel52)
                    .addComponent(comboProvíncia, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                    .addComponent(comboFunção, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(33, 33, 33))
        );
        panelLocalização_e_FunçãoLayout.setVerticalGroup(
            panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLocalização_e_FunçãoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMorada, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboProvíncia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboFunção, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboEscalão, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jLabel48.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel48.setText("Localização e Função");

        jLabel60.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel60.setText("Disciplinar");

        panelDisciplinar.setBackground(new java.awt.Color(204, 0, 153));

        jLabel56.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel56.setText("Amarelo");

        jLabel57.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel57.setText("Vermelho");

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/cartas.png"))); // NOI18N

        javax.swing.GroupLayout panelDisciplinarLayout = new javax.swing.GroupLayout(panelDisciplinar);
        panelDisciplinar.setLayout(panelDisciplinarLayout);
        panelDisciplinarLayout.setHorizontalGroup(
            panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDisciplinarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel56)
                    .addComponent(spinnerAmarelo, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDisciplinarLayout.createSequentialGroup()
                        .addComponent(spinnerVermelho, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel57))
                .addGap(33, 33, 33))
        );
        panelDisciplinarLayout.setVerticalGroup(
            panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDisciplinarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDisciplinarLayout.createSequentialGroup()
                        .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerAmarelo, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDisciplinarLayout.createSequentialGroup()
                        .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerVermelho, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelBodyLayout = new javax.swing.GroupLayout(panelBody);
        panelBody.setLayout(panelBodyLayout);
        panelBodyLayout.setHorizontalGroup(
            panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBodyLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel48)
                    .addComponent(jLabel45)
                    .addComponent(jLabel60)
                    .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(panelIdentificação, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelLocalização_e_Função, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelDisciplinar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(13, Short.MAX_VALUE))
        );
        panelBodyLayout.setVerticalGroup(
            panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBodyLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel45)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelIdentificação, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(jLabel48)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelLocalização_e_Função, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel60)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDisciplinar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61))
        );

        spForm.setViewportView(panelBody);

        javax.swing.GroupLayout panelCadastroEquipaLayout = new javax.swing.GroupLayout(panelCadastroEquipa);
        panelCadastroEquipa.setLayout(panelCadastroEquipaLayout);
        panelCadastroEquipaLayout.setHorizontalGroup(
            panelCadastroEquipaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCadastroEquipaLayout.createSequentialGroup()
                .addGroup(panelCadastroEquipaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.CENTER, panelCadastroEquipaLayout.createSequentialGroup()
                        .addGap(237, 237, 237)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelCadastroEquipaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(251, 251, 251))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCadastroEquipaLayout.createSequentialGroup()
                .addGroup(panelCadastroEquipaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelCadastroEquipaLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(spForm, javax.swing.GroupLayout.PREFERRED_SIZE, 654, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelCadastroEquipaLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(panelHeader, javax.swing.GroupLayout.DEFAULT_SIZE, 654, Short.MAX_VALUE)))
                .addGap(36, 36, 36))
        );
        panelCadastroEquipaLayout.setVerticalGroup(
            panelCadastroEquipaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCadastroEquipaLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel51)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(spForm, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(panelCadastroEquipaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(183, 183, 183))
        );

        javax.swing.GroupLayout panelSPLayout = new javax.swing.GroupLayout(panelSP);
        panelSP.setLayout(panelSPLayout);
        panelSPLayout.setHorizontalGroup(
            panelSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSPLayout.createSequentialGroup()
                .addComponent(panelCadastroEquipa, javax.swing.GroupLayout.PREFERRED_SIZE, 736, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 4, Short.MAX_VALUE))
        );
        panelSPLayout.setVerticalGroup(
            panelSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelCadastroEquipa, javax.swing.GroupLayout.PREFERRED_SIZE, 983, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout panelCentralizadoLayout = new javax.swing.GroupLayout(panelCentralizado);
        panelCentralizado.setLayout(panelCentralizadoLayout);
        panelCentralizadoLayout.setHorizontalGroup(
            panelCentralizadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 752, Short.MAX_VALUE)
            .addGroup(panelCentralizadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCentralizadoLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        panelCentralizadoLayout.setVerticalGroup(
            panelCentralizadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1250, Short.MAX_VALUE)
            .addGroup(panelCentralizadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelCentralizadoLayout.createSequentialGroup()
                    .addComponent(panelSP, javax.swing.GroupLayout.PREFERRED_SIZE, 983, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 267, Short.MAX_VALUE)))
        );

        add(panelCentralizado, java.awt.BorderLayout.PAGE_START);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSelecionarImagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelecionarImagemActionPerformed
        // TODO add your handling code here:

        TelaPrincipal frame = null;
        JFrame framePrincipal = new JFrame();
        framePrincipal.setIconImage(new ImageIcon(getClass().getResource("/imagens/Logo AKÁCIAS.FC pp.png")).getImage());

        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Selecionar Foto");
        fc.setFileSelectionMode(JFileChooser.FILES_ONLY);

        FileNameExtensionFilter fl = new FileNameExtensionFilter("Imagem PNG (*.png)", "png");
        fc.setFileFilter(fl);

        int res = fc.showOpenDialog(null);

        if (res == JFileChooser.APPROVE_OPTION) {

            try {
                File arquivo = fc.getSelectedFile();
                String nome = arquivo.getName().toLowerCase();

                if (!nome.endsWith(".png")) {

                    JOptionPane.showMessageDialog(this, "Formato não suportado! Apenas PNG.");
                    return;
                }

                BufferedImage img = ImageIO.read(arquivo);
                // 🔥 redimensiona com qualidade (opcional)
                BufferedImage imgFinal = ManipularImagem.redimensionarProporcional(
                    img,
                    lblFoto.getWidth(),
                    lblFoto.getHeight()
                );

                // 🔥 ATUALIZA UI CORRETAMENTE
                // 👉 Se for FotoPerfil:
                if (lblFoto instanceof FotoPerfil) {
                    ((FotoPerfil) lblFoto).setImagem(ManipularImagem.getImgBytes(imgFinal));
                } else {
                    // 👉 fallback se for JLabel normal
                    lblFoto.setIcon(new ImageIcon(imgFinal));
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao carregar imagem!");
            }
        }
        // Drag e Drop -------------------------------
        lblFoto.setTransferHandler(new TransferHandler() {
            @Override
            public boolean canImport(TransferHandler.TransferSupport support) {
                return support.isDataFlavorSupported(DataFlavor.javaFileListFlavor);
            }

            @Override
            public boolean importData(TransferHandler.TransferSupport support) {
                try {
                    List<File> files = (List<File>) support.getTransferable()
                    .getTransferData(DataFlavor.javaFileListFlavor);

                    File arquivo = files.get(0);
                    String nome = arquivo.getName().toLowerCase();

                    if (!nome.endsWith(".png")) {
                        JOptionPane.showMessageDialog(null, "Apenas PNG permitido!");
                        return false;
                    }

                    BufferedImage img = ImageIO.read(arquivo);
                    BufferedImage imgFinal = ManipularImagem.redimensionarProporcional(
                        img,
                        lblFoto.getWidth(),
                        lblFoto.getHeight());

                    lblFoto.setIcon(new ImageIcon(imgFinal));

                    return true;

                } catch (Exception e) {
                    e.printStackTrace();
                }
                return false;
            }
        });
    }//GEN-LAST:event_btnSelecionarImagemActionPerformed

    private void lblAnexarPDBilheteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarPDBilheteMouseExited
        // TODO add your handling code here:
        lblAnexarPDBilhete.setOpaque(false);
        lblAnexarPDBilhete.setForeground(Color.BLACK);
    }//GEN-LAST:event_lblAnexarPDBilheteMouseExited

    private void lblAnexarPDBilheteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarPDBilheteMouseEntered
        // TODO add your handling code here:
        lblAnexarPDBilhete.setOpaque(true);
        lblAnexarPDBilhete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblAnexarPDBilhete.setForeground(new Color(0,120,215));
    }//GEN-LAST:event_lblAnexarPDBilheteMouseEntered

    private void lblAnexarPDBilheteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarPDBilheteMouseClicked
        // TODO add your handling code here:

        // Escolher o arquivo selecionado:
        TelaPrincipal frame = null;
        JFrame framePrincipal = new JFrame();
        framePrincipal.setIconImage(new ImageIcon(getClass().getResource("/imagens/Logo AKÁCIAS.FC pp.png")).getImage());

        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("AKC");
        fc.setFileSelectionMode(JFileChooser.FILES_ONLY);
        FileNameExtensionFilter fl = new FileNameExtensionFilter("PDF", "pdf");
        fc.setFileFilter(fl);
        int res = fc.showOpenDialog(framePrincipal);

        if (res == JFileChooser.APPROVE_OPTION) {

            try {

                arquivoSelecionado = fc.getSelectedFile();

                txtBilhete.setText(arquivoSelecionado.getName());

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null, "Voce não selecionou nenhum arquivo." + ex);
                Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Voce não selecionou nenhum arquivo!" +ex);
                nt.showNotification();

            }
        }

        txtBilhete.setPreferredSize(new Dimension(64, 44));
        txtBilhete.setMinimumSize(new Dimension(64, 44));
        txtBilhete.setMaximumSize(new Dimension(64, 44));
    }//GEN-LAST:event_lblAnexarPDBilheteMouseClicked

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:

        limparCamposDadosPessoais();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:

        // Verificar os campos se estão vazios Cad_Jogadores:

        Cad_equipa_tecnica_Bean cjb = new Cad_equipa_tecnica_Bean();
        Cad_equipa_tecnica_Dao cdao = new Cad_equipa_tecnica_Dao();
        TelaPrincipal frame = null;
        frame = new TelaPrincipal();

        if (lblFoto.getIcon() == iconePadrao) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione a foto do jogador!");
            nt.showNotification();

            return; // interrompe a ação até o usuário escolher a foto
        }

        if(comboEpoca.getSelectedIndex()== 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Epoca! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Epoca! ");
            nt.showNotification();

            comboEpoca.requestFocus();
            return;
        }

        if (txtBilhete.getText().trim().isEmpty()) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione a licença!");

            nt.showNotification();
            return;
        }

        if (txtNomeCompleto.getText().trim().isEmpty()) {

            //JOptionPane.showMessageDialog(null, "Preencha o campo NomeCompleto! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Nome Completo! ");
            nt.showNotification();

            txtNomeCompleto.requestFocus();
        }

        else if(txtApelido.getText().trim().isEmpty()) {

            //JOptionPane.showMessageDialog(null, "Preencha o campo Apelido! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Apelido! ");
            nt.showNotification();

            txtApelido.requestFocus();}

        else if(jData_de_Nasc.getText().equals("  /  /    ")) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Data de Nascimento! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Data de Nascimento! ");
            nt.showNotification();

            jData_de_Nasc.requestFocus();}

        else if(txtMorada.getText().trim().isEmpty()) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Morada! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Morada! ");
            nt.showNotification();

            txtMorada.requestFocus();}

        else if(comboProvíncia.getSelectedIndex()== 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Província! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Província! ");
            nt.showNotification();

            comboProvíncia.requestFocus();}

        else if(jContacto.getText().equals("           ")) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Contacto! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Contacto! ");
            nt.showNotification();

            jContacto.requestFocus();}

        else if(comboEscalão.getSelectedIndex()== 0) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Escalão! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Escalão! ");
            nt.showNotification();

            comboEscalão.requestFocus();} else

        if(comboFunção.getSelectedIndex()== -1) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Função! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Função! ");
            nt.showNotification();

            comboFunção.requestFocus();} else

        if (txtBilhete.getText().trim().isEmpty()) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione o B.I!");

            nt.showNotification();

        }

        else {
            // Salvar PDF na Tabela Cad_Equipa_Técnica

            // Salvar Bilhete:

            byte[] bilheteBytes = null;

            try {
                FileInputStream fis = new FileInputStream(arquivoSelecionado);
                bilheteBytes = fis.readAllBytes();
            } catch (Exception e) {
                e.printStackTrace();
            }

            cjb.setNomecompleto(txtNomeCompleto.getText().trim());
            cjb.setApelido(txtApelido.getText().trim());
            cjb.setData_de_nasc(jData_de_Nasc.getValue().toString());
            cjb.setMorada(txtMorada.getText().trim());
            cjb.setProvíncia((String) comboProvíncia.getSelectedItem());
            cjb.setContacto(jContacto.getValue().toString());
            cjb.setEscalão((String) comboEscalão.getSelectedItem());
            cjb.setFunção((String) comboFunção.getSelectedItem());
            // cjb.setAmarelo((int) spinnerAmarelo.getValue());
            // cjb.setVermelho((int) spinnerVermelho.getValue());
            cjb.setEpoca((String) comboEpoca.getSelectedItem());
            cjb.setBi(bilheteBytes);

            // Enviar foto para Tabela Cad_Jogadores :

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
                    ImageIO.write(bi, "png", buffer1);
                } catch (IOException ex) {
                    System.getLogger(Janela_Cad_Jogadores.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }

                cjb.setFoto(buffer1.toByteArray());

            }
            try {
                //Enviar dados em Cad_Equipa Técnica:
                cdao.Salvar(cjb);
            } catch (SQLException ex) {
                System.getLogger(Janela_Cad_Equipa_Tecnica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

            //JOptionPane.showMessageDialog(null, "Dados salvos com sucesso! ");

            Notification nt = new Notification(frame, Notification.Type.SUCCESS, Notification.Location.CENTER, "Dados salvos com sucesso! ");
            nt.showNotification();

            // Limpar os campos e a Imagem:

            lblFoto.setIcon(iconePadrao);

            // Limpar todos os campos:

            limparCamposDadosPessoais();

        }
    }//GEN-LAST:event_btnConfirmarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private buttonGradient.ButtonGradient btnCancelar;
    private buttonGradient.ButtonGradient btnConfirmar;
    private buttonGradient.ButtonGradient btnSelecionarImagem;
    private javax.swing.JPanel cardDadosGerais;
    private JPanelRounder.PanelRound cardFoto;
    private combo_suggestion.ComboBoxSuggestion comboEpoca;
    private combo_suggestion.ComboBoxSuggestion comboEscalão;
    private combo_suggestion.ComboBoxSuggestion comboFunção;
    private combo_suggestion.ComboBoxSuggestion comboProvíncia;
    private textfield.CampoFormatado jContacto;
    private textfield.CampoFormatado jData_de_Nasc;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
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
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel lblAnexarPDBilhete;
    private UTIL.FotoPerfil lblFoto;
    private javax.swing.JPanel panelBody;
    private JPanelRounder.PanelRound panelCadastroEquipa;
    private javax.swing.JPanel panelCentralizado;
    private javax.swing.JPanel panelDisciplinar;
    private JPanelRounder.PanelRound panelHeader;
    private javax.swing.JPanel panelIdentificação;
    private javax.swing.JPanel panelLocalização_e_Função;
    private javax.swing.JPanel panelSP;
    private javax.swing.JScrollPane sp;
    private javax.swing.JScrollPane spForm;
    private javax.swing.JSpinner spinnerAmarelo;
    private javax.swing.JSpinner spinnerVermelho;
    private textfield.CampoTexto txtApelido;
    private textfield.CampoTexto txtBilhete;
    private textfield.CampoTexto txtMorada;
    private textfield.CampoTexto txtNomeCompleto;
    // End of variables declaration//GEN-END:variables
}
