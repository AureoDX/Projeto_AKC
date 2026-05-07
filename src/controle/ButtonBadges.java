package controle;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;

public class ButtonBadges extends JButton {

    private int cornerRadius = 20;

    private int badges;

    private Color effectColor = new Color(173, 173, 173);

    private Color shadowColor = new Color(0, 0, 0, 20);

    public ButtonBadges() {
        this(20);
    }

    public ButtonBadges(int cornerRadius) {
        this.cornerRadius = cornerRadius;
        init();
    }

    private void init() {

        setUI(new BasicButtonUI());

        setContentAreaFilled(false);

        setBorder(new EmptyBorder(6, 12, 6, 12));

        setBackground(Color.WHITE);

        setForeground(new Color(40, 40, 40));

        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setOpaque(false);

        setFocusPainted(false);

        setBorderPainted(false);

        setFocusable(false);

        setRolloverEnabled(false);
    }

    // =========================
    // GETTERS / SETTERS
    // =========================
    public int getCornerRadius() {
        return cornerRadius;
    }

    public void setCornerRadius(int cornerRadius) {
        this.cornerRadius = cornerRadius;
        repaint();
    }

    public int getBadges() {
        return badges;
    }

    public void setBadges(int badges) {
        this.badges = badges;
        repaint();
    }

    public Color getEffectColor() {
        return effectColor;
    }

    public void setEffectColor(Color effectColor) {
        this.effectColor = effectColor;
        repaint();
    }

    // =========================
    // PAINT COMPONENT
    // =========================
    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();

        int height = getHeight();

        // =========================
        // SOMBRA LEVE FIXA
        // =========================
        g2.setColor(shadowColor);

        g2.fillRoundRect(
                2,
                3,
                width - 4,
                height - 4,
                cornerRadius,
                cornerRadius
        );

        // =========================
        // FUNDO
        // =========================
        g2.setColor(getBackground());

        g2.fillRoundRect(
                0,
                0,
                width - 4,
                height - 4,
                cornerRadius,
                cornerRadius
        );

        // =========================
        // TEXTO
        // =========================
        g2.setColor(getForeground());

        g2.setFont(getFont());

        FontMetrics fm = g2.getFontMetrics();

        String text = getText();

        int textWidth = fm.stringWidth(text);

        int textHeight = fm.getAscent();

        int x = (width - textWidth) / 2;

        int y = (height + textHeight) / 2 - 2;

        g2.drawString(text, x, y);

        g2.dispose();
    }

    // =========================
    // BADGE
    // =========================
    @Override
    public void paint(Graphics g) {

        super.paint(g);

        if (badges <= 0) return;

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        String value = badges > 9 ? "+9" : String.valueOf(badges);

        FontMetrics fm = g2.getFontMetrics();

        Rectangle2D r2 = fm.getStringBounds(value, g2);

        int fw = (int) r2.getWidth();

        int size = Math.max(fw, fm.getHeight()) + 6;

        int x = getWidth() - size - 4;

        // Badge fundo
        g2.setColor(effectColor);

        g2.fillOval(x, 2, size, size);

        // Badge texto
        g2.setColor(Color.WHITE);

        int tx = x + (size - fw) / 2;

        g2.drawString(value, tx, fm.getAscent() + 4);

        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        // sem borda
    }
}