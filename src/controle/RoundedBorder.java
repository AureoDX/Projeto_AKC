package controle;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;

public class RoundedBorder {
    
    private int radius;
    private Color color;
    private float thickness;

    public RoundedBorder(int radius, Color color, float thickness) {
        this.radius = radius;
        this.color = color;
        this.thickness = thickness;
    }

    public Insets getBorderInsets(Component c) {
        return new Insets(10, 20, 10, 20); // padding interno
    }

    public boolean isBorderOpaque() {
        return false;
    }

    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();

        // 🔥 suavização
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(color);
        g2.setStroke(new BasicStroke(thickness));

        // 💎 borda arredondada controlada
        g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);

        g2.dispose();
    }
    
}
