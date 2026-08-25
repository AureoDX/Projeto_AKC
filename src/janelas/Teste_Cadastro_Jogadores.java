package janelas;

import JPanelRounder.PanelRound;
import Notification.Notification;
import UTIL.FotoPerfil;
import UTIL.ManipularImagem;
import borda_arredondada.RoundedBorder;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import controle.LimiteTexto;
import controle.ScrollBarCustom;
import controleDao.Cad_Jogadores_Dao;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Window;
import java.awt.datatransfer.DataFlavor;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.MaskFormatter;
import modelo.Cad_Jogadores_Bean;
import net.miginfocom.swing.MigLayout;
import textfield.CampoFormatado;
import visao.TelaPrincipal;

public class Teste_Cadastro_Jogadores extends javax.swing.JPanel {

    File arquivoBilhete;
    File arquivoContrato;
    File arquivoLicença;
    
    public Teste_Cadastro_Jogadores() {
        initComponents();
        setOpaque(false);
        
       /* addComponentListener(new ComponentAdapter() {
        @Override
        public void componentResized(ComponentEvent e) {
            SwingUtilities.invokeLater(() -> {
                panelCentral.revalidate();
                panelCentral.repaint();
            });
        }
        });*/
           
        panelCentral.setLayout(new MigLayout(
        "insets 0, fill",
        "[grow]",
        "[top]"
        ));
        panelCentral.setBackground(new Color(245, 247, 250));
        panelCentral.setOpaque(false);

        comboEpoca.setPreferredSize(new Dimension(140, 35));
        
        JPanel wrapperScroll = new JPanel(new MigLayout(
        "insets 0, fill",
        "[grow]",
        "[top]"
        )) {
            @Override
            public Dimension getPreferredSize() {
                if (getParent() != null) {
                    return new Dimension(getParent().getWidth(), super.getPreferredSize().height);
                }
                return super.getPreferredSize();
            }
        };
        wrapperScroll.setOpaque(false);
        
         btnSelecionarImagem.setIcon(new FlatSVGIcon(getClass().getResource("/icon/photo_s.svg")));
        
        panelTopo.removeAll();

        panelTopo.setLayout(new MigLayout(
            "insets 10, fillx,",
            "[left][grow][right]",
            "[]"
        ));
        panelTopo.setOpaque(false);

        panelTopo.add(lblCadastro_Equipa_Técnica, "align left");

        panelTopo.add(new JLabel(), "growx, pushx"); // ESPAÇO FLEXÍVEL

        panelTopo.add(comboEpoca, "align right, w 140!, h 35!");
    
    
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
        panelConteudo.add(panelFoto, "w 215!, growy");

        // BODY (coluna 1)
        panelConteudo.add(panelBody, "growx");
        wrapperScroll.add(panelConteudo, "alignx center, top, w min(100%,700px)");
        //panelCentral.add(panelConteudo, "alignx center, top, w min(90%,900px)");

       // montarUI();
        
        criarPainelFormulario();
          
    // 🔥 RECRIA LAYOUT
        panelTopo.setBackground(new Color(255, 255, 255));
        panelFoto.setBackground(new Color(255, 255, 255));
        panelFoto.setGradientColor(new Color(255, 255, 255));
        panelRound2.setBackground(new Color(255, 255, 255));
        panelRound2.setGradientColor(new Color(255, 255, 255));
        panelSelecionarFoto.setBackground(new Color(255, 255, 255));
        panelBody.setBackground(new Color(255, 255, 255));
        panelFooter.setBackground(new Color(255, 255, 255));
        panelBody.setGradientColor(new Color(255, 255, 255));
        
        panelIdentificação.setBackground(new Color(255, 255, 255));
        panelDocumentos.setBackground(new Color(255, 255, 255));
        panelLocalização_e_Função.setBackground(new Color(255, 255, 255));
        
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
        new RoundedBorder(30, new Color(37, 99, 235), 1.5f)
        );
        // BOTÃO CONFIRMAR
        btnConfirmar.setColor2(new Color(44, 98, 225));
        btnConfirmar.setColor1(new Color(44, 98, 225));
        btnConfirmar.setForeground(new Color(255, 255, 255));
        btnConfirmar.setRadius(30);
   
