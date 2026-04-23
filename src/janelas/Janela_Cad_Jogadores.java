package janelas;

import JPanelRounder.PanelRound;
import UTIL.LabelImageUpload;
import UTIL.ManipularImagem;
import controle.LimiteTexto;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import Notification.Notification;
import UTIL.FotoPerfil;
import controle.ScrollBarCustom;
import controleDao.Cad_Jogadores_Dao;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;

import java.awt.Image;
import java.awt.Insets;
import java.awt.datatransfer.DataFlavor;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.TransferHandler;
import javax.swing.TransferHandler.TransferSupport;
import javax.swing.border.EmptyBorder;
import modelo.Cad_Jogadores_Bean;
import visao.TelaPrincipal;




public class Janela_Cad_Jogadores extends javax.swing.JPanel {

   
    File arquivoSelecionado;
    FotoPerfil fotoPerfil;
    
    public Janela_Cad_Jogadores() throws ParseException {
        initComponents();
        setOpaque(false);
       // panelCentral1.setLayout(new GridBagLayout());
      // initComponents();

        // 🔥 RECRIA LAYOUT
        criarPainelFormulario();
        
        panelCentral.setBackground(new Color(255, 255, 255));
        panelCentral.setGradientColor(new Color(255, 255, 255));
        panelDadosGerais.setBackground(new Color(255, 255, 255));
        panelDadosGerais.setGradientColor(new Color(255, 255, 255));
        panelFotodoJogador.setBackground(new Color(255, 255, 255));
        panelFotodoJogador.setGradientColor(new Color(255, 255, 255));
        panelRound2.setBackground(new Color(255, 255, 255));
        panelRound2.setGradientColor(new Color(255, 255, 255));
        panelDadosdoJogador.setBackground(new Color(255, 255, 255));
        panelDadosdoJogador.setGradientColor(new Color(255, 255, 255));
        
        panelCentral.setPreferredSize(new Dimension(730, 760));
        panelFotodoJogador.setPreferredSize(new Dimension(265, 247));
        panelDadosGerais.setPreferredSize(new Dimension(410, 215));
        panelDadosdoJogador.setPreferredSize(new Dimension(644, 285));

        lblFoto.setHorizontalAlignment(JLabel.CENTER);
        lblFoto.setVerticalAlignment(JLabel.CENTER);
        //lblFoto.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 3));
        lblFoto.setPreferredSize(new Dimension(180, 180));
        
        // Configurar scroll
        ScrollBarCustom sc = new ScrollBarCustom();
        sp.setVerticalScrollBar(new ScrollBarCustom());
        sp.setHorizontalScrollBar(new ScrollBarCustom());
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBorder(BorderFactory.createEmptyBorder()); // sem borda 
        sp.setVerticalScrollBar(sc);
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setOpaque(false);
        sp.setCorner(JScrollPane.UPPER_RIGHT_CORNER, p);
        
        txtNomeCompleto.setDocument(new LimiteTexto(25)); 
        txtApelido.setDocument(new LimiteTexto(25)); 
       // txtMorada.setDocument(new LimiteTexto(25));    
        lblFoto.setIcon(iconePadrao);
        
    }
    
