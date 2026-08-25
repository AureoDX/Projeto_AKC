package autenticador;

import JPanelRounder.PanelRound;
import Notification.Notification;
import com.formdev.flatlaf.FlatLightLaf;
import conexaoBD.ConnectionFactory;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.mail.Session;
import javax.mail.Message;
import javax.mail.Transport;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.InternetAddress;
import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.Font;
import java.awt.Image;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Properties;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import net.miginfocom.swing.MigLayout;
import visao.TelaPrincipal;


public class Tela_Auth extends javax.swing.JFrame {

    private String pinDigitado = "";
    private boolean validando = false;
    private String codigoGerado = null;
    private boolean modoCodigo = false;
    private JLabel lblSpinner = new JLabel();
    private boolean sistemaBloqueado = false;
    private AuthState state = AuthState.NORMAL;
    private int tentativas = 0;
    private Timer contadorTimer;
    private long segundosRestantes;


    public Tela_Auth() {
        
    setUndecorated(true); // 🔥 remove tudo (barra, X, maximizar)
    initComponents();
    setIconImage(new ImageIcon(getClass().getResource("/imagens/02 AKÁCIAS SC (2).png")).getImage());
    montarUI();
    setLocationRelativeTo(null); // centraliza
       
    setBackground(new Color(0, 0, 0, 0));

        txtPass.setEditable(false);
        txtPass.setHorizontalAlignment(JTextField.CENTER);

        lblRedefinir.setVisible(false);

        //configurarBotoes();

        lblRedefinir.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {

            if (state == AuthState.LOCKED) {
            JOptionPane.showMessageDialog(null,
                "Sistema bloqueado, aguarde...");
            return;
            }   

            //enviarCodigoEmail();
            enviarEmailRobusto(pinDigitado, codigoGerado);
        }
        });
        
        
        setSize(600, 400); // define tamanho fixo (ou pack())
        setLocationRelativeTo(null);
        
        

        panelAuth.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent evt) {
                xMouse = evt.getX();
                yMouse = evt.getY();
            }
        });

        panelAuth.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent evt) {
                setLocation(
                    evt.getXOnScreen() - xMouse,
                    evt.getYOnScreen() - yMouse
                );
            }
        });
        
        
    }
    private int xMouse, yMouse;
     // 🎨 UI PRINCIPAL
    private void montarUI() {

    panelAuth.removeAll();

    panelAuth.setLayout(new MigLayout(
        "insets 20, fill",
        "[grow, fill]70[300!]",
        "[top]"
    ));

    panelAuth.setOpaque(false);
    panelAuth.setBackground(new Color(245, 247, 250));
    panelAuth.setGradientColor(new Color(245, 247, 250));


    // =========================
    // 🔵 ESQUERDA
    // =========================
    JPanel panelEsquerda = new JPanel(new MigLayout(
        "wrap 1, align center top, gap 10, insets 0"
    ));
    panelEsquerda.setOpaque(false);

    JLabel lblLogo = new JLabel();
    ImageIcon icon = new ImageIcon(getClass().getResource("/imagens/02 AKÁCIAS SC (2).png"));
    Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
    lblLogo.setIcon(new ImageIcon(img));

    txtPass.setEditable(false);
    txtPass.setHorizontalAlignment(JTextField.CENTER);
    txtPass.setPreferredSize(new Dimension(220, 45));
    txtPass.setFont(new Font("Poppins", Font.BOLD, 20));
    txtPass.setBackground(new Color(35, 35, 50));
    txtPass.setForeground(Color.WHITE);

    lblRedefinir.setVisible(false);
    lblRedefinir.setCursor(new Cursor(Cursor.HAND_CURSOR));
    lblRedefinir.setForeground(new Color(0,120,215));

    // Spinner
    lblSpinner.setVisible(false);
    ImageIcon iconSpin = new ImageIcon(getClass().getResource("/icon/spinner.gif"));
    Image imgSpin = iconSpin.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
    lblSpinner.setIcon(new ImageIcon(imgSpin));

    panelEsquerda.add(lblLogo);
    panelEsquerda.add(txtPass);
    panelEsquerda.add(lblRedefinir);
    panelEsquerda.add(lblSpinner);

    // =========================
    // 🔢 TECLADO (AGORA CORRETO)
    // =========================
    JPanel panelPIN = new JPanel(new MigLayout(
        "wrap 3, gap 12",
        "[70!][70!][70!]",
        "[70!][70!][70!][70!]"
    ));
    panelPIN.setOpaque(false);

    String[] teclas = {
        "1","2","3",
        "4","5","6",
        "7","8","9",
        "X","0","⌫"
    };

    for (String t : teclas) {

        JButton btn = new JButton(t);

        btn.setFont(new Font("Poppins", Font.BOLD, 18));
        btn.setBackground(new Color(35, 35, 50));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // 🔥 EVENTO AQUI (ESSENCIAL)
        if (t.matches("\\d")) {

        btn.addActionListener(e -> adicionarNumero(t));

        } else if (t.equals("X")) {

            // 🔥 LIMPA TUDO
            btn.addActionListener(e -> {
                limparPin();
            });

        } else {

            // ⌫ apaga um
            btn.addActionListener(e -> apagar());
        }

        panelPIN.add(btn, "grow");
    }

    // =========================
    // ADD
    // =========================
    panelEsquerda.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));
    panelPIN.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));
    
    panelAuth.add(panelEsquerda, "aligny top, gap 30");
    panelAuth.add(panelPIN, "aligny top");

    panelAuth.revalidate();
    panelAuth.repaint();
}


    // 🔢 BOTÕES (panelDigitos)
    private void configurarBotoes() {

        for (Component c : panelDigitos.getComponents()) {

            if (c instanceof JButton) {

                JButton btn = (JButton) c;
                String texto = btn.getText();

                if (texto.matches("\\d")) {
                    btn.addActionListener(e -> adicionarNumero(texto));
                }

                if (texto.equals("X") || texto.equals("⌫")) {
                    btn.addActionListener(e -> apagar());
                }
                
                if (texto.equals("X")) {
                    txtPass.setText("");
                }
            }
        }
    }

    // 🔢 DIGITAR
    private void adicionarNumero(String numero) {
        
        if (state == AuthState.LOCKED) return;

        if (validando) return;
        if (pinDigitado.length() >= 4) return;

        pinDigitado += numero;
        atualizarDisplay();

        if (pinDigitado.length() == 4) {

            if (modoCodigo) {
                validarCodigo();
            } else {
                validarPin();
            }
        }
    }

    // 🔙 APAGAR
    private void apagar() {

        if (validando) return;

        if (!pinDigitado.isEmpty()) {
            pinDigitado = pinDigitado.substring(0, pinDigitado.length() - 1);
            atualizarDisplay();
        }
    }

    // 👁️ DISPLAY
    private void atualizarDisplay() {
        txtPass.setText("●".repeat(pinDigitado.length()));
    }

    // 🧹 LIMPAR
    private void limparPin() {
        pinDigitado = "";
        atualizarDisplay();
    }  
    
    private JFrame getFrame() {
    return (JFrame) SwingUtilities.getWindowAncestor(this);
    
}
    
    private enum AuthState {
    NORMAL,        // pode digitar PIN
    VALIDATING,    // a verificar no banco
    WARNING,       // 3ª tentativa
    LOCKED         // bloqueado com contador
}
    private enum EstadoAuth {
    NORMAL,
    ERRO,
    REDEFINIR,
    BLOQUEADO
}
    
   private void iniciarBloqueio() {

    sistemaBloqueado = true;

    bloquearSomenteDuranteContador();

    iniciarContador(300);

    JOptionPane.showMessageDialog(this,
        "Sistema bloqueado por 5 minutos!");
}
    
    private void bloquearSomenteDuranteContador() {

    // 🔢 teclado PIN
    for (Component c : panelDigitos.getComponents()) {
        if (c instanceof JButton) {
            c.setEnabled(false);
        }
    }

    // 🔑 redefinir
    lblRedefinir.setEnabled(false);
    lblRedefinir.setCursor(null);

    // 🔒 campo PIN
    txtPass.setEnabled(false);
}
    
    private void desbloquearTudo() {

    for (Component c : panelDigitos.getComponents()) {
        if (c instanceof JButton) {
            c.setEnabled(true);
        }
    }

    txtPass.setEnabled(true);

    lblRedefinir.setEnabled(true);
    lblRedefinir.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // 🔐 VALIDAR PIN (BANCO)

    private void validarPin() {

    if (validando || sistemaBloqueado) return;

    validando = true;
    txtPass.setEnabled(false);

    SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {

        @Override
        protected Void doInBackground() {


            System.out.println("PIN digitado: " + pinDigitado);

            try (Connection conn = ConnectionFactory.getConnection()) {

                PreparedStatement stmt = conn.prepareStatement(
                    "SELECT pin FROM tbl_autenticador WHERE id = 1"
                );

                ResultSet rs = stmt.executeQuery();

                if (!rs.next()) {
                    System.out.println("❌ Nenhum registo encontrado no banco!");
                    return null;
                }

                String pinBD = rs.getString("pin");

                System.out.println("PIN BD: " + pinBD);

                // ✔ PIN CORRETO
                if (pinDigitado.equals(pinBD)) {

                    tentativas = 0;

                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(null, "Bem-vindo!");
                        new TelaPrincipal().setVisible(true);
                        dispose();
                    });

                    return null;
                }

                // ❌ PIN ERRADO
                tentativas++;

                System.out.println("Tentativas: " + tentativas);

                SwingUtilities.invokeLater(() -> {

                    JOptionPane.showMessageDialog(null,
                        "PIN incorreto! Tentativa " + tentativas
                    );

                    if (tentativas == 3) {
                        lblRedefinir.setVisible(true);
                    }

                    if (tentativas >= 4) {
                        tentativas = 0;
                        iniciarBloqueio();
                    }

                    limparPin();
                });

            } catch (Exception e) {
                e.printStackTrace(); // 🔥 agora vais ver o erro real
            }

            return null;
        }

        @Override
        protected void done() {
            validando = false;

            if (!sistemaBloqueado) {
                txtPass.setEnabled(true);
            }
        }
    };

    worker.execute();
}
   private void animarErro() {

    int originalX = txtPass.getLocation().x;

    new Thread(() -> {
        try {
            for (int i = 0; i < 6; i++) {
                int dx = (i % 2 == 0) ? 10 : -10;

                SwingUtilities.invokeLater(() ->
                    txtPass.setLocation(originalX + dx, txtPass.getY())
                );

                Thread.sleep(40);
            }

            SwingUtilities.invokeLater(() ->
                txtPass.setLocation(originalX, txtPass.getY())
            );

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }).start();
}
   
  private void iniciarContador(long segundosIniciais) {

    sistemaBloqueado = true;
    bloquearSomenteDuranteContador();

    final long[] segundos = {segundosIniciais};

    Timer timer = new Timer(1000, null);

    timer.addActionListener(e -> {

        if (segundos[0] <= 0) {

            timer.stop();

            // 🔥 CORREÇÃO PRINCIPAL
            sistemaBloqueado = false;

            desbloquearTudo();

            lblRedefinir.setText("Redefinir PIN");
            lblRedefinir.setEnabled(true);

            return;
        }

        long min = segundos[0] / 60;
        long sec = segundos[0] % 60;

        lblRedefinir.setText("Tente em: " + min + "m " + sec + "s");

        segundos[0]--;
    });

    timer.start();
}
  
 private void enviarEmailRobusto(String destinatario, String codigo) {

    final String remetente = "guethcapl@gmail.com";
    final String senhaAPP = "hxidtitbgpqhirjz";
    
     if (sistemaBloqueado) {
        JOptionPane.showMessageDialog(this,
        "Aguarde terminar o bloqueio!");
        return;
        }
    
    codigo = String.valueOf((int)(Math.random() * 9000) + 1000);

    try {
        Connection conn = ConnectionFactory.getConnection();

        // salvar código + expiração
        PreparedStatement stmt = conn.prepareStatement(
        "UPDATE tbl_autenticador SET codigo_recuperacao = ?, codigo_expira_em = ? WHERE id = ?"
        );

        stmt.setString(1, codigo);
        stmt.setString(2, java.time.LocalDateTime.now().plusMinutes(2).toString());
        stmt.setInt(3, 1);

        stmt.executeUpdate();
    
        Properties props = new Properties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        Session session = Session.getInstance(props,
        new javax.mail.Authenticator() {
        @Override
        protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(remetente, senhaAPP);
        }
        }
        );

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(remetente));
        message.setRecipients(Message.RecipientType.TO,
        InternetAddress.parse("guethcapl@gmail.com"));

        message.setSubject("Código de Recuperação");
        message.setText("Seu código é: " + codigo + "\nExpira em 2 minutos.");

        Transport.send(message);
        
        JOptionPane.showMessageDialog(null, "Código enviado!");
        
        modoCodigo = true;
        limparPin();

        conn.close();
    } catch (Exception e) {
        e.printStackTrace();

        JOptionPane.showMessageDialog(null,
            "Erro ao enviar email!");
    }
}

    // 📩 ENVIAR CÓDIGO (GMAIL)
   /* private void enviarCodigoEmail() {
        
    Window window = SwingUtilities.getWindowAncestor(this);
    final String remetente = "aureoDS41@gmail.com";
    final String senhaAPP = "knvauhiuldmrwtix";
    
       if (sistemaBloqueado) {
        JOptionPane.showMessageDialog(this,
        "Aguarde terminar o bloqueio!");
        return;
        }
    
    String codigo = String.valueOf((int)(Math.random() * 9000) + 1000);

    try {
        Connection conn = ConnectionFactory.getConnection();

        // salvar código + expiração
        PreparedStatement stmt = conn.prepareStatement(
        "UPDATE tbl_autenticador SET codigo_recuperacao = ?, codigo_expira_em = ? WHERE id = ?"
        );

        stmt.setString(1, codigo);
        stmt.setString(2, java.time.LocalDateTime.now().plusMinutes(2).toString());
        stmt.setInt(3, 1);

        stmt.executeUpdate();

        // 📧 enviar email
        Properties props = new Properties();
        
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.starttls.required", "true");

        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");

        Session session = Session.getInstance(props,
        new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(remetente, senhaAPP);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(remetente));
        message.setRecipients(
            Message.RecipientType.TO,
            InternetAddress.parse("aureoDS41@gmail.com")
        );

        message.setSubject("Código de Redefinição");
        message.setText("Seu código é: " + codigo + " (expira em 2 minutos)");

        Transport.send(message);
    
        JOptionPane.showMessageDialog(this, "Código enviado!");
        
        modoCodigo = true;
        limparPin();

        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}*/

    // 🔑 VALIDAR CÓDIGO
   private void validarCodigo() {

    validando = true;

    Connection conn = null;

    try {
        conn = ConnectionFactory.getConnection();

        PreparedStatement stmt = conn.prepareStatement(
            "SELECT codigo_recuperacao, codigo_expira_em FROM tbl_autenticador WHERE id = ?"
        );
        
        stmt.setInt(1, 1); // 👈 OBRIGATÓRIO
        ResultSet rs = stmt.executeQuery();

        if (!rs.next()) {
            JOptionPane.showMessageDialog(this, "Nenhum código encontrado!");
                    
            modoCodigo = false;
            return;
        }

        String codigoBD = rs.getString("codigo_recuperacao");
        Timestamp expira = new Timestamp(System.currentTimeMillis() + 2 * 60 * 1000);

        // ⏱ expiração
        if (expira == null ||
            expira.before(new Timestamp(System.currentTimeMillis()))) {

           JOptionPane.showMessageDialog(this, "Código expirado!");
                      
            modoCodigo = false;
            limparPin();
            return;
        }

        // ✔ comparação segura
        if (codigoBD != null && pinDigitado.equals(codigoBD)) {

            JOptionPane.showMessageDialog(this, "Código válido!");
            redefinirPin();
            

        } else {

            JOptionPane.showMessageDialog(this, "Aguarde o Desbloqueio!");
                
            
            limparPin();
        }

    } catch (Exception e) {
        e.printStackTrace();
    } finally {

        validando = false;

        try {
            if (conn != null) conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
   private String pedirNovoPin() {

    JTextField campo = new JTextField();

    // 🔒 filtro: só números e max 4 dígitos
    ((AbstractDocument) campo.getDocument()).setDocumentFilter(new DocumentFilter() {
        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {

            if (text.matches("\\d*") &&
                fb.getDocument().getLength() + text.length() <= 4) {

                super.replace(fb, offset, length, text, attrs);
            }
        }
    });

    while (true) {

        int opcao = JOptionPane.showConfirmDialog(
            this,
            campo,
            "Novo PIN (4 dígitos)",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (opcao != JOptionPane.OK_OPTION) {
            return null; // cancelou
        }

        String novoPin = campo.getText();

        // validação final (segurança)
        if (novoPin.matches("\\d{4}")) {
            return novoPin;
        }

        JOptionPane.showMessageDialog(this,
            "Digite exatamente 4 números!");

        campo.setText(""); // limpa e tenta novamente
    }
}

   
   
    // 🔄 REDEFINIR PIN (BANCO)
    private void redefinirPin() {

    String novoPin = pedirNovoPin();
    if (novoPin == null) return;

    System.out.println("➡ Novo PIN recebido: " + novoPin);

    SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {

        @Override
        protected Void doInBackground() {

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE tbl_autenticador SET pin = ?, " +
                    "codigo_recuperacao = NULL, codigo_expira_em = NULL WHERE id = 1"
                 )) {

                stmt.setString(1, novoPin);

                int linhas = stmt.executeUpdate();

                System.out.println("➡ Linhas afetadas: " + linhas);

                if (linhas == 0) {
                    throw new RuntimeException("Nenhum registo atualizado!");
                }

            } catch (Exception e) {
                e.printStackTrace();

                SwingUtilities.invokeLater(() ->
                    JOptionPane.showMessageDialog(null,
                        "Erro ao atualizar PIN: " + e.getMessage())
                );
            }

            return null;
        }

        @Override
        protected void done() {

            System.out.println("✔ redefinirPin concluído");

            SwingUtilities.invokeLater(() -> {

                tentativas = 0;
                sistemaBloqueado = false;
                modoCodigo = false;

                desbloquearTudo();
                limparPin();

                txtPass.setText(novoPin);

                JOptionPane.showMessageDialog(null,
                    "PIN atualizado com sucesso!");

                // validação após UI estabilizar
                //new javax.swing.Timer(200, e -> validarPin()).start();
                txtPass.setText("");
            });
        }
    };

    worker.execute();
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelAuth = new JPanelRounder.PanelRound();
        jLabel1 = new javax.swing.JLabel();
        panelPIN = new javax.swing.JPanel();
        panelDigitos = new javax.swing.JPanel();
        cmd10 = new com.raven.swing.Button();
        cmd11 = new com.raven.swing.Button();
        cmd12 = new com.raven.swing.Button();
        cmd13 = new com.raven.swing.Button();
        cmd14 = new com.raven.swing.Button();
        cmd15 = new com.raven.swing.Button();
        cmd16 = new com.raven.swing.Button();
        cmd17 = new com.raven.swing.Button();
        cmd18 = new com.raven.swing.Button();
        cmd19 = new com.raven.swing.Button();
        cmdCancel1 = new com.raven.swing.Button();
        cmd20 = new com.raven.swing.Button();
        jLabel2 = new javax.swing.JLabel();
        lblInserirPin = new javax.swing.JLabel();
        lblRedefinir = new javax.swing.JLabel();
        txtPass = new textfield.Password();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Logo_AKC_fundo.png"))); // NOI18N

        panelPIN.setOpaque(false);

        panelDigitos.setOpaque(false);

        cmd10.setForeground(new java.awt.Color(102, 102, 102));
        cmd10.setText("7");
        cmd10.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd10.addActionListener(this::cmd10ActionPerformed);

        cmd11.setForeground(new java.awt.Color(102, 102, 102));
        cmd11.setText("8");
        cmd11.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd11.addActionListener(this::cmd11ActionPerformed);

        cmd12.setForeground(new java.awt.Color(102, 102, 102));
        cmd12.setText("9");
        cmd12.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd12.addActionListener(this::cmd12ActionPerformed);

        cmd13.setForeground(new java.awt.Color(102, 102, 102));
        cmd13.setText("4");
        cmd13.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd13.addActionListener(this::cmd13ActionPerformed);

        cmd14.setForeground(new java.awt.Color(102, 102, 102));
        cmd14.setText("5");
        cmd14.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd14.addActionListener(this::cmd14ActionPerformed);

        cmd15.setForeground(new java.awt.Color(102, 102, 102));
        cmd15.setText("6");
        cmd15.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd15.addActionListener(this::cmd15ActionPerformed);

        cmd16.setForeground(new java.awt.Color(102, 102, 102));
        cmd16.setText("3");
        cmd16.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd16.addActionListener(this::cmd16ActionPerformed);

        cmd17.setForeground(new java.awt.Color(102, 102, 102));
        cmd17.setText("2");
        cmd17.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd17.addActionListener(this::cmd17ActionPerformed);

        cmd18.setForeground(new java.awt.Color(102, 102, 102));
        cmd18.setText("1");
        cmd18.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd18.addActionListener(this::cmd18ActionPerformed);

        cmd19.setForeground(new java.awt.Color(102, 102, 102));
        cmd19.setText("0");
        cmd19.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd19.addActionListener(this::cmd19ActionPerformed);

        cmdCancel1.setForeground(new java.awt.Color(102, 102, 102));
        cmdCancel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/delete.png"))); // NOI18N
        cmdCancel1.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmdCancel1.addActionListener(this::cmdCancel1ActionPerformed);

        cmd20.setForeground(new java.awt.Color(102, 102, 102));
        cmd20.setText("#");
        cmd20.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        cmd20.addActionListener(this::cmd20ActionPerformed);

        javax.swing.GroupLayout panelDigitosLayout = new javax.swing.GroupLayout(panelDigitos);
        panelDigitos.setLayout(panelDigitosLayout);
        panelDigitosLayout.setHorizontalGroup(
            panelDigitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDigitosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDigitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDigitosLayout.createSequentialGroup()
                        .addComponent(cmd10, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmd11, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmd12, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDigitosLayout.createSequentialGroup()
                        .addComponent(cmd13, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmd14, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmd15, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDigitosLayout.createSequentialGroup()
                        .addComponent(cmd18, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmd17, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmd16, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDigitosLayout.createSequentialGroup()
                        .addComponent(cmd19, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmd20, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmdCancel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelDigitosLayout.setVerticalGroup(
            panelDigitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDigitosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDigitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmd10, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmd11, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmd12, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelDigitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmd13, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmd14, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmd15, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelDigitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmd18, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmd17, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmd16, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelDigitosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmd19, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmd20, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmdCancel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jLabel2.setFont(new java.awt.Font("sansserif", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(120, 120, 120));
        jLabel2.setText("Authentication");

        lblInserirPin.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        lblInserirPin.setForeground(new java.awt.Color(120, 120, 120));
        lblInserirPin.setText("Inseri o PIN");

        lblRedefinir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRedefinir.setText("Redefinir Senha");

        javax.swing.GroupLayout panelPINLayout = new javax.swing.GroupLayout(panelPIN);
        panelPIN.setLayout(panelPINLayout);
        panelPINLayout.setHorizontalGroup(
            panelPINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPINLayout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(panelPINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lblRedefinir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblInserirPin, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPass, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 113, Short.MAX_VALUE)
                .addComponent(panelDigitos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelPINLayout.setVerticalGroup(
            panelPINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPINLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPINLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblInserirPin)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPass, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblRedefinir, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelPINLayout.createSequentialGroup()
                        .addComponent(panelDigitos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );

        javax.swing.GroupLayout panelAuthLayout = new javax.swing.GroupLayout(panelAuth);
        panelAuth.setLayout(panelAuthLayout);
        panelAuthLayout.setHorizontalGroup(
            panelAuthLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAuthLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelPIN, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(panelAuthLayout.createSequentialGroup()
                .addGap(216, 216, 216)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelAuthLayout.setVerticalGroup(
            panelAuthLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAuthLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(panelPIN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        getContentPane().add(panelAuth, java.awt.BorderLayout.CENTER);

        setSize(new java.awt.Dimension(735, 537));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cmd10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd10ActionPerformed
        setText("7");
    }//GEN-LAST:event_cmd10ActionPerformed

    private void cmd11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd11ActionPerformed
        setText("8");
    }//GEN-LAST:event_cmd11ActionPerformed

    private void cmd12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd12ActionPerformed
        setText("9");
    }//GEN-LAST:event_cmd12ActionPerformed

    private void cmd13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd13ActionPerformed
        setText("4");
    }//GEN-LAST:event_cmd13ActionPerformed

    private void cmd14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd14ActionPerformed
        setText("5");
    }//GEN-LAST:event_cmd14ActionPerformed

    private void cmd15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd15ActionPerformed
        setText("6");
    }//GEN-LAST:event_cmd15ActionPerformed

    private void cmd16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd16ActionPerformed
        setText("3");
    }//GEN-LAST:event_cmd16ActionPerformed

    private void cmd17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd17ActionPerformed
        setText("2");
    }//GEN-LAST:event_cmd17ActionPerformed

    private void cmd18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd18ActionPerformed
        setText("1");
    }//GEN-LAST:event_cmd18ActionPerformed

    private void cmd19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd19ActionPerformed
        setText("0");
    }//GEN-LAST:event_cmd19ActionPerformed

    private void cmdCancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdCancel1ActionPerformed
        String pass = String.valueOf(txtPass.getPassword());
        if (pass.length() > 0) {
            txtPass.setText(pass.substring(0, pass.length() - 1));
        }
    }//GEN-LAST:event_cmdCancel1ActionPerformed

    private void cmd20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmd20ActionPerformed
        setText("#");
    }//GEN-LAST:event_cmd20ActionPerformed

     private void setText(String text) {
        String pass = String.valueOf(txtPass.getPassword());
        
        if (pass.length() == 4) {
            txtPass.setText(pass + text);
        }
    }
    public static void main(String args[]) {
              // 🔥 APLICA TEMA
        try {
            //FlatDarkLaf.setup();
            FlatLightLaf.setup();

            // 🎨 CUSTOMIZAÇÃO GLOBAL (UIManager)
            UIManager.put("Component.arc", 15);
            UIManager.put("Button.arc", 20);
            UIManager.put("TextComponent.arc", 15);
            UIManager.put("ProgressBar.arc", 15);

            UIManager.put("Button.font", new java.awt.Font("Poppins", java.awt.Font.BOLD, 14));
            UIManager.put("Label.font", new java.awt.Font("Poppins", java.awt.Font.BOLD, 13));
            UIManager.put("Label.foreground", new Color(75, 85, 99));
            UIManager.put("TextField.font", new java.awt.Font("Poppins", java.awt.Font.PLAIN, 13));
            UIManager.put("ComboBox.font", new java.awt.Font("Poppins", java.awt.Font.PLAIN, 13));
            
            UIManager.put("Component.focusWidth", 2);
            UIManager.put("Component.innerFocusWidth", 1);
            UIManager.put("Button.borderWidth", 1);
            UIManager.put("TextComponent.borderWidth", 1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🔥 INICIAR INTERFACE (sempre com SwingUtilities)
        SwingUtilities.invokeLater(() -> {
            new Tela_Auth().setVisible(true);
        });
        //java.awt.EventQueue.invokeLater(() -> new Tela_Auth().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.raven.swing.Button cmd10;
    private com.raven.swing.Button cmd11;
    private com.raven.swing.Button cmd12;
    private com.raven.swing.Button cmd13;
    private com.raven.swing.Button cmd14;
    private com.raven.swing.Button cmd15;
    private com.raven.swing.Button cmd16;
    private com.raven.swing.Button cmd17;
    private com.raven.swing.Button cmd18;
    private com.raven.swing.Button cmd19;
    private com.raven.swing.Button cmd20;
    private com.raven.swing.Button cmdCancel1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblInserirPin;
    private javax.swing.JLabel lblRedefinir;
    private JPanelRounder.PanelRound panelAuth;
    private javax.swing.JPanel panelDigitos;
    private javax.swing.JPanel panelPIN;
    private textfield.Password txtPass;
    // End of variables declaration//GEN-END:variables
}
