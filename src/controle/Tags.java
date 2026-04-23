
package controle;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;


public class Tags extends JLabel {

    private int radius = 20;

    public Tags(String text) {
        super(text);
        setForeground(Color.WHITE);
        setBackground(new Color(0, 120, 215));
        setBorder(new EmptyBorder(5, 10, 5, 10));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        super.paintComponent(g);
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }
}