     private void criarPainelFormulario() {
    panelDadosdoJogador.removeAll(); // limpa o painel antes de recriar
    panelDadosdoJogador.setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(1, 8, 10, 8); // espaçamento entre campos
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1.0; // campos expandem horizontalmente
    gbc.anchor = GridBagConstraints.CENTER;

    // 🔹 Constante de tamanho para todos os campos
    Dimension tamanhoCampo = new Dimension(180, 35);

    // 🔹 LINHA 1
    addCampo("Nome Completo", txtNomeCompleto, 0, panelDadosdoJogador, gbc, tamanhoCampo);
    addCampo("Altura (Cm)", jAltura, 1, panelDadosdoJogador, gbc, tamanhoCampo);
    addCampo("Contacto", jContacto, 2, panelDadosdoJogador, gbc, tamanhoCampo);

    // 🔹 LINHA 2
    addCampo("Apelido", txtApelido, 3, panelDadosdoJogador, gbc, tamanhoCampo);
    addCampo("Morada", txtMorada, 4, panelDadosdoJogador, gbc, tamanhoCampo);
    addCombo("Escalão", comboEscalão, 5, panelDadosdoJogador, gbc, tamanhoCampo);

    // 🔹 LINHA 3
    addCampo("Data de Nascimento", jData_de_Nasc, 6, panelDadosdoJogador, gbc, tamanhoCampo);
    addCombo("Província", comboProvíncia, 7, panelDadosdoJogador, gbc, tamanhoCampo);
    addCampoPDF("Bilhete (B.I)", txtBilhete, lblAnexarBilhete, 8, panelDadosdoJogador, gbc, tamanhoCampo);

    panelDadosdoJogador.revalidate();
    panelDadosdoJogador.repaint();
}

// 🔹 Campos de texto
private void addCampo(String label, JTextField txt, int pos, JPanel panel, GridBagConstraints gbc, Dimension tamanho) {
    gbc.gridx = pos % 3;
    gbc.gridy = (pos / 3) * 2;

    JLabel lbl = new JLabel(label);
    panel.add(lbl, gbc);

    gbc.gridy++;
    txt.setPreferredSize(tamanho);
    panel.add(txt, gbc);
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

// 🔹 Campos com botão PDF
private void addCampoPDF(String label, JTextField txt, JLabel pdf, int pos, JPanel panel, GridBagConstraints gbc, Dimension tamanho) {
    gbc.gridx = pos % 3;
    gbc.gridy = (pos / 3) * 2;

    JLabel lbl = new JLabel(label);
    panel.add(lbl, gbc);

    gbc.gridy++;
    JPanel linha = new JPanel(new BorderLayout(8, 0));
    linha.setOpaque(false);

    txt.setPreferredSize(new Dimension(tamanho.width - 50, tamanho.height)); // deixa espaço para o botão
    pdf.setPreferredSize(new Dimension(45, tamanho.height));
    pdf.setHorizontalAlignment(SwingConstants.CENTER);

    linha.add(txt, BorderLayout.CENTER);
    linha.add(pdf, BorderLayout.EAST);

    panel.add(linha, gbc);
        }

  private void limparCamposDadosPessoais () {
        
    txtNomeCompleto.setText("");
    txtApelido.setText("");            
    jData_de_Nasc.setText("");
    txtMorada.setText("");
    comboProvíncia.setSelectedIndex(-1);
    comboEscalão.setSelectedIndex(-1);
    comboEpoca.setSelectedIndex(-1);
    jContacto.setText("");
    jAltura.setText("");
    txtBilhete.setText("");
    txtLicença.setText("");  
    lblFoto.setIcon(iconePadrao);
     }
    
    // Ícone padrão da foto
    Icon iconePadrao = new ImageIcon(getClass().getResource("/icon/icons8-convidado-masculino-100.png")); 
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sp = new javax.swing.JScrollPane();
        panelCentral = new JPanelRounder.PanelRound();
        panelDadosGerais = new JPanelRounder.PanelRound();
        jLabel11 = new javax.swing.JLabel();
        comboEpoca = new combo_suggestion.ComboBoxSuggestion();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lblAnexarPDFLicença = new javax.swing.JLabel();
        txtLicença = new textfield.CampoTexto();
        panelFotodoJogador = new JPanelRounder.PanelRound();
        jLabel14 = new javax.swing.JLabel();
        btnSelecionarImagem = new buttonGradient.ButtonGradient();
        lblFoto = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btnConfirmar = new buttonGradient.ButtonGradient();
        btnCancelar = new buttonGradient.ButtonGradient();
        panelRound2 = new JPanelRounder.PanelRound();
        panelDadosdoJogador = new JPanelRounder.PanelRound();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        comboEscalão = new combo_suggestion.ComboBoxSuggestion();
        comboProvíncia = new combo_suggestion.ComboBoxSuggestion();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        lblAnexarBilhete = new javax.swing.JLabel();
        txtNomeCompleto = new textfield.CampoTexto();
        txtApelido = new textfield.CampoTexto();
        jData_de_Nasc = new textfield.CampoFormatado();
        jAltura = new textfield.CampoFormatado();
        txtMorada = new textfield.CampoTexto();
        jContacto = new textfield.CampoFormatado();
        txtBilhete = new textfield.CampoTexto();
        jLabel45 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(234, 234, 234));
        setLayout(new java.awt.BorderLayout());

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setText("Dados Gerais");

