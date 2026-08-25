package visao;

import JPanelRounder.PanelRound;
import JPanelRounder.PanelRoundMenu;
import com.raven.component.MenuAKC;
import com.raven.event.EventShowPopupMenu;
import com.raven.swing.MenuItem;
import com.raven.swing.PopupMenu;
import janelas.*;
import java.awt.Component;
import java.sql.SQLException;
import java.text.ParseException;
import net.miginfocom.swing.MigLayout;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.raven.component.LogoMenu;
import conexaoBD.ConnectionFactory;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.ToolTipManager;
import javax.swing.UIManager;

public class TelaPrincipal extends javax.swing.JFrame {

    private MigLayout layout;
    private MenuAKC menu;
    private MainForm main;
    private Animator animator;
    private int xMouse, yMouse;
    private JPanel wrapper;
    private JPanel topBarWrapper;
   
    
    public TelaPrincipal() {
        initComponents();     
        setUndecorated(true);
        
        setBackground(new Color(255, 255, 255, 1));
        setLocationRelativeTo(null);
        init();           
        
        bg.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent evt) {
                xMouse = evt.getX();
                yMouse = evt.getY();
            }
        });

        bg.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent evt) {
                setLocation(
                    evt.getXOnScreen() - xMouse,
                    evt.getYOnScreen() - yMouse
                );
            }
        });       
       
    }
    
    
