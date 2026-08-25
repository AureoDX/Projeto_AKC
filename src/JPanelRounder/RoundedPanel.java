package JPanelRounder;

import java.awt.*;
import javax.swing.*;

public class RoundedPanel extends JPanel {

    private int radius = 22;
    private int shadowSize = 5;
    private Color shadowColor = new Color(0, 0, 0, 18);

    public RoundedPanel() {
        setOpaque(false);
    }

    public RoundedPanel(int radius) {
        this.radius = radius;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // ===== SOMBRA =====
        g2.setColor(shadowColor);

        g2.fillRoundRect(
                shadowSize / 2,
                shadowSize / 2,
                width - shadowSize,
                height - shadowSize,
                radius,
                radius
        );

        // ===== FUNDO DO CARD =====
        g2.setColor(getBackground());

        g2.fillRoundRect(
                0,
                0,
                width - shadowSize,
                height - shadowSize,
                radius,
                radius
        );


        // ===== BORDA SUAVE =====
        g2.setColor(new Color(225, 225, 225));

        g2.drawRoundRect(
                0,
                0,
                width - shadowSize,
                height - shadowSize,
                radius,
                radius
        );


        g2.dispose();

        super.paintComponent(g);
    }


    public void setShadowColor(Color color) {
        this.shadowColor = color;
        repaint();
    }


    public void setShadowSize(int size) {
        this.shadowSize = size;
        repaint();
    }
}