        comboEpoca.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Epoca", "2026/27", "2027/28", "2028/29", "2029/30" }));

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setText("Epoca");

        jLabel13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel13.setText("Licença");

        lblAnexarPDFLicença.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblAnexarPDFLicença.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAnexarPDFLicença.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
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
                        .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                                .addComponent(txtLicença, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblAnexarPDFLicença, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(comboEpoca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 132, Short.MAX_VALUE))))
        );
        panelDadosGeraisLayout.setVerticalGroup(
            panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDadosGeraisLayout.createSequentialGroup()
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDadosGeraisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblAnexarPDFLicença, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtLicença, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setText("Foto do Jogador");

        btnSelecionarImagem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Galeria+add.png"))); // NOI18N
        btnSelecionarImagem.setText("Selecione");
        btnSelecionarImagem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSelecionarImagem.addActionListener(this::btnSelecionarImagemActionPerformed);

        lblFoto.setPreferredSize(new java.awt.Dimension(150, 150));

        javax.swing.GroupLayout panelFotodoJogadorLayout = new javax.swing.GroupLayout(panelFotodoJogador);
        panelFotodoJogador.setLayout(panelFotodoJogadorLayout);
        panelFotodoJogadorLayout.setHorizontalGroup(
            panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFotodoJogadorLayout.createSequentialGroup()
                        .addGroup(panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSelecionarImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19))))
        );
        panelFotodoJogadorLayout.setVerticalGroup(
            panelFotodoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotodoJogadorLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addGap(18, 18, 18)
                .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSelecionarImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7))
        );

        jLabel7.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel7.setText("Cadastro de Jogador");

        btnConfirmar.setText("Confirmar");
        btnConfirmar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnConfirmar.addActionListener(this::btnConfirmarActionPerformed);

        btnCancelar.setText("Cancelar");
        btnCancelar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        jLabel46.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel46.setText("Nome Completo");

        jLabel47.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel47.setText("Província");

        comboEscalão.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Escalão", "Escolinha", "Sub-13", "Sub-15", "Sub-17", "Sub-20", "Seniores" }));
        comboEscalão.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        comboProvíncia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Província", "Bengo", "Benguela", "Bié", "Cabinda", "Cuando", "Cuanza Norte", "Cuanza Sul", "Cubango", "Cunene", "Huambo", "Huíla", "Ícolo e Bengo", "Luanda\t", "Lunda Norte\t", "Lunda Sul\t", "Malanje\t", "Moxico\t", "Moxico Leste\t", "Namibe", "Uíge", "Zaire" }));
        comboProvíncia.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel48.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel48.setText("Escalão");

        jLabel49.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel49.setText("Apelido");

        jLabel50.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel50.setText("Data de Nascimento");

        jLabel51.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel51.setText("Altura (Cm)");

        jLabel52.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel52.setText("Morada");

        jLabel53.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel53.setText("Contacto");

        jLabel54.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel54.setText("Bilhete (B.I)");

        lblAnexarBilhete.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblAnexarBilhete.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAnexarBilhete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        lblAnexarBilhete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblAnexarBilhetelblAnexarBilhetePDFMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblAnexarBilhetelblAnexarBilhetePDFMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblAnexarBilhetelblAnexarBilhetePDFMouseExited(evt);
            }
        });

        txtNomeCompleto.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        txtApelido.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jData_de_Nasc.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jData_de_Nasc.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        try {
            jData_de_Nasc.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        jAltura.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jAltura.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        try {
            jAltura.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("#.##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        txtMorada.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jContacto.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jContacto.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        try {
            jContacto.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("### ### ###")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        txtBilhete.setEditable(false);
        txtBilhete.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        javax.swing.GroupLayout panelDadosdoJogadorLayout = new javax.swing.GroupLayout(panelDadosdoJogador);
        panelDadosdoJogador.setLayout(panelDadosdoJogadorLayout);
        panelDadosdoJogadorLayout.setHorizontalGroup(
            panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDadosdoJogadorLayout.createSequentialGroup()
                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDadosdoJogadorLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNomeCompleto, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtApelido, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jData_de_Nasc, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jAltura, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMorada, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboProvíncia, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboEscalão, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblAnexarBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDadosdoJogadorLayout.createSequentialGroup()
                        .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelDadosdoJogadorLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel49)
                                    .addComponent(jLabel50)
                                    .addComponent(jLabel46)))
                            .addGroup(panelDadosdoJogadorLayout.createSequentialGroup()
                                .addGap(187, 187, 187)
                                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel51)
                                    .addComponent(jLabel52)
                                    .addComponent(jLabel47))))
                        .addGap(120, 120, 120)
                        .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel54)
                            .addComponent(jLabel48)
                            .addComponent(jLabel53))))
                .addGap(56, 56, 56))
        );
        panelDadosdoJogadorLayout.setVerticalGroup(
            panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDadosdoJogadorLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtNomeCompleto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jAltura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12)
                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtApelido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMorada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboEscalão, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel50, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lblAnexarBilhete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelDadosdoJogadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(comboProvíncia, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jData_de_Nasc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(24, 24, 24))
        );

        jLabel45.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel45.setText("Dados Jogador");

        javax.swing.GroupLayout panelRound2Layout = new javax.swing.GroupLayout(panelRound2);
        panelRound2.setLayout(panelRound2Layout);
        panelRound2Layout.setHorizontalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel45)
                    .addComponent(panelDadosdoJogador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        panelRound2Layout.setVerticalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel45)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDadosdoJogador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelCentralLayout = new javax.swing.GroupLayout(panelCentral);
        panelCentral.setLayout(panelCentralLayout);
        panelCentralLayout.setHorizontalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelCentralLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addGroup(panelCentralLayout.createSequentialGroup()
                                .addComponent(panelDadosGerais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(panelFotodoJogador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelCentralLayout.createSequentialGroup()
                                .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(panelCentralLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel7)))
                .addGap(16, 16, 16))
        );
        panelCentralLayout.setVerticalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelFotodoJogador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelDadosGerais, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(81, 81, 81))
        );

        sp.setViewportView(panelCentral);

        add(sp, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void lblAnexarPDFLicençaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarPDFLicençaMouseClicked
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

               // txtLicença.setText(arquivoSelecionado.getName());

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null, "Voce não selecionou nenhum arquivo." + ex);
                Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Voce não selecionou nenhum arquivo!" +ex);
                nt.showNotification();

            }
            }

        
        txtLicença.setPreferredSize(new Dimension(64, 44));
        txtLicença.setMinimumSize(new Dimension(64, 44));
        txtLicença.setMaximumSize(new Dimension(64, 44));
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
    public boolean canImport(TransferSupport support) {
        return support.isDataFlavorSupported(DataFlavor.javaFileListFlavor);
    }

    @Override
    public boolean importData(TransferSupport support) {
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

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:

         // Verificar os campos se estão vazios Cad_Jogadores:

        Cad_Jogadores_Bean cjb = new Cad_Jogadores_Bean();
        Cad_Jogadores_Dao cdao = new Cad_Jogadores_Dao();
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

        if (txtLicença.getText().trim().isEmpty()) {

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

        else if(jAltura.getText().equals(" .  ")) {

            // JOptionPane.showMessageDialog(null, "Preencha o campo Data Altura! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Altura! ");
            nt.showNotification();

            jAltura.requestFocus();}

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

        if (txtBilhete.getText().trim().isEmpty()) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione o B.I!");

            nt.showNotification();

        }

        else {
            // Salvar PDF na Tabela Cad_Jogadores

            // Salvar Licença:

            byte[] licencaBytes = null;

            try {
                FileInputStream fis = new FileInputStream(arquivoSelecionado);
                licencaBytes = fis.readAllBytes();
            } catch (Exception e) {
                e.printStackTrace();
            }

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
            cjb.setAltura(jAltura.getValue().toString());
            cjb.setMorada(txtMorada.getText().trim());
            cjb.setProvíncia((String) comboProvíncia.getSelectedItem());
            cjb.setContacto(jContacto.getValue().toString());
            cjb.setEscalão((String) comboEscalão.getSelectedItem());
            cjb.setEpoca((String) comboEpoca.getSelectedItem());
            cjb.setLicença(licencaBytes);
            cjb.setBi(bilheteBytes);

            // Enviar foto para Tabela Cad_Jogadores :
            
            if(fotoPerfil != null){
                
                Image img = ((ImageIcon)fotoPerfil.getIcon()).getImage();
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
                //Enviar dados em Cad_Jogadores:
                cdao.Salvar(cjb);
            } catch (SQLException ex) {
                System.getLogger(Janela_Cad_Jogadores.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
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

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:

         limparCamposDadosPessoais();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void txtBilhetetxtBilheteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBilhetetxtBilheteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBilhetetxtBilheteActionPerformed

    private void lblAnexarBilhetelblAnexarBilhetePDFMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarBilhetelblAnexarBilhetePDFMouseExited
        // TODO add your handling code here:
        lblAnexarBilhete.setOpaque(false);
        lblAnexarBilhete.setForeground(Color.BLACK);
    }//GEN-LAST:event_lblAnexarBilhetelblAnexarBilhetePDFMouseExited

    private void lblAnexarBilhetelblAnexarBilhetePDFMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarBilhetelblAnexarBilhetePDFMouseEntered
        // TODO add your handling code here:
        lblAnexarBilhete.setOpaque(true);
        lblAnexarBilhete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblAnexarBilhete.setForeground(new Color(0,120,215));
    }//GEN-LAST:event_lblAnexarBilhetelblAnexarBilhetePDFMouseEntered

    private void lblAnexarBilhetelblAnexarBilhetePDFMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAnexarBilhetelblAnexarBilhetePDFMouseClicked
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

                txtLicença.setText(arquivoSelecionado.getName());

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null, "Voce não selecionou nenhum arquivo." + ex);
                Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Voce não selecionou nenhum arquivo!" +ex);
                nt.showNotification();

            }
        }

        txtLicença.setPreferredSize(new Dimension(64, 44));
        txtLicença.setMinimumSize(new Dimension(64, 44));
        txtLicença.setMaximumSize(new Dimension(64, 44));
    }//GEN-LAST:event_lblAnexarBilhetelblAnexarBilhetePDFMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private buttonGradient.ButtonGradient btnCancelar;
    private buttonGradient.ButtonGradient btnConfirmar;
    private buttonGradient.ButtonGradient btnSelecionarImagem;
    private combo_suggestion.ComboBoxSuggestion comboEpoca;
    private combo_suggestion.ComboBoxSuggestion comboEscalão;
    private combo_suggestion.ComboBoxSuggestion comboProvíncia;
    private textfield.CampoFormatado jAltura;
    private textfield.CampoFormatado jContacto;
    private textfield.CampoFormatado jData_de_Nasc;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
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
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel lblAnexarBilhete;
    private javax.swing.JLabel lblAnexarPDFLicença;
    private javax.swing.JLabel lblFoto;
    private JPanelRounder.PanelRound panelCentral;
    private JPanelRounder.PanelRound panelDadosGerais;
    private JPanelRounder.PanelRound panelDadosdoJogador;
    private JPanelRounder.PanelRound panelFotodoJogador;
    private JPanelRounder.PanelRound panelRound2;
    private javax.swing.JScrollPane sp;
    private textfield.CampoTexto txtApelido;
    private textfield.CampoTexto txtBilhete;
    private textfield.CampoTexto txtLicença;
    private textfield.CampoTexto txtMorada;
    private textfield.CampoTexto txtNomeCompleto;
    // End of variables declaration//GEN-END:variables
}