private FlatSVGIcon redimensionarSVG(String path, int largura, int altura) {

    URL url = getClass().getResource(path);

    if (url == null) {
        System.out.println("SVG não encontrado: " + path);
        return null;
    }

    FlatSVGIcon icon = new FlatSVGIcon(url);

    return icon.derive(largura, altura);
}
    
 
private void criarTopoBotoes() {

    topBarWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 6));
    topBarWrapper.setOpaque(false);

    JButton btnClose = new JButton();
    JButton btnMax = new JButton();
    JButton btnMin = new JButton();

    // Ícones
    btnMin.setIcon(redimensionarSVG("/icon/btn_minimize_gray.svg", 18, 18));
     btnMax.setIcon(redimensionarSVG("/icon/btn_maximize.svg", 18, 18));
     btnClose.setIcon(redimensionarSVG("/icon/btn_close.svg", 18, 18));

    JButton[] botoes = {btnMin, btnMax, btnClose};

    for (JButton b : botoes) {

        // ==============================
        // Configuração básica do JButton
        // ==============================

        b.setFocusPainted(false);
        b.setBorderPainted(false);

        b.setMargin(new Insets(0, 0, 0, 0));

        b.setPreferredSize(new Dimension(36, 26));

        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // ==============================
        // FlatLaf
        // ==============================

        b.putClientProperty(
            "JButton.buttonType",
            "borderless"
        );

        // Mantém o botão sem fundo retangular
        // e permite o hover arredondado.
        b.putClientProperty(
            "FlatLaf.style",
            "arc: 999; borderWidth: 0; " +
            "background: null; " +
            "pressedBackground: null; " +
            "focusColor: null"
        );
    }

    // ==========================================
    // HOVER - MINIMIZAR
    // ==========================================

    btnMin.putClientProperty(
        "FlatLaf.style",
        "arc: 999; " +
        "borderWidth: 0; " +
        "background: null; " +
        "hoverBackground: #E0E0E0; " +
        "pressedBackground: #D0D0D0; " +
        "focusColor: null"
    );

    // ==========================================
    // HOVER - MAXIMIZAR
    // ==========================================

    btnMax.putClientProperty(
        "FlatLaf.style",
        "arc: 999; " +
        "borderWidth: 0; " +
        "background: null; " +
        "hoverBackground: #E0E0E0; " +
        "pressedBackground: #D0D0D0; " +
        "focusColor: null"
    );

    // ==========================================
    // HOVER - FECHAR
    // ==========================================

    btnClose.putClientProperty(
    "JButton.buttonType",
    "borderless"
    );

    btnClose.putClientProperty(
        "FlatLaf.style",
        "arc: 999; " +
        "borderWidth: 0; " +
        "background: null; " +
        "hoverBackground: #E53935; " +
        "pressedBackground: #C62828; " +
        "focusColor: null"
    );
    
    btnClose.addMouseListener(new MouseAdapter() {

    @Override
    public void mouseEntered(MouseEvent e) {

        btnClose.putClientProperty(
            "FlatLaf.style",
            "arc: 999; " +
            "borderWidth: 0; " +
            "background: #E53935; " +
            "hoverBackground: #E53935; " +
            "pressedBackground: #C62828; " +
            "focusColor: null"
        );

        btnClose.repaint();
    }

    @Override
    public void mouseExited(MouseEvent e) {

        btnClose.putClientProperty(
            "FlatLaf.style",
            "arc: 999; " +
            "borderWidth: 0; " +
            "background: null; " +
            "hoverBackground: null; " +
            "pressedBackground: null; " +
            "focusColor: null"
        );

        btnClose.repaint();
    }
    });

    // ==========================================
    // AÇÕES
    // ==========================================

    btnClose.addActionListener(e -> System.exit(0));

    btnMin.addActionListener(e ->
        setState(JFrame.ICONIFIED)
    );

    btnMax.addActionListener(e -> {

        if (getExtendedState() == JFrame.MAXIMIZED_BOTH) {

            setExtendedState(JFrame.NORMAL);

            setSize(1023, 683);

            setLocationRelativeTo(null);

        } else {

            setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
    });

    // ==========================================
    // ADICIONAR BOTÕES
    // ==========================================

    topBarWrapper.add(btnMin);
    topBarWrapper.add(btnMax);
    topBarWrapper.add(btnClose);

    getLayeredPane().add(
        topBarWrapper,
        JLayeredPane.PALETTE_LAYER
    );

    // ==========================================
    // POSICIONAR TOPO
    // ==========================================

    addComponentListener(new java.awt.event.ComponentAdapter() {

        @Override
        public void componentResized(
                java.awt.event.ComponentEvent e) {

            positionTopBar();
        }

        @Override
        public void componentShown(
                java.awt.event.ComponentEvent e) {

            positionTopBar();
        }
    });
}
private void positionTopBar() {
    if (topBarWrapper == null) return;

    int margemDireita = 15; // espaço da direita
    int margemTopo = 10;    // espaço do topo

    topBarWrapper.setBounds(
        getWidth() - 140 - margemDireita,
        margemTopo,
        140,
        40
    );
}

    private void init() {
        setIconImage(new ImageIcon(getClass().getResource("/imagens/02 AKÁCIAS SC (2).png")).getImage());
        criarTopoBotoes();
        layout = new MigLayout(
        "fill",
        "[230!][grow][right]",
        "[]"
        );
        
        bg.setLayout(layout);
        
        PanelRound pbg = new PanelRound();
        pbg.setBackground(new Color(245, 247, 250));
        pbg.setGradientColor(new Color(245, 247, 250));
        pbg.setOpaque(false);
        pbg.setLayout(new BorderLayout());
        bg.setOpaque(false);

        pbg.add(bg, BorderLayout.CENTER);

        setContentPane(pbg);

        menu = new MenuAKC();
        main = new MainForm();

        // EVENTO MENU
        menu.addEvent((menuIndex, subMenuIndex) -> {

            System.out.println("Menu Index: " + menuIndex +
                               " SubMenu Index: " + subMenuIndex);

            switch (menuIndex) {

                case 1: // INÍCIO
                    main.showForm(new Janela_inicio());
                            break;
                case 2: // CADASTRO
                    switch (subMenuIndex) {
                      
                        case 0:
                
                    main.showForm(new Teste_Cadastro_Jogadores());
                
                            break;
                            
                        case 1:
                
                    main.showForm(new Teste_Cadastro_Equipa_Tecnica());
                
                            break;}

                    
                    break;

                case 3: // PESQUISA
                
                   switch (subMenuIndex) {
                      
                        case 0:
                       
                try {
                    main.showForm(new Janela_Pesquisa_Jogadores());
                } catch (SQLException ex) {
                    System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
                            break;

                        case 1:
                       
                try {
                    main.showForm(new Janela_Pesquisa_Equipa_Tecnica());
                } catch (SQLException ex) {
                    System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                
                }
                   break;}
                   break;
                    
                  case 4: // PROVINCIAL
                  switch (subMenuIndex) {
                      
                        case 0:
                
                    main.showForm(new Janela_Provincial());
                
                            break;
                            
                        case 1:
                
                try {
                    main.showForm(new Janela_Convocado());
                } catch (SQLException ex) {
                    System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                
                }
                            break;}
                break;

                case 5: // TORNEIO
                    switch (subMenuIndex) {
                      
                        case 0:
                
                    main.showForm(new Janela_Torneio());
                
                            break;
                            
                        case 1:
                
                try {
                    main.showForm(new Janela_Convocado_Torneio());
                } catch (SQLException ex) {
                    System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                
                }
                break;}
                    
                break;
                
                case 6:  {
                    // AJUDA
                    main.showForm(new Janela_Ajuda());
                    break;}
                }    
        });

        // POPUP MENU
        menu.addEventShowPopup(new EventShowPopupMenu() {
            @Override
            public void showPopup(Component com) {

                MenuItem item = (MenuItem) com;

                PopupMenu popup = new PopupMenu(
                        TelaPrincipal.this,
                        item.getIndex(),
                        item.getEventSelected(),
                        item.getMenu().getSubMenu()
                );

                int x = menu.getLocationOnScreen().x;
                int y = com.getLocationOnScreen().y;

                popup.setLocation(x, y);
                popup.setVisible(true);
            }
        });
        
        menu.initMenuItem();
        bg.add(menu, "w 230!, growy");    // Span Y 2cell
        bg.add(main, "w 100%, h 90%"); // adiciona painel central ao layout

        // Animação do menu lateral
        animator = new Animator(500, new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {

                double width;

                if (menu.isShowMenu()) {
                    width = 60 + (170 * (1f - fraction));
                } else {
                    width = 60 + (170 * fraction);
                }

                layout.setComponentConstraints(menu, "w " + width + "!, spany2");
                menu.revalidate();
            }

            @Override
            public void end() {
                menu.setShowMenu(!menu.isShowMenu());
                menu.setEnableMenu(true);
            }
        });

        animator.setResolution(0);
        animator.setDeceleration(0.5f);
        animator.setAcceleration(0.5f);
        

        // Form inicial
        main.showForm(new Janela_inicio());
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JLayeredPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(245, 247, 250));

        bg.setBackground(new java.awt.Color(245, 247, 250));
        bg.setOpaque(true);

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1023, Short.MAX_VALUE)
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 683, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg)
        );

        setSize(new java.awt.Dimension(1039, 691));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        
              // 🔥 APLICA TEMA
        try {
            //FlatDarkLaf.setup();
            FlatLightLaf.setup();

            // 🎨 CUSTOMIZAÇÃO GLOBAL (UIManager)
            UIManager.put("Component.arc", 15);
            UIManager.put("Button.arc", 20);
            UIManager.put("Label.arc", 20);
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
            new TelaPrincipal().setVisible(true);
        });
        //java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane bg;
    // End of variables declaration//GEN-END:variables
}
              

