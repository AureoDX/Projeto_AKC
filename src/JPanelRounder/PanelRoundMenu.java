package JPanelRounder;

import com.raven.shadow.ShadowRenderer;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import javax.swing.Icon;
import javax.swing.JPanel;

public class PanelRoundMenu extends JPanel {

    private int roundTopLeft = 20;
    private int roundTopRight = 20;
    private int roundBottomLeft = 20;
    private int roundBottomRight = 20;
    private int cornerRadius = 0;
    private int shadowSize = 5;          // menor sombra
    private float shadowOpacity = 0.35f; // menos intensidade
    
     public Color getGradientColor() {
        return gradientColor;
    }

    public void setGradientColor(Color gradientColor) {
        this.gradientColor = gradientColor;
    }

    private Color gradientColor;

    public PanelRoundMenu() {
        setOpaque(false);
        setBackground(new Color(58, 49, 100));
        gradientColor = new Color(42, 58, 113);

        // espaço para a sombra não cortar
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
    }
    
    // Novo construtor só para ajustar shadowSize
    public PanelRoundMenu(int shadowSize, float shadowOpacity, int cornerRadius) {
    this(); // chama o construtor padrão
    this.shadowSize = shadowSize; // ajusta a sombra
    this.shadowOpacity = shadowOpacity;
    this.cornerRadius = cornerRadius;
    }

    @Override
    protected void paintComponent(Graphics grphcs) {
    //super.paintComponent(grphcs);
    Graphics2D g2 = (Graphics2D) grphcs.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    int width = getWidth() - shadowSize * 2;
    int height = getHeight() - shadowSize * 2;

    // limpa corretamente (transparente)
    g2.setComposite(AlphaComposite.SrcOver);
    g2.setColor(new Color(245,247,250));
    g2.fillRect(0, 0, getWidth(), getHeight());

    //g2.setComposite(AlphaComposite.SrcOver);

    // sombra
    createShadow(g2, createRoundShape(0, 0, width, height), shadowSize);

    // gradient
    GradientPaint gra = new GradientPaint(0, 0, getBackground(), 0, height, gradientColor);
    g2.setPaint(gra);

    g2.fill(createRoundShape(shadowSize, shadowSize, width, height));

    g2.dispose();
}

    // GETTERS E SETTERS
    public void setRoundTopLeft(int roundTopLeft) {
        this.roundTopLeft = roundTopLeft;
        repaint();
    }

    public void setRoundTopRight(int roundTopRight) {
        this.roundTopRight = roundTopRight;
        repaint();
    }

    public void setRoundBottomLeft(int roundBottomLeft) {
        this.roundBottomLeft = roundBottomLeft;
        repaint();
    }

    public void setRoundBottomRight(int roundBottomRight) {
        this.roundBottomRight = roundBottomRight;
        repaint();
    }
    
    private Shape createRoundShape(int x, int y, int width, int height) {

    int tl = roundTopLeft;
    int tr = roundTopRight;
    int bl = roundBottomLeft;
    int br = roundBottomRight;

    Path2D path = new Path2D.Double();

    path.moveTo(x + tl, y);

    path.lineTo(x + width - tr, y);
    path.quadTo(x + width, y, x + width, y + tr);

    path.lineTo(x + width, y + height - br);
    path.quadTo(x + width, y + height, x + width - br, y + height);

    path.lineTo(x + bl, y + height);
    path.quadTo(x, y + height, x, y + height - bl);

    path.lineTo(x, y + tl);
    path.quadTo(x, y, x + tl, y);

    path.closePath();

    return path;
}
    private void createShadow(Graphics2D g2, Shape shape, int shadowSize) {
    BufferedImage img = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
    Graphics2D g = img.createGraphics();
    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    //g.setColor(new Color(0,0,0,0)); // fundo transparente
    g.fill(shape);
    g2.drawImage(new ShadowRenderer(shadowSize, shadowOpacity, new Color(30, 30, 30)).createShadow(img), 0, 0, null);
}

    private Shape create(int x, int y, int width, int height) {
        int borrder = 30;
        Area area = new Area(new RoundRectangle2D.Double(x, y, width, height, borrder, borrder));
        area.add(new Area(new Rectangle2D.Double(x, height - borrder + y, borrder, borrder)));
        area.add(new Area(new Rectangle2D.Double(x + width - borrder, y, borrder, borrder)));
        return area;
    }

  
}
