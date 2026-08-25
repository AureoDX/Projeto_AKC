import com.formdev.flatlaf.extras.FlatSVGIcon;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AccordionPanel extends JPanel {

    private final JPanel body;
    private final JLabel seta;

    public AccordionPanel(String icon,
                          String titulo,
                          String texto) {

        setLayout(new MigLayout("wrap,insets 0,gap 0"));
        setOpaque(false);

        //---------------- Cabeçalho -----------------

        JPanel header = new JPanel(new MigLayout(
                "fillx,insets 15 18 15 18",
                "[][grow][]"));

        header.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        header.setBackground(Color.WHITE);

        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230,230,230)),
                BorderFactory.createEmptyBorder()));

        JLabel lblIcon = new JLabel(
                new FlatSVGIcon("icons/" + icon,20,20));

        JLabel lblTitulo = new JLabel(titulo);

        lblTitulo.setFont(new Font("Poppins",Font.BOLD,16));

        seta = new JLabel("▶");

        seta.setForeground(new Color(120,120,120));

        header.add(lblIcon);
        header.add(lblTitulo,"growx");
        header.add(seta);

        //---------------- Conteúdo -----------------

        body = new JPanel(new MigLayout(
                "fillx,insets 5 20 15 50"));

        body.setBackground(Color.WHITE);

        JTextArea area = new JTextArea(texto);

        area.setEditable(false);
        area.setOpaque(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Poppins",Font.PLAIN,14));

        body.add(area,"growx");

        body.setVisible(false);

        add(header,"growx");
        add(body,"growx");

        //---------------- Evento -----------------

        header.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                boolean aberto = !body.isVisible();

                body.setVisible(aberto);

                seta.setText(aberto ? "▼" : "▶");

                revalidate();
                repaint();

            }

        });

    }

}