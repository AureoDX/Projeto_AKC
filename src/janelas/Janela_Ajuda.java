package janelas;

import JPanelRounder.PanelRound;
import JPanelRounder.RoundedPanel;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import controle.ScrollBarCustom;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import net.miginfocom.swing.MigLayout;


public class Janela_Ajuda extends javax.swing.JPanel {
    
   private JPanel painelPrincipal;
   private PanelRound painelCards;
   //private RoundedPanel card;
   
    public Janela_Ajuda() {
        initComponents();
        setOpaque(false);  
        /* addComponentListener(new ComponentAdapter() {
        @Override
        public void componentResized(ComponentEvent e) {
            SwingUtilities.invokeLater(() -> {
                painelPrincipal.revalidate();
                painelPrincipal.repaint();
            });
        }
        });*/
        
        init();
    }
    
    private void init() {

    setBackground(Color.WHITE);

    setLayout(new MigLayout(
            "fill, insets 0",
            "[grow]",
            "[grow]"
    ));
    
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


    // Painel que terá todo o conteúdo
    painelPrincipal = new JPanel();

    painelPrincipal.setBackground(Color.WHITE);
    painelPrincipal.setOpaque(false);


    painelPrincipal.setLayout(new MigLayout(
            "insets 25",
            "[grow]",
            "[][grow]"
    ));


    // Cabeçalho
    painelPrincipal.add(
            criarCabecalho(),
            "growx, wrap"
    );


    // Painel dos cards
    painelCards = new PanelRound();

    painelCards.setOpaque(false);
    painelCards.setBackground(Color.WHITE);
    painelCards.setGradientColor(Color.WHITE);


    painelCards.setLayout(new MigLayout(
            "fillx, insets 20",
            "[grow]",
            "[]15[]15[]15[]15[]15[]"
    ));


    painelCards.add(
            criarCard(
                "Início",
                "Visualize um resumo geral do clube: total de jogadores,"
                + " staff, torneio e provincial."
                + " Use os filtros na parte superior para ver as informações por categoria"
                + " (Escolinha, sub-13, sub-15, sub-17, sub-20 e Seniores).",
                new FlatSVGIcon(getClass().getResource("/icons_menu/home_42.svg")),
                new Color(45,102,255)
            ),
            "growx, wrap"
    );

    painelCards.add(criarSeparador(),
            "span 2, growx, h 2!, gapbottom 5, wrap");


    painelCards.add(criarCard(
        "Cadastro",
        "Cadastre jogadores, equipa técnica e outros dados do clube."
        + " Utilize as opções do submenu para adicionar ou remover registros.",
        new FlatSVGIcon(getClass().getResource("/icons_menu/cadastro_42.svg")),
        new Color(63,193,123)
    ), "growx, wrap");


    painelCards.add(criarSeparador(),
            "span 2, growx, h 2!, gapbottom 5, wrap");


    painelCards.add(criarCard(
        "Pesquisa",
        "Pesquise jogadores usando nome, categoria, posição e outros critérios."
        + " Clique no registro para visualizar os detalhes completos.",
        new FlatSVGIcon(getClass().getResource("/icons_menu/procurar_42.svg")),
        new Color(108,92,231)
    ), "growx, wrap");


    painelCards.add(criarSeparador(),
            "span 2, growx, h 2!, gapbottom 5, wrap");


    painelCards.add(criarCard(
        "Provincial",
        "Procura um jogador que foi cadastrado e ser convocado, para inserir os"
        + " dados estatísticos.",
        new FlatSVGIcon(getClass().getResource("/icons_menu/provincial_42.svg")),
        new Color(30,190,160)
    ), "growx, wrap");


    painelCards.add(criarSeparador(),
            "span 2, growx, h 2!, gapbottom 5, wrap");


    painelCards.add(criarCard(
        "Torneio",
        "Procura um jogador que foi cadastrado e ser convocado, para inserir os"
        + " dados estatísticos.",
        new FlatSVGIcon(getClass().getResource("/icons_menu/torneio_42.svg")),
        new Color(255,155,40)
    ), "growx, wrap");


    painelCards.add(criarSeparador(),
            "span 2, growx, h 2!, gapbottom 5, wrap");


    painelCards.add(criarCard(
        "Ajuda",
        "Acesse este guia sempre que precisar. Aqui você encontra todas as instruções do programa.",
        new FlatSVGIcon(getClass().getResource("/icons_menu/ajuda_42.svg")),
        new Color(40,90,190)
    ), "growx, wrap");


    painelPrincipal.add(
            painelCards,
            "growx, wrap"
    );
    
    // CONTEÚDO ==========================

        JPanel panelConteudo = new JPanel(new MigLayout(
        "insets 20, gap 15, fillx",
        "[grow]",
        "[]15[]"
        ));
        
        panelConteudo.setOpaque(false);
    
     panelConteudo.add(criarCabecalho(), "growx, wrap");
     panelConteudo.add(painelCards, "growx");
     wrapperScroll.add(panelConteudo, "alignx center, top, w min(100%,900px)");


    // ==============================
    // SCROLL
    // ==============================

    JScrollPane sp = new JScrollPane(painelPrincipal);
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


    add(
        sp,
        "grow"
    );
    }
     
