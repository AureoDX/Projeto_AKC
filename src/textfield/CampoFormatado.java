package textfield;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFormattedTextField;
import javax.swing.border.EmptyBorder;

public class CampoFormatado extends JFormattedTextField {

    private boolean mouseOver = false;
    private Color lineColor = new Color(3, 155, 216);
    private int round = 20;

    public CampoFormatado() {
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setOpaque(false);
        setSelectionColor(new Color(76, 204, 255));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                mouseOver = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                mouseOver = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo arredondado
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), round, round);

        super.paintComponent(g);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Cor da borda
        if (isFocusOwner()) {
            g2.setColor(lineColor);
        } else if (mouseOver) {
            g2.setColor(new Color(180, 180, 180));
        } else {
            g2.setColor(new Color(200, 200, 200));
        }

        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, round, round);

        g2.dispose();
    }
}