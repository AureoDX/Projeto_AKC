package com.raven.component;

import JPanelRounder.PanelRound;
import JPanelRounder.PanelRoundMenu;
import UTIL.ManipularImagem;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import controle.EventMenu;
import com.raven.event.EventMenuSelected;
import com.raven.event.EventShowPopupMenu;
import controle.ModelMenu;
import controle.MenuAnimation;
import controle.MenuItem;
import controle.ScrollBarCustom;
import janelas.PanelGradient;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import net.miginfocom.swing.MigLayout;

public class MenuAKC extends javax.swing.JPanel {

    public boolean isShowMenu() {
        return showMenu;
    }

    public void addEvent(EventMenuSelected event) {
        this.event = event;
    }

    public void setEnableMenu(boolean enableMenu) {
        this.enableMenu = enableMenu;
    }

    public void setShowMenu(boolean showMenu) {
        this.showMenu = showMenu;
    }

    public void addEventShowPopup(EventShowPopupMenu eventShowPopup) {
        this.eventShowPopup = eventShowPopup;
    }

    private final MigLayout layout;
    private EventMenuSelected event;
    private EventShowPopupMenu eventShowPopup;
    private boolean enableMenu = true;
    private boolean showMenu = true;
   
    public MenuAKC() {
        initComponents();
        
        // Painel principal do menu
       // setOpaque(true); // fundo transparente
        layout = new MigLayout("wrap, fillx, insets 3", "[fill]", "[]0[]");
        panel.setLayout(layout);
        Color corMenu = new Color(45, 59, 90); // 🔥 fundo profissional
        
        PanelRoundMenu pbg = new PanelRoundMenu();
        pbg.setOpaque(false);
        pbg.setBackground(new Color(45, 59, 90));
        pbg.setGradientColor(new Color(45, 59, 100));
        pbg.setLayout(new BorderLayout());

        // 🔥 scroll dentro do panel arredondado
        pbg.add(sp, BorderLayout.CENTER);
        //sp.setViewportView(panel);
        
        setLayout(new BorderLayout());
        add(pbg, BorderLayout.CENTER);

        // MENU
        setOpaque(false);
        setBackground(corMenu);
        

        // PANEL (conteúdo)
        panel.setOpaque(false);
        panel.setBackground(Color.RED);

        // SCROLL
        sp.setOpaque(false);
        sp.setBackground(Color.ORANGE);

        // VIEWPORT (MUITO IMPORTANTE)
        sp.getViewport().setOpaque(false);
        sp.getViewport().setBackground(Color.GREEN);

        // ScrollBar customizada
        sp.setVerticalScrollBar(new ScrollBarCustom());
        sp.getVerticalScrollBar().setUnitIncrement(25);
        sp.getVerticalScrollBar().setBlockIncrement(30);
        sp.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

    public void initMenuItem() {
        
                // Logo
        JLabel lbl = new JLabel(new ImageIcon("caminho/para/logo.png"));
        lbl.setPreferredSize(new Dimension(100, 100));

        // Título
        JLabel nome = new JLabel("AKÁCIAS.SC");
        nome.setFont(new Font("Poppins", Font.BOLD, 16));
        nome.setForeground(new Color(242, 242, 242));

        // Subtítulo
        JLabel sub = new JLabel("Football Club");
        sub.setFont(new Font("Poppins", Font.PLAIN, 13));
        sub.setForeground(new Color(242, 242, 242));
        sub.setHorizontalAlignment(SwingConstants.CENTER);

        // Painel horizontal: logo + título
        JPanel panelTopo = new JPanel(new MigLayout("insets 0, gap 0", "[][grow]", "[]"));
        panelTopo.setOpaque(false);
        panelTopo.add(lbl, "left"); // logo alinhada verticalmente ao centro
        panelTopo.add(nome, "aligny center"); // título alinhado ao centro da logo

        // Painel principal: topo (logo + título) + subtítulo abaixo
        JPanel panelLogo = new JPanel(new MigLayout("insets 0, gap 0, wrap 1", "[grow]", "[]0[]"));
        panelLogo.setOpaque(false);
        panelLogo.add(panelTopo, "align center, growx"); // topo centralizado horizontalmente
        panelLogo.add(sub, "align center"); // subtítulo centralizado abaixo

        // Adiciona ao painel principal da tela
        panel.add(panelLogo, "growx, wrap, gapbottom 15");
        
    SwingUtilities.invokeLater(() -> {
    try {
        
        //FlatSVGIcon icon = new FlatSVGIcon("/imagens/Logo AKÁCIAS.FC m.png", 100, 100);
        //BufferedImage img = ImageIO.read(getClass().getResource("/imagens/Logo_AKC_fundo.png"));

        ImageIcon icon = new ImageIcon(getClass().getResource("/imagens/02 AKÁCIAS SC (2).png"));
        Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        lbl.setIcon(new ImageIcon(img));

            //lbl.setIcon(new ImageIcon(imgFinal));

    } catch (Exception e) {
        e.printStackTrace();
    }
    });
    
    
        addMenu(new ModelMenu(new FlatSVGIcon(getClass().getResource("/icons_menu/home_s.svg")),"Início"));
        addMenu(new ModelMenu(new FlatSVGIcon(getClass().getResource("/icons_menu/cadastro_s.svg")),"Cadastro","Jogadores","Equipa Técnica"));
        addMenu(new ModelMenu(new FlatSVGIcon(getClass().getResource("/icons_menu/procurar_s.svg")),"Pesquisa", "Jogadores", "Equipa Técnica"));
        addMenu(new ModelMenu(new FlatSVGIcon(getClass().getResource("/icons_menu/provincial_s.svg")),"Provincial","Dados-Estatísticos","Convocados"));
        addMenu(new ModelMenu(new FlatSVGIcon(getClass().getResource("/icons_menu/torneio_s.svg")),"Torneio","Dados-Estatísticos","Convocados"));
        addMenu(new ModelMenu(new FlatSVGIcon(getClass().getResource("/icons_menu/Ajuda.svg")),"Ajuda"));
        
        /*addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/icons_menu/Home.png")),"Início"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/icons_menu/Cadastro(1).png")), "Cadastro","Jogadores","Equipa Técnica"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/icons_menu/Procurar.png")), "Pesquisa", "Jogadores", "Equipa Técnica"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/icons_menu/Provincial.png")),"Provincial","Cadastro","Convocados"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/icons_menu/Troféu.png")),"Torneio"));*/
        //addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/icon/Torneio.png")),"Jornadas"));

    }

    private void addMenu(ModelMenu menu) {
       panel.add(new MenuItem(menu, getEventMenu(), event, panel.getComponentCount()), "h 40!");


    }

    private EventMenu getEventMenu() {
        return (Component com, boolean open) -> {
            if (enableMenu) {
                if (isShowMenu()) {
                    if (open) {
                        new MenuAnimation(layout, com).openMenu();
                    } else {
                        new MenuAnimation(layout, com).closeMenu();
                    }
                    return true;
                } else {
                    eventShowPopup.showPopup(com);
                }
            }
            return false;
        };
    }

    public void hideallMenu() {
        for (Component com : panel.getComponents()) {
            MenuItem item = (MenuItem) com;
            if (item.isOpen()) {
                new MenuAnimation(layout, com, 500).closeMenu();
                item.setOpen(false);
            }
        }
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sp = new javax.swing.JScrollPane();
        panel = new javax.swing.JPanel();
        logoMenu = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        sp.setBackground(new java.awt.Color(255, 255, 255));
        sp.setBorder(null);
        sp.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panel.setBackground(new java.awt.Color(255, 255, 255));
        panel.setOpaque(false);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 312, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 580, Short.MAX_VALUE)
        );

        sp.setViewportView(panel);

        logoMenu.setFont(new java.awt.Font("sansserif", 1, 24)); // NOI18N
        logoMenu.setForeground(new java.awt.Color(224, 224, 224));
        logoMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Logo AKÁCIAS.FC m.png"))); // NOI18N
        logoMenu.setText("AKÁCIAS F.C");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sp, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(logoMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(logoMenu)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
   
protected void paintComponent(Graphics grphcs) {
    super.paintComponent(grphcs);

    Graphics2D g2 = (Graphics2D) grphcs;
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    GradientPaint gra = new GradientPaint(
    0, 0, new Color(43, 58, 113),
    getWidth(), 0, new Color(42, 58, 113)
    );

    g2.setPaint(gra);
    g2.fillRect(0, 0, getWidth(), getHeight());
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel logoMenu;
    private javax.swing.JPanel panel;
    private javax.swing.JScrollPane sp;
    // End of variables declaration//GEN-END:variables
}
