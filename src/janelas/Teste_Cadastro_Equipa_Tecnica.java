package janelas;

import JPanelRounder.PanelRound;
import Notification.Notification;
import UTIL.FotoPerfil;
import UTIL.ManipularImagem;
import borda_arredondada.RoundedBorder;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.raven.chart.Chart;
import combo_suggestion.ComboBoxSuggestion;
import controle.LimiteTexto;
import controle.ScrollBarCustom;
import controleDao.Cad_equipa_tecnica_Dao;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Window;
import java.awt.datatransfer.DataFlavor;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.filechooser.FileNameExtensionFilter;
import modelo.Cad_equipa_tecnica_Bean;
import net.miginfocom.swing.MigLayout;
import textfield.CampoFormatado;
import textfield.CampoTexto;
import visao.TelaPrincipal;

public class Teste_Cadastro_Equipa_Tecnica extends javax.swing.JPanel{

    File arquivoBilhete;
    File arquivoContrato;
    File arquivoLicença;
        
        public Teste_Cadastro_Equipa_Tecnica() {
        initComponents();
        setOpaque(false);
        
        /*addComponentListener(new ComponentAdapter() {
        @Override
        public void componentResized(ComponentEvent e) {
            SwingUtilities.invokeLater(() -> {
                panelCentral.revalidate();
                panelCentral.repaint();
            });
        }
        });*/
             
        // ================= PANEL CENTRAL =================
        // ================= CENTRAL =================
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
        panelTopo.add(comboJornada, "align right, w 140!, h 35!");
    
    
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
        panelBody.setGradientColor(new Color(255, 255, 255));
        
        panelIdentificação.setBackground(new Color(255, 255, 255));
        panelDocumento.setBackground(new Color(255, 255, 255));
        panelLocalização_e_Função.setBackground(new Color(255, 255, 255));
        panelDisciplinar.setBackground(new Color(255, 255, 255));
       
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
        // BOTÃO ANEXAR BILHETE
        btnAnexarPDF.setBackground(new Color(44, 98, 225));
        btnAnexarPDF.setForeground(new Color(255, 255, 255));
        
        btnAnexarPDF.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // BOTÃO ANEXAR CONTRATO
        btnAnexarPDF.setBackground(new Color(44, 98, 225));
        btnAnexarPDF.setForeground(new Color(255, 255, 255));
        
        btnAnexarPDF.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        txtNomeCompleto.setDocument(new LimiteTexto(25)); 
        txtApelido.setDocument(new LimiteTexto(25)); 
        //txtMorada.setDocument(new LimiteTexto(25)); 
     
        
        ScrollBarCustom sc = new ScrollBarCustom();
        sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        sp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setVerticalScrollBar(sc);
        sp.setHorizontalScrollBar(new ScrollBarCustom());
        sp.getViewport().setBackground(new Color(0,0,0,0));
        //sp.getViewport().setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
        sp.setViewportView(wrapperScroll); // 🔥 obrigatório
        sp.setBorder(null);
        sp.setViewportBorder(null);
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setOpaque(false);
        sp.setCorner(JScrollPane.UPPER_RIGHT_CORNER, p);
           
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
    String campoSpinner = "w 100%, h 35!";
    txtBilhete.setCaretPosition(0);
    
    panelBody.removeAll();

    panelBody.setLayout(new MigLayout(
    "wrap 2, insets 10, gap 20 10, fillx",
    "[grow, fill][grow, fill]"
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
    panelBody.add(btnAnexarPDF, "span 2, growx, h 35!, wrap");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");
    
    // CONTRATO-------------------------------------
    
    panelBody.add(Título("Contrato"), "span 2");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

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

    panelBody.add(subTítulo("Função"), "align left");
    panelBody.add(subTítulo("Escalão"), "align left");

    panelBody.add(comboFunção, campo);
    panelBody.add(comboEscalão, campo);
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 DISCIPLINAR
    panelBody.add(Título("Disciplinar"), "span 2");
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    panelBody.add(subTítulo("Cartões Amarelos"), "align left");
    panelBody.add(subTítulo("Cartões Vermelhos"), "align left");

    panelBody.add(spinnerAmarelo, campoSpinner);
    panelBody.add(spinnerVermelho, campoSpinner);
    panelBody.add(criarSeparador(), "span 2, growx, h 2!, gapbottom 5");

    // 🔥 BOTÕES
    panelBody.add(btnConfirmar, "h 40!, growx, gapy 20");
    panelBody.add(btnCancelar, "h 40!, growx, gapy 20");

    panelBody.revalidate();
    panelBody.repaint();


    // =========================
    // PANEL FOTO
    // =========================
    panelFoto.removeAll();
    panelFoto.setLayout(new MigLayout("wrap 1, insets 10, gap 20 10","[grow]"));
    
    // título (opcional)
    panelFoto.add(Título("Foto do membro"),"align center");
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
    // REFRESH PANEL BODY
    // =========================
    panelBody.revalidate();
    panelBody.repaint();
    // REFRESH FOTO
    // =========================
    panelFoto.revalidate();
    panelFoto.repaint();
    }

    private void limparCamposDadosPessoais () {
        
    txtNomeCompleto.setText("");
    txtApelido.setText("");            
    jData_de_Nasc.setText("");
    txtMorada.setText("");
    comboProvíncia.setSelectedIndex(0);
    comboEscalão.setSelectedIndex(0);
    comboEpoca.setSelectedIndex(0);
    comboFunção.setSelectedIndex(0);
    spinnerAmarelo.setValue(0);
    spinnerVermelho.setValue(0);
    jContacto.setText("");
    txtBilhete.setText(""); 
    txtContrato.setText(""); 
    lblFoto.setIcon(iconePadrao);
     }
    // Ícone padrão da foto
    Icon iconePadrao = new ImageIcon(getClass().getResource("/icon/icons8-convidado-masculino-100.png")); 
   
    @SuppressWarnings("unchecked")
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
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        txtMorada = new textfield.CampoTexto();
        comboProvíncia = new combo_suggestion.ComboBoxSuggestion();
        comboEscalão = new combo_suggestion.ComboBoxSuggestion();
        comboFunção = new combo_suggestion.ComboBoxSuggestion();
        jLabel48 = new javax.swing.JLabel();
        jLabel60 = new javax.swing.JLabel();
        panelDisciplinar = new javax.swing.JPanel();
        jLabel57 = new javax.swing.JLabel();
        spinnerAmarelo = new javax.swing.JSpinner();
        spinnerVermelho = new javax.swing.JSpinner();
        jLabel58 = new javax.swing.JLabel();
        panelDocumento = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        txtBilhete = new textfield.CampoTexto();
        btnAnexarPDF = new javax.swing.JButton();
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
        comboJornada = new combo_suggestion.ComboBoxSuggestion();

        setLayout(new java.awt.BorderLayout());

        sp.setPreferredSize(new java.awt.Dimension(765, 1050));

        panelCentral.setPreferredSize(new java.awt.Dimension(778, 1050));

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

        jLabel45.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel45.setText("Identificação");

        panelLocalização_e_Função.setBackground(new java.awt.Color(153, 102, 255));

        jLabel47.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel47.setText("Morada");

        jLabel54.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel54.setText("Província");

        jLabel55.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel55.setText("Função");

        jLabel56.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel56.setText("Escalão");

        txtMorada.setBackground(new java.awt.Color(242, 242, 242));

        comboProvíncia.setBackground(new java.awt.Color(242, 242, 242));
        comboProvíncia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Província", "Bengo", "Benguela", "Bié", "Cabinda", "Cuando", "Cuanza Norte", "Cuanza Sul", "Cubango", "Cunene", "Huambo", "Huíla", "Ícolo e Bengo", "Luanda\t", "Lunda Norte\t", "Lunda Sul\t", "Malanje\t", "Moxico\t", "Moxico Leste\t", "Namibe", "Uíge", "Zaire" }));

        comboEscalão.setBackground(new java.awt.Color(242, 242, 242));
        comboEscalão.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Escalão", "Escolinha", "Sub-13", "Sub-15", "Sub-17", "Sub-20", "Seniores" }));

        comboFunção.setBackground(new java.awt.Color(242, 242, 242));
        comboFunção.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Função", "Treinador", "Adjunto", "Delegado", "Preparador Físico" }));

        javax.swing.GroupLayout panelLocalização_e_FunçãoLayout = new javax.swing.GroupLayout(panelLocalização_e_Função);
        panelLocalização_e_Função.setLayout(panelLocalização_e_FunçãoLayout);
        panelLocalização_e_FunçãoLayout.setHorizontalGroup(
            panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLocalização_e_FunçãoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel47, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel56, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMorada, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(comboEscalão, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 187, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comboProvíncia, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel55)
                    .addComponent(jLabel54)
                    .addComponent(comboFunção, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(105, 105, 105))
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
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelLocalização_e_FunçãoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboFunção, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboEscalão, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel48.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel48.setText("Localização e Função");

        jLabel60.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel60.setText("Disciplinar");

        panelDisciplinar.setBackground(new java.awt.Color(255, 0, 153));

        jLabel57.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel57.setText("Amarelo");

        spinnerAmarelo.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        spinnerVermelho.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        jLabel58.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel58.setText("Vermelho");

        javax.swing.GroupLayout panelDisciplinarLayout = new javax.swing.GroupLayout(panelDisciplinar);
        panelDisciplinar.setLayout(panelDisciplinarLayout);
        panelDisciplinarLayout.setHorizontalGroup(
            panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDisciplinarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spinnerAmarelo, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel57))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spinnerVermelho, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel58))
                .addContainerGap())
        );
        panelDisciplinarLayout.setVerticalGroup(
            panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDisciplinarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDisciplinarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDisciplinarLayout.createSequentialGroup()
                        .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerAmarelo, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDisciplinarLayout.createSequentialGroup()
                        .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spinnerVermelho, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        panelDocumento.setBackground(new java.awt.Color(255, 151, 50));

        jLabel19.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel19.setText("Bilhete Pessoal");

        txtBilhete.setEditable(false);

        btnAnexarPDF.setBackground(new java.awt.Color(53, 132, 225));
        btnAnexarPDF.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAnexarPDF.setForeground(new java.awt.Color(255, 255, 255));
        btnAnexarPDF.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pdf.24.png"))); // NOI18N
        btnAnexarPDF.setText("Anexar PDF");
        btnAnexarPDF.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnAnexarPDF.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnAnexarPDFMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnAnexarPDFMouseExited(evt);
            }
        });
        btnAnexarPDF.addActionListener(this::btnAnexarPDFActionPerformed);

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

        javax.swing.GroupLayout panelDocumentoLayout = new javax.swing.GroupLayout(panelDocumento);
        panelDocumento.setLayout(panelDocumentoLayout);
        panelDocumentoLayout.setHorizontalGroup(
            panelDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDocumentoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDocumentoLayout.createSequentialGroup()
                        .addGroup(panelDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel19)
                            .addComponent(txtBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAnexarPDF))
                    .addGroup(panelDocumentoLayout.createSequentialGroup()
                        .addComponent(txtContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAnexarPDFContrato)))
                .addContainerGap())
        );
        panelDocumentoLayout.setVerticalGroup(
            panelDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDocumentoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBilhete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnexarPDF, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDocumentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtContrato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnexarPDFContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        panelFooter.setOpaque(false);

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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                    .addComponent(panelDocumento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelDisciplinar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel45)
                        .addComponent(jLabel48)
                        .addComponent(jLabel60)
                        .addComponent(panelLocalização_e_Função, javax.swing.GroupLayout.PREFERRED_SIZE, 418, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(panelFooter, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelIdentificação, javax.swing.GroupLayout.DEFAULT_SIZE, 418, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelBodyLayout.setVerticalGroup(
            panelBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBodyLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelIdentificação, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel48)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelLocalização_e_Função, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel60)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDisciplinar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelFooter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        jLabel2.setText("Foto Membro Técnico");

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
                .addContainerGap(442, Short.MAX_VALUE))
        );

        panelTopo.setOpaque(false);

        comboEpoca.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Epoca", "2026/27", "2027/28", "2028/29", "2029/30" }));
        comboEpoca.addActionListener(this::comboEpocaActionPerformed);

        lblCadastro_Equipa_Técnica.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblCadastro_Equipa_Técnica.setText("Cadastro Equipa Técnica");

        comboJornada.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Jornada", "1º Jornada", "2º Jornada", "3º Jornada", "4º Jornada", "5º Jornada", "6º Jornada", "7º Jornada", "8º Jornada", "9º Jornada", "10º Jornada", "11º Jornada", "12º Jornada", "13º Jornada", "14º Jornada", "15º Jornada", "16º Jornada", "17º Jornada", "18º Jornada", "19º Jornada", "20º Jornada", "21º Jornada", "22º Jornada", "23º Jornada", "24º Jornada", "25º Jornada", "26º Jornada", "27º Jornada", "28º Jornada", "29º Jornada", "30º Jornada", "31º Jornada", "32º Jornada", "33º Jornada", "34º Jornada", "35º Jornada", "36º Jornada", "37º Jornada", "38º Jornada", "39º Jornada", "40º Jornada", "41º Jornada", "42º Jornada", "43º Jornada", "44º Jornada", "45º Jornada", "46º Jornada", "47º Jornada", "48º Jornada", "49º Jornada", "50º Jornada" }));
        comboJornada.addActionListener(this::comboJornadaActionPerformed);

        javax.swing.GroupLayout panelTopoLayout = new javax.swing.GroupLayout(panelTopo);
        panelTopo.setLayout(panelTopoLayout);
        panelTopoLayout.setHorizontalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTopoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCadastro_Equipa_Técnica)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 145, Short.MAX_VALUE)
                .addComponent(comboJornada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelTopoLayout.setVerticalGroup(
            panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTopoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelTopoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboEpoca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCadastro_Equipa_Técnica)
                    .addComponent(comboJornada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout panelCentralLayout = new javax.swing.GroupLayout(panelCentral);
        panelCentral.setLayout(panelCentralLayout);
        panelCentralLayout.setHorizontalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelCentralLayout.createSequentialGroup()
                        .addComponent(panelFoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(53, 53, 53)
                        .addComponent(panelBody, javax.swing.GroupLayout.DEFAULT_SIZE, 454, Short.MAX_VALUE))
                    .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        panelCentralLayout.setVerticalGroup(
            panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCentralLayout.createSequentialGroup()
                .addComponent(panelTopo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelCentralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelBody, javax.swing.GroupLayout.DEFAULT_SIZE, 723, Short.MAX_VALUE)
                    .addComponent(panelFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 723, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 259, Short.MAX_VALUE))
        );

        sp.setViewportView(panelCentral);

        add(sp, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void comboEpocaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboEpocaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboEpocaActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:

        // Verificar os campos se estão vazios Cad_Jogadores:

        Cad_equipa_tecnica_Bean cjb = new Cad_equipa_tecnica_Bean();
        Cad_equipa_tecnica_Dao cdao = new Cad_equipa_tecnica_Dao();
        TelaPrincipal frame = null;
        frame = new TelaPrincipal();

        /*if (lblFoto.getIcon() == iconePadrao) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione a foto do membro!");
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

            // JOptionPane.showMessageDialog(null, "Preencha o campo Jornadas! ");

            Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Preencha o campo Jornadas! ");
            nt.showNotification();

            comboJornada.requestFocus();
            return;
        }

        if (txtBilhete.getText().trim().isEmpty()) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione o Bilhete!");

            nt.showNotification();
            return;
        }
        
        if (txtContrato.getText().trim().isEmpty()) {

            Notification nt = new Notification(frame, Notification.Type.INFO,
                Notification.Location.CENTER,
                "Selecione o Contrato!");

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

            comboFunção.requestFocus();}

        else {
            // Salvar PDF na Tabela Cad_Equipa_Técnica

            // Salvar Bilhete:

            byte[] bilheteBytes = null;

            try {
                FileInputStream fis = new FileInputStream(arquivoBilhete);
                bilheteBytes = fis.readAllBytes();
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
            cjb.setProvíncia((String) comboProvíncia.getSelectedItem());
            cjb.setContacto(jContacto.getValue().toString());
            cjb.setEscalão((String) comboEscalão.getSelectedItem());
            cjb.setFunção((String) comboFunção.getSelectedItem());
            // cjb.setAmarelo((int) spinnerAmarelo.getValue());
            // cjb.setVermelho((int) spinnerVermelho.getValue());
            cjb.setEpoca((String) comboEpoca.getSelectedItem());
            cjb.setJornadas((String) comboJornada.getSelectedItem());
            cjb.setBi(bilheteBytes);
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
                    System.getLogger(Teste_Cadastro_Equipa_Tecnica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }

                cjb.setFoto(buffer1.toByteArray());

            }
            
            try {
                //Enviar dados em Cad_Equipa Técnica:
                cdao.Salvar(cjb);
            } catch (SQLException ex) {
                System.getLogger(Teste_Cadastro_Equipa_Tecnica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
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

                    JOptionPane.showMessageDialog(this, "Formato não suportado! Apenas JPG.");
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

    private void btnAnexarPDFMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAnexarPDFMouseExited
        // TODO add your handling code here:
       /* lblAnexarPDBilhete.setOpaque(false);
        lblAnexarPDBilhete.setForeground(Color.BLACK);*/
    }//GEN-LAST:event_btnAnexarPDFMouseExited

    private void btnAnexarPDFMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAnexarPDFMouseEntered
        // TODO add your handling code here:
      /*  lblAnexarPDBilhete.setOpaque(true);
        lblAnexarPDBilhete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblAnexarPDBilhete.setForeground(new Color(0,120,215));*/
    }//GEN-LAST:event_btnAnexarPDFMouseEntered

    private void btnAnexarPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnexarPDFActionPerformed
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

            } catch (Exception ex) {

                //JOptionPane.showMessageDialog(null, "Voce não selecionou nenhum arquivo." + ex);
                Notification nt = new Notification(frame, Notification.Type.INFO, Notification.Location.CENTER, "Voce não selecionou nenhum arquivo!" +ex);
                nt.showNotification();

            }
        }

        txtBilhete.setPreferredSize(new Dimension(64, 44));
        txtBilhete.setMinimumSize(new Dimension(64, 44));
        txtBilhete.setMaximumSize(new Dimension(64, 44));
    }//GEN-LAST:event_btnAnexarPDFActionPerformed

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

    private void comboJornadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboJornadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboJornadaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnexarPDF;
    private javax.swing.JButton btnAnexarPDFContrato;
    private buttonGradient.ButtonGradient btnCancelar;
    private buttonGradient.ButtonGradient btnConfirmar;
    private buttonGradient.ButtonGradient btnSelecionarImagem;
    private combo_suggestion.ComboBoxSuggestion comboEpoca;
    private combo_suggestion.ComboBoxSuggestion comboEscalão;
    private combo_suggestion.ComboBoxSuggestion comboFunção;
    private combo_suggestion.ComboBoxSuggestion comboJornada;
    private combo_suggestion.ComboBoxSuggestion comboProvíncia;
    private textfield.CampoFormatado jContacto;
    private textfield.CampoFormatado jData_de_Nasc;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel lblCadastro_Equipa_Técnica;
    private javax.swing.JLabel lblFoto;
    private JPanelRounder.PanelRound panelBody;
    private javax.swing.JPanel panelCentral;
    private javax.swing.JPanel panelDisciplinar;
    private javax.swing.JPanel panelDocumento;
    private javax.swing.JPanel panelFooter;
    private JPanelRounder.PanelRound panelFoto;
    private javax.swing.JPanel panelIdentificação;
    private javax.swing.JPanel panelLocalização_e_Função;
    private JPanelRounder.PanelRound panelRound2;
    private javax.swing.JPanel panelSelecionarFoto;
    private javax.swing.JPanel panelTopo;
    private javax.swing.JScrollPane sp;
    private javax.swing.JSpinner spinnerAmarelo;
    private javax.swing.JSpinner spinnerVermelho;
    private textfield.CampoTexto txtApelido;
    private textfield.CampoTexto txtBilhete;
    private textfield.CampoTexto txtContrato;
    private textfield.CampoTexto txtMorada;
    private textfield.CampoTexto txtNomeCompleto;
    // End of variables declaration//GEN-END:variables
}