    private JPanel criarCabecalho() {

    JPanel p = new JPanel(new MigLayout(
            "wrap",
            "[grow]",
            "[][][]"));

    p.setOpaque(false);

    JLabel titulo = new JLabel("Ajuda");
    titulo.setFont(new Font("Poppins", Font.BOLD, 28));

    JLabel subtitulo = new JLabel("Como usar o programa");
    subtitulo.setFont(new Font("Poppins", Font.BOLD, 20));

    JLabel descricao = new JLabel(
            "<html>Este guia rápido explica como utilizar as principais funcionalidades do programa.</html>");

    descricao.setForeground(new Color(90,90,90));
    descricao.setFont(new Font("Poppins", Font.PLAIN, 16));

    p.add(titulo);
    p.add(subtitulo);
    p.add(descricao);

    return p;
    }
    
  private JPanel criarCard(String titulo,
                         String descricao,
                         Icon icone,
                         Color corIcone) {

    RoundedPanel card = new RoundedPanel(22);

    card.setOpaque(false);
    card.setBackground(Color.WHITE);

    card.setLayout(new MigLayout(
        "fillx, insets 18 20 18 20",
        "[75!][grow]",
        "[]"
    ));
    

    // Ícone
   // =========================
    // ÍCONE REDONDO
    // =========================
    PanelRound painelIcone = new PanelRound();

    painelIcone.setBackground(corIcone);
    painelIcone.setGradientColor(corIcone);
    //painelIcone.setOpaque(true);
    

    painelIcone.setPreferredSize(new Dimension(75,75));

    painelIcone.setLayout(new MigLayout(
            "insets 0, fill, align center center",
            "[center]",
            "[center]"
    ));

    JLabel lblIcone = new JLabel(icone);

    lblIcone.setHorizontalAlignment(SwingConstants.CENTER);
    lblIcone.setVerticalAlignment(SwingConstants.CENTER);

    painelIcone.add(lblIcone, "center");

    painelIcone.revalidate();
    painelIcone.repaint();


    // Título
    JLabel lblTitulo = new JLabel(titulo);

    lblTitulo.setFont(new Font("Poppins", Font.BOLD, 22));
    lblTitulo.setForeground(new Color(27,73,170));


    // Descrição
    JTextArea txtDescricao = new JTextArea(descricao);

    txtDescricao.setFont(new Font("Poppins", Font.BOLD,16));
    txtDescricao.setForeground(new Color(90,90,90));

    txtDescricao.setLineWrap(true);
    txtDescricao.setWrapStyleWord(true);

    txtDescricao.setEditable(false);
    txtDescricao.setFocusable(false);
    txtDescricao.setOpaque(false);
    txtDescricao.setBorder(null);

    txtDescricao.setRows(3);


    // Painel texto
    JPanel painelTexto = new JPanel(new MigLayout(
            "wrap,fillx,insets 0",
            "[grow]",
            "[]5[grow]"
    ));

    painelTexto.setOpaque(false);


    painelTexto.add(
            lblTitulo,
            "growx, wrap"
    );


    painelTexto.add(
            txtDescricao,
            "growx, wmin 300, wmax 900"
    );


    // Adiciona no card
    card.add(
            painelIcone,
            "aligny top"
    );


    card.add(
            painelTexto,
            "growx, wmin 300, wmax 700"
    );


    return card;
    }
  
   private JSeparator criarSeparador() {
    JSeparator s = new JSeparator();
    s.setPreferredSize(new Dimension(1, 1));
    s.setForeground(new Color(220, 220, 220));
    return s;
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 793, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 539, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
