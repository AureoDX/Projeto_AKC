
package panelShadow;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPanel;

public class panelShadow extends JPanel {

    private int cornerRadius = 25;
    private int shadowSize = 12;

    public panelShadow() {
        setOpaque(false);
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // ===== SOMBRA EM VOLTA =====
        for (int i = 0; i < shadowSize; i++) {
            g2.setColor(new Color(0, 0, 0, 15));
            g2.draw(new RoundRectangle2D.Double(
                    i,
                    i,
                    width - (i * 2) - 1,
                    height - (i * 2) - 1,
                    cornerRadius,
                    cornerRadius
            ));
        }

        // ===== FUNDO DO PAINEL =====
        g2.setColor(getBackground());
        g2.fillRoundRect(
                shadowSize / 2,
                shadowSize / 2,
                width - shadowSize,
                height - shadowSize,
                cornerRadius,
                cornerRadius
        );

        g2.dispose();
    }
}