        // BOTÃO SELECIONAR FOTO
        btnSelecionarImagem.setColor2(new Color(44, 98, 225));
        btnSelecionarImagem.setColor1(new Color(44, 98, 225));
        btnSelecionarImagem.setForeground(new Color(255, 255, 255));
        btnSelecionarImagem.setRadius(30);
        
        // BOTÃO BILHETE
        btnAnexarPDFBilhete.setBackground(new Color(44, 98, 225));
        btnAnexarPDFBilhete.setForeground(new Color(255, 255, 255));
        
        // BOTÃO LICENÇA
        btnAnexarPDFLicença.setBackground(new Color(44, 98, 225));
        btnAnexarPDFLicença.setForeground(new Color(255, 255, 255));
        
        // BOTÃO CONTRATO
        btnAnexarPDFContrato.setBackground(new Color(44, 98, 225));
        btnAnexarPDFContrato.setForeground(new Color(255, 255, 255));
        
        txtNomeCompleto.setDocument(new LimiteTexto(25)); 
        txtApelido.setDocument(new LimiteTexto(25)); 
        //txtMorada.setDocument(new LimiteTexto(25));  
        
        // Configurar scroll Principal
        ScrollBarCustom sc = new ScrollBarCustom();
        sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        sp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setVerticalScrollBar(sc);
        sp.setHorizontalScrollBar(new ScrollBarCustom());
        sp.getViewport().setBackground(new Color(0,0,0,0));
        sp.getViewport().setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
        sp.setOpaque(false);
        sp.setViewportView(wrapperScroll); // 🔥 obrigatório
        sp.setBorder(null);
        sp.setViewportBorder(null);
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setOpaque(false);
        sp.setCorner(JScrollPane.UPPER_RIGHT_CORNER, p);
        
        btnAnexarPDFBilhete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAnexarPDFLicença.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAnexarPDFContrato.setCursor(new Cursor(Cursor.HAND_CURSOR));
              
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
       private JSeparator criarSeparador() {
    JSeparator s = new JSeparator();
    s.setPreferredSize(new Dimension(1, 1));
    s.setForeground(new Color(220, 220, 220));
    return s;
}

private void criarPainelFormulario() {
    
    // inputs
    String campo = "w min(100%,900px)";
    if (panelBody == null) return; // proteção
    
    panelBody.removeAll();
    
    panelBody.setLayout(new MigLayout(
    "wrap 2, insets 10, gap 20 10, fill",
    "[grow][grow]"
    )); 

    // título
    panelBody.add(Título("Identificação"), "span 2");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // labels
    panelBody.add(subTítulo("Nome Completo"),"align left");
    panelBody.add(subTítulo("Data de Nascimento"),"align left");
    
    panelBody.add(txtNomeCompleto, campo);
    panelBody.add(jData_de_Nasc, campo);

    // labels
    panelBody.add(subTítulo("Apelido"),"align left");
    panelBody.add(subTítulo("Contacto"),"align left");

    // inputs
    panelBody.add(txtApelido, campo);
    panelBody.add(jContacto, campo);

    // separador
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 DOCUMENTO
    panelBody.add(Título("Bilhete Pessoal"), "span 2");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    panelBody.add(txtBilhete, "span 2, w 410!, h 35!, wrap");
    panelBody.add(btnAnexarPDFBilhete, "span 2, growx, h 35!, wrap");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
    
    panelBody.add(Título("Licença"), "span 2");

    panelBody.add(txtLicença, "span 2, w 410!, h 35!, wrap");
    panelBody.add(btnAnexarPDFLicença, "span 2, growx, h 35!, wrap");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
    
    panelBody.add(Título("Contrato"), "span 2");
    
    panelBody.add(txtContrato, "span 2, w 410!, h 35!, wrap");
    panelBody.add(btnAnexarPDFContrato, "span 2, growx, h 35!, wrap");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 LOCALIZAÇÃO E FUNÇÃO
    panelBody.add(Título("Localização e Função"), "span 2");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    panelBody.add(subTítulo("Morada"), "align left");
    panelBody.add(subTítulo("Província"), "align left");

    panelBody.add(txtMorada, campo);
    panelBody.add(comboProvíncia, campo);

    panelBody.add(subTítulo("Altura(cm)"), "align left");
    panelBody.add(subTítulo("Escalão"), "align left");

    panelBody.add(jAltura, campo);
    panelBody.add(comboEscalão, campo);
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
  

    // 🔥 BOTÕES
    panelBody.add(btnConfirmar, "h 40!, growx, gapy 20");
    panelBody.add(btnCancelar, "h 40!, growx, gapy 20");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    panelBody.revalidate();
    panelBody.repaint();


    // =========================
    // PANEL FOTO
    // =========================
    panelFoto.removeAll();
    panelFoto.setLayout(new MigLayout("wrap 1, insets 10, gap 20 10","[grow]"));
       
    // título (opcional)
    panelFoto.add(Título("Foto do Jogador"),"align center");
    panelFoto.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
    
    panelRound2.removeAll();
    panelRound2.setLayout(new MigLayout("wrap 1, insets 0, gap 10 10","[grow]"));
    panelRound2.setPreferredSize(new Dimension(180, 180));
    
    // FOTO
    panelFoto.add(panelRound2, "center");
    lblFoto.setPreferredSize(new Dimension(180, 180));
    panelRound2.add(lblFoto, "w 145!, h 180!");
    btnSelecionarImagem.setPreferredSize(new Dimension(0, 38));
    panelFoto.add(btnSelecionarImagem, "growx");


    // =========================
     // REFRESH FOTO
    // =========================
    panelFoto.revalidate();
    panelFoto.repaint();
    // REFRESH
    // =========================
    panelBody.revalidate();
    panelBody.repaint();
    }

    private void limparCamposDadosPessoais () {
        
    txtNomeCompleto.setText("");
    txtApelido.setText("");            
    jData_de_Nasc.setText("");
    txtMorada.setText("");
    jAltura.setText("");
    comboProvíncia.setSelectedIndex(0);
    comboEscalão.setSelectedIndex(0);
    comboEpoca.setSelectedIndex(0);
    jContacto.setText("");
    txtBilhete.setText(""); 
    txtLicença.setText(""); 
    txtContrato.setText(""); 
    lblFoto.setIcon(iconePadrao);
     }
    // Ícone padrão da foto
    Icon iconePadrao = new ImageIcon(getClass().getResource("/icon/icons8-convidado-masculino-100.png"));
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sp = new javax.swing.JScrollPane();
        panelCentral = new javax.swing.JPanel();
        panelBody = new JPanelRounder.PanelRound();
        panelIdentificação = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        txtNomeCompleto = new textfield.CampoTexto();
        jLabel49 = new javax.swing.JLabel();
        txtApelido = new textfield.CampoTexto();
        jContacto = new textfield.CampoFormatado();
        jLabel53 = new javax.swing.JLabel();
        jData_de_Nasc = new textfield.CampoFormatado();
        jLabel50 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        panelLocalização_e_Função = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        txtMorada = new textfield.CampoTexto();
        comboProvíncia = new combo_suggestion.ComboBoxSuggestion();
        comboEscalão = new combo_suggestion.ComboBoxSuggestion();
        jAltura = new textfield.CampoFormatado();
        jLabel51 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        panelDocumentos = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        txtBilhete = new textfield.CampoTexto();
        btnAnexarPDFBilhete = new javax.swing.JButton();
        txtLicença = new textfield.CampoTexto();
        jLabel13 = new javax.swing.JLabel();
        btnAnexarPDFLicença = new javax.swing.JButton();
        txtContrato = new textfield.CampoTexto();
        btnAnexarPDFContrato = new javax.swing.JButton();
        panelFooter = new javax.swing.JPanel();
        btnConfirmar = new buttonGradient.ButtonGradient();
        btnCancelar = new buttonGradient.ButtonGradient();
        panelFoto = new JPanelRounder.PanelRound();
        panelRound2 = new JPanelRounder.PanelRound();
        lblFoto = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        panelSelecionarFoto = new javax.swing.JPanel();
        btnSelecionarImagem = new buttonGradient.ButtonGradient();
        panelTopo = new javax.swing.JPanel();
        comboEpoca = new combo_suggestion.ComboBoxSuggestion();
        lblCadastro_Equipa_Técnica = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(765, 727));
        setLayout(new java.awt.BorderLayout());

        sp.setPreferredSize(new java.awt.Dimension(765, 1050));

        panelCentral.setPreferredSize(new java.awt.Dimension(765, 1050));

        panelBody.setPreferredSize(new java.awt.Dimension(509, 594));

        panelIdentificação.setBackground(new java.awt.Color(102, 102, 255));
        panelIdentificação.setPreferredSize(new java.awt.Dimension(455, 156));

        jLabel46.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel46.setText("Nome Completo");

        txtNomeCompleto.setBackground(new java.awt.Color(242, 242, 242));

        jLabel49.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel49.setText("Apelido");

        txtApelido.setBackground(new java.awt.Color(242, 242, 242));

        jContacto.setBackground(new java.awt.Color(242, 242, 242));
        jContacto.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jContacto.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        try {
            jContacto.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("### ### ###")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        jLabel53.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel53.setText("Contacto");

        jData_de_Nasc.setBackground(new java.awt.Color(242, 242, 242));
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
                    .addComponent(jLabel50)
                    .addComponent(txtNomeCompleto, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(jData_de_Nasc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtApelido, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel53)
                    .addComponent(jContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel49))
                .addGap(6, 6, 6))
        );
        panelIdentificaçãoLayout.setVerticalGroup(
            panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelIdentificaçãoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(txtApelido, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNomeCompleto, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelIdentificaçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jData_de_Nasc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jContacto, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel45.setBackground(new java.awt.Color(0, 0, 0));
        jLabel45.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel45.setText("Identificação");

        panelLocalização_e_Função.setBackground(new java.awt.Color(153, 102, 255));

        jLabel47.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel47.setText("Morada");

        jLabel54.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel54.setText("Província");

        jLabel56.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel56.setText("Escalão");

        txtMorada.setBackground(new java.awt.Color(242, 242, 242));

        comboProvíncia.setBackground(new java.awt.Color(242, 242, 242));
        comboProvíncia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Província", "Bengo", "Benguela", "Bié", "Cabinda", "Cuando", "Cuanza Norte", "Cuanza Sul", "Cubango", "Cunene", "Huambo", "Huíla", "Ícolo e Bengo", "Luanda\t", "Lunda Norte\t", "Lunda Sul\t", "Malanje\t", "Moxico\t", "Moxico Leste\t", "Namibe", "Uíge", "Zaire" }));

        comboEscalão.setBackground(new java.awt.Color(242, 242, 242));
        comboEscalão.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Escalão", "Escolinha", "Sub-13", "Sub-15", "Sub-17", "Sub-20", "Seniores" }));

        jAltura.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jAltura.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        try {
            jAltura.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("#.##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        jLabel51.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel51.setText("Altura (Cm)");

        javax.swing.GroupLayout panelLocalização_e_FunçãoLayout = new javax.swing.GroupLayout(panelLocalização_e_Função);
        panelLocalização_e_Função.setLayout(panelLocalização_e_FunçãoLayout);
        panelLocalização_e_FunçãoLayout.setHorizontalGroup(
            panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLocalização_e_FunçãoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel47)
                    .addComponent(txtMorada, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelLocalização_e_FunçãoLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jAltura, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel51))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel56)
                    .addComponent(comboEscalão, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboProvíncia, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel54))
                .addGap(94, 94, 94))
        );
        panelLocalização_e_FunçãoLayout.setVerticalGroup(
            panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLocalização_e_FunçãoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMorada, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboProvíncia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLocalização_e_FunçãoLayout.createSequentialGroup()
                        .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboEscalão, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelLocalização_e_FunçãoLayout.createSequentialGroup()
                        .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jAltura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        jLabel48.setBackground(new java.awt.Color(0, 0, 0));
        jLabel48.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel48.setText("Localização e Função");

        panelDocumentos.setBackground(new java.awt.Color(255, 151, 50));

        jLabel19.setBackground(new java.awt.Color(0, 0, 0));
        jLabel19.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel19.setText("Bilhete Pessoal");

        txtBilhete.setEditable(false);

        btnAnexarPDFBilhete.setBackground(new java.awt.Color(53, 132, 225));
        btnAnexarPDFBilhete.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAnexarPDFBilhete.setForeground(new java.awt.Color(255, 255, 255));
        btnAnexarPDFBilhete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        btnAnexarPDFBilhete.setText("Anexar PDF");
        btnAnexarPDFBilhete.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnAnexarPDFBilhete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnAnexarPDFBilheteMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnAnexarPDFBilheteMouseExited(evt);
            }
        });
        btnAnexarPDFBilhete.addActionListener(this::btnAnexarPDFBilheteActionPerformed);

        txtLicença.setEditable(false);

        jLabel13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel13.setText("Licença");

        btnAnexarPDFLicença.setBackground(new java.awt.Color(53, 132, 225));
        btnAnexarPDFLicença.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAnexarPDFLicença.setForeground(new java.awt.Color(255, 255, 255));
        btnAnexarPDFLicença.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        btnAnexarPDFLicença.setText("Anexar PDF");
        btnAnexarPDFLicença.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnAnexarPDFLicença.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnAnexarPDFLicençaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnAnexarPDFLicençaMouseExited(evt);
            }
        });
        btnAnexarPDFLicença.addActionListener(this::btnAnexarPDFLicençaActionPerformed);

        txtContrato.setEditable(false);

        btnAnexarPDFContrato.setBackground(new java.awt.Color(53, 132, 225));
        btnAnexarPDFContrato.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAnexarPDFContrato.setForeground(new java.awt.Color(255, 255, 255));
        btnAnexarPDFContrato.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        btnAnexarPDFContrato.setText("Anexar PDF");
        btnAnexarPDFContrato.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnAnexarPDFContrato.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnAnexarPDFContratoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnAnexarPDFContratoMouseExited(evt);
            }
        });
        btnAnexarPDFContrato.addActionListener(this::btnAnexarPDFContratoActionPerformed);

        javax.swing.GroupLayout panelDocumentosLayout = new javax.swing.GroupLayout(panelDocumentos);
        panelDocumentos.setLayout(panelDocumentosLayout);
        panelDocumentosLayout.setHorizontalGroup(
            panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDocumentosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDocumentosLayout.createSequentialGroup()
                        .addGroup(panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAnexarPDFContrato))
                    .addGroup(panelDocumentosLayout.createSequentialGroup()
                        .addGroup(panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtLicença, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtBilhete, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAnexarPDFBilhete, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnAnexarPDFLicença, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addContainerGap())
        );
        panelDocumentosLayout.setVerticalGroup(
            panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDocumentosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnexarPDFBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtContrato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnexarPDFContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDocumentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtLicença, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnexarPDFLicença, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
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

        javax.swing.GroupLayout panelBodyLayout = new javax.swing.GroupLayout(panelBody);
        panelBody.setLayout(panelBodyLayout);
        panelBodyLayout.setHorizontalGroup(
            panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBodyLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelDocumentos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel45)
                        .addComponent(jLabel48)
                        .addComponent(panelLocalização_e_Função, javax.swing.GroupLayout.PREFERRED_SIZE, 418, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(panelFooter, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelIdentificação, javax.swing.GroupLayout.DEFAULT_SIZE, 418, Short.MAX_VALUE))
                .addGap(44, 44, 44))
        );
        panelBodyLayout.setVerticalGroup(
            panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBodyLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelIdentificação, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelDocumentos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel48)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelLocalização_e_Função, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelFooter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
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

        btnSelecionarImagem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/photo-camera.png"))); // NOI18N
        btnSelecionarImagem.setText("Selecione");
        btnSelecionarImagem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSelecionarImagem.addActionListener(this::btnSelecionarImagemActionPerformed);

        javax.swing.GroupLayout panelSelecionarFotoLayout = new javax.swing.GroupLayout(panelSelecionarFoto);
        panelSelecionarFoto.setLayout(panelSelecionarFotoLayout);
        panelSelecionarFotoLayout.setHorizontalGroup(
            panelSelecionarFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSelecionarFotoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnSelecionarImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelSelecionarFotoLayout.setVerticalGroup(
            panelSelecionarFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSelecionarFotoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnSelecionarImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelFotoLayout = new javax.swing.GroupLayout(panelFoto);
        panelFoto.setLayout(panelFotoLayout);
        panelFotoLayout.setHorizontalGroup(
            panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFotoLayout.createSequentialGroup()
                        .addGroup(panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(panelSelecionarFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelFotoLayout.setVerticalGroup(
            panelFotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFotoLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel2)
                .addGap(6, 6, 6)
                .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelSelecionarFoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(383, Short.MAX_VALUE))
        );

        panelTopo.setOpaque(false);

        comboEpoca.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Epoca", "2026/27", "2027/28", "2028/29", "2029/30" }));
        comboEpoca.addActionListener(this::comboEpocaActionPerformed);

        lblCadastro_Equipa_Técnica.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblCadastro_Equipa_Técnica.setText("Cadastro Jogadores");

        javax.swing.GroupLayout panelTopoLayout = new javax.swing.GroupLayout(panelTopo);
        panelTopo.setLayout(panelTopoLayout);
        panelTopoLayout.setHorizontalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTopoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCadastro_Equipa_Técnica)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 369, Short.MAX_VALUE)
                .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelTopoLayout.setVerticalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTopoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCadastro_Equipa_Técnica))
                .addContainerGap())
        );

        javax.swing.GroupLayout panelCentralLayout = new javax.swing.GroupLayout(panelCentral);
        panelCentral.setLayout(panelCentralLayout);
        panelCentralLayout.setHorizontalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelCentralLayout.createSequentialGroup()
                        .addComponent(panelFoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelBody, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(44, 44, 44))
        );
        panelCentralLayout.setVerticalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelBody, javax.swing.GroupLayout.DEFAULT_SIZE, 722, Short.MAX_VALUE)
                    .addComponent(panelFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 664, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 260, Short.MAX_VALUE))
        );

        sp.setViewportView(panelCentral);

        add(sp, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void comboEpocaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboEpocaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboEpocaActionPerformed

    private void btnSelecionarImagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelecionarImagemActionPerformed
        // TODO add your handling code here:

        TelaPrincipal frame = null;
        JFrame framePrincipal = new JFrame();
        framePrincipal.setIconImage(new ImageIcon(getClass().getResource("/imagens/Logo AKÁCIAS.FC pp.png")).getImage());

        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Selecionar Foto");
        fc.setFileSelectionMode(JFileChooser.FILES_ONLY);

        FileNameExtensionFilter fl = new FileNameExtensionFilter("Imagem JPEG (*.jpg)", "jpg");
        fc.setFileFilter(fl);

        int res = fc.showOpenDialog(null);

        if (res == JFileChooser.APPROVE_OPTION) {

            try {
                File arquivo = fc.getSelectedFile();
                String nome = arquivo.getName().toLowerCase();

                if (!nome.endsWith(".jpg")) {

                    //JOptionPane.showMessageDialog(this, "Formato não suportado! Apenas JPEG.");
                    return;
                }
                                
                 BufferedImage img = ImageIO.read(arquivo);
                // 🔥 redimensiona com qualidade (opcional)
                BufferedImage imgFinal = ManipularImagem.redimensionarProporcional(
                    img,
                    180,
                    180
                );

                lblFoto.setIcon(new ImageIcon(imgFinal));

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao carregar imagem!");
            }
        }
    }//GEN-LAST:event_btnSelecionarImagemActionPerformed

    private void btnAnexarPDFBilheteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAnexarPDFBilheteMouseEntered
        // TODO add your handling code here:
       /* btnAnexarPDF.setOpaque(true);
        btnAnexarPDF.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAnexarPDF.setForeground(new Color(0,120,215));*/
    }//GEN-LAST:event_btnAnexarPDFBilheteMouseEntered

    private void btnAnexarPDFBilheteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAnexarPDFBilheteMouseExited
        // TODO add your handling code here:
       /* btnAnexarPDF.setOpaque(false);
        btnAnexarPDF.setForeground(Color.BLACK);*/
    }//GEN-LAST:event_btnAnexarPDFBilheteMouseExited

    private void btnAnexarPDFBilheteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnexarPDFBilheteActionPerformed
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

                arquivoBilhete = fc.getSelectedFile();

                txtBilhete.setText(arquivoBilhete.getName());
                txtBilhete.setToolTipText(arquivoBilhete.getAbsolutePath());

            } catch (Exception ex) {

                //JOptionPane.showMessageDialog(null, "Voce não selecionou nenhum arquivo." + ex);
                Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Voce não selecionou nenhum arquivo!" +ex);
                nt.showNotification();

            }
        }

        txtBilhete.setPreferredSize(new Dimension(64, 44));
        txtBilhete.setMinimumSize(new Dimension(64, 44));
        txtBilhete.setMaximumSize(new Dimension(64, 44));
    }//GEN-LAST:event_btnAnexarPDFBilheteActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:

        // Verificar os campos se estão vazios Cad_Jogadores:

        Cad_Jogadores_Bean cjb = new Cad_Jogadores_Bean();
        Cad_Jogadores_Dao cdao = new Cad_Jogadores_Dao();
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
        
        else if(jAltura.getText().trim().equals(" .  ")) {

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

        } else
        if (txtLicença.getText().trim().isEmpty()) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione a Licença!");

            nt.showNotification();

        }
         
        else
        if (txtContrato.getText().trim().isEmpty()) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione o Contrato!");

            nt.showNotification();

        }

        else {
            // Salvar PDF na Tabela Cad_ Jogadores

            // Salvar Bilhete:

            byte[] bilheteBytes = null;

            try {
                FileInputStream fis = new FileInputStream(arquivoBilhete);
                bilheteBytes = fis.readAllBytes();
            } catch (Exception e) {
                e.printStackTrace();
            }
            // Salvar Licença:

            byte[] licençaBytes = null;

            try {
                FileInputStream fis = new FileInputStream(arquivoLicença);
                licençaBytes = fis.readAllBytes();
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            // Salvar Contrato:

            byte[] contratoBytes = null;

            try {
                FileInputStream fis = new FileInputStream(arquivoContrato);
                contratoBytes = fis.readAllBytes();
            } catch (Exception e) {
                e.printStackTrace();
            }

            cjb.setNomecompleto(txtNomeCompleto.getText().trim());
            cjb.setApelido(txtApelido.getText().trim());
            cjb.setData_de_nasc(jData_de_Nasc.getValue().toString());
            cjb.setMorada(txtMorada.getText().trim());
            cjb.setAltura(jAltura.getValue().toString());
            cjb.setProvíncia((String) comboProvíncia.getSelectedItem());
            cjb.setContacto(jContacto.getValue().toString());
            cjb.setEscalão((String) comboEscalão.getSelectedItem());
            cjb.setEpoca((String) comboEpoca.getSelectedItem());
            cjb.setBi(bilheteBytes);
            cjb.setLicença(licençaBytes);
            cjb.setContrato(contratoBytes);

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
                    ImageIO.write(bi, "jpg", buffer1);
                } catch (IOException ex) {
                    System.getLogger(Teste_Cadastro_Jogadores.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }

                cjb.setFoto(buffer1.toByteArray());

            }
          
            try {
                //Enviar dados em Cad_Jogadores:
                cdao.Salvar(cjb);
            } catch (SQLException ex) {
                System.getLogger(Teste_Cadastro_Jogadores.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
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

    private void btnAnexarPDFLicençaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAnexarPDFLicençaMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAnexarPDFLicençaMouseEntered

    private void btnAnexarPDFLicençaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAnexarPDFLicençaMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAnexarPDFLicençaMouseExited

    private void btnAnexarPDFLicençaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnexarPDFLicençaActionPerformed
        // TODO add your handling code here:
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

                arquivoLicença = fc.getSelectedFile();

                txtLicença.setText(arquivoLicença.getName());

            } catch (Exception ex) {

                //JOptionPane.showMessageDialog(null, "Voce não selecionou nenhum arquivo." + ex);
                Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Voce não selecionou nenhum arquivo!" +ex);
                nt.showNotification();

            }
        }

        txtLicença.setPreferredSize(new Dimension(64, 44));
        txtLicença.setMinimumSize(new Dimension(64, 44));
        txtLicença.setMaximumSize(new Dimension(64, 44));
    }//GEN-LAST:event_btnAnexarPDFLicençaActionPerformed

    private void btnAnexarPDFContratoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAnexarPDFContratoMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAnexarPDFContratoMouseEntered

    private void btnAnexarPDFContratoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAnexarPDFContratoMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAnexarPDFContratoMouseExited

    private void btnAnexarPDFContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnexarPDFContratoActionPerformed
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

                arquivoContrato = fc.getSelectedFile();

                txtContrato.setText(arquivoContrato.getName());
                txtContrato.setToolTipText(arquivoContrato.getAbsolutePath());

            } catch (Exception ex) {

                //JOptionPane.showMessageDialog(null, "Voce não selecionou nenhum arquivo." + ex);
                Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Voce não selecionou nenhum arquivo!" +ex);
                nt.showNotification();

            }
        }

        txtContrato.setPreferredSize(new Dimension(64, 44));
        txtContrato.setMinimumSize(new Dimension(64, 44));
        txtContrato.setMaximumSize(new Dimension(64, 44));
    }//GEN-LAST:event_btnAnexarPDFContratoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnexarPDFBilhete;
    private javax.swing.JButton btnAnexarPDFContrato;
    private javax.swing.JButton btnAnexarPDFLicença;
    private buttonGradient.ButtonGradient btnCancelar;
    private buttonGradient.ButtonGradient btnConfirmar;
    private buttonGradient.ButtonGradient btnSelecionarImagem;
    private combo_suggestion.ComboBoxSuggestion comboEpoca;
    private combo_suggestion.ComboBoxSuggestion comboEscalão;
    private combo_suggestion.ComboBoxSuggestion comboProvíncia;
    private textfield.CampoFormatado jAltura;
    private textfield.CampoFormatado jContacto;
    private textfield.CampoFormatado jData_de_Nasc;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel lblCadastro_Equipa_Técnica;
    private javax.swing.JLabel lblFoto;
    private JPanelRounder.PanelRound panelBody;
    private javax.swing.JPanel panelCentral;
    private javax.swing.JPanel panelDocumentos;
    private javax.swing.JPanel panelFooter;
    private JPanelRounder.PanelRound panelFoto;
    private javax.swing.JPanel panelIdentificação;
    private javax.swing.JPanel panelLocalização_e_Função;
    private JPanelRounder.PanelRound panelRound2;
    private javax.swing.JPanel panelSelecionarFoto;
    private javax.swing.JPanel panelTopo;
    private javax.swing.JScrollPane sp;
    private textfield.CampoTexto txtApelido;
    private textfield.CampoTexto txtBilhete;
    private textfield.CampoTexto txtContrato;
    private textfield.CampoTexto txtLicença;
    private textfield.CampoTexto txtMorada;
    private textfield.CampoTexto txtNomeCompleto;
    // End of variables declaration//GEN-END:variables
}
