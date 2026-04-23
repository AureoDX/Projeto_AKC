package borda_arredondada;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.border.AbstractBorder;

// Classe para borda arredondada
public class RoundedBorder extends AbstractBorder {

    private int arc; // raio do arredondamento
    private Color color; // cor da borda

    public RoundedBorder(int par, Color color1, float par1) {
        this(20, new Color(206, 212, 218)); // padrão: 20px, cinza claro
    }

    public RoundedBorder(int arc, Color color) {
        this.arc = arc;
        this.color = color;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(x, y, width - 1, height - 1, arc, arc);

        g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(5, 5, 5, 5); // espaço interno
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.set(5, 5, 5, 5);
        return insets;
    }
}
