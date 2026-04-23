package textfield_suggestion;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class MyTextField extends JTextField {

    private Icon prefixIcon;
    private Icon suffixIcon;
    private String placeholder = "Pesquisar jogador";

    private boolean mouseOverClear = false;

    public MyTextField() {

        setBorder(BorderFactory.createEmptyBorder(8, 35, 8, 35));
        setOpaque(false);
        setFont(new Font("Segoe UI", Font.PLAIN, 14));

        MouseAdapter mouse = new MouseAdapter() {

            @Override
            public void mouseMoved(MouseEvent e) {

                if (isOverClearIcon(e.getX(), e.getY())) {
                    setCursor(new Cursor(Cursor.HAND_CURSOR));
                    mouseOverClear = true;
                } else {
                    setCursor(new Cursor(Cursor.TEXT_CURSOR));
                    mouseOverClear = false;
                }

                repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {

                if (isOverClearIcon(e.getX(), e.getY())) {
                    setText("");
                    repaint();
                }
            }
        };

        addMouseMotionListener(mouse);
        addMouseListener(mouse);
    }

    private boolean isOverClearIcon(int x, int y) {

        if (suffixIcon == null || getText().isEmpty()) {
            return false;
        }

        int iconX = getWidth() - suffixIcon.getIconWidth() - 10;
        int iconY = (getHeight() - suffixIcon.getIconHeight()) / 2;

        Rectangle area = new Rectangle(
                iconX,
                iconY,
                suffixIcon.getIconWidth(),
                suffixIcon.getIconHeight()
        );

        return area.contains(x, y);
    }

    public void setPrefixIcon(Icon icon) {
        this.prefixIcon = icon;
    }

    public void setSuffixIcon(Icon icon) {
        this.suffixIcon = icon;
    }

    public void setPlaceholder(String text) {
        this.placeholder = text;
    }

    @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    Graphics2D g2 = (Graphics2D) g;

    if (prefixIcon != null) {
        int y = (getHeight() - prefixIcon.getIconHeight()) / 2;
        prefixIcon.paintIcon(this, g2, 10, y);
    }

    if (suffixIcon != null && !getText().isEmpty()) {
        int x = getWidth() - suffixIcon.getIconWidth() - 10;
        int y = (getHeight() - suffixIcon.getIconHeight()) / 2;
        suffixIcon.paintIcon(this, g2, x, y);
    }
}

    private void paintIcons(Graphics2D g2){

        if(prefixIcon != null){

            int y = (getHeight() - prefixIcon.getIconHeight()) / 2;

            prefixIcon.paintIcon(this, g2, 10, y);
        }

        if(suffixIcon != null && !getText().isEmpty()){

            int x = getWidth() - suffixIcon.getIconWidth() - 10;
            int y = (getHeight() - suffixIcon.getIconHeight()) / 2;

            suffixIcon.paintIcon(this, g2, x, y);
        }
    }

    private void paintPlaceholder(Graphics2D g2){

        if(getText().isEmpty() && !isFocusOwner()){

            g2.setColor(new Color(150,150,150));
            g2.setFont(getFont());

            FontMetrics fm = g2.getFontMetrics();

            int y = (getHeight() + fm.getAscent()) / 2 - 2;

            g2.drawString(placeholder, 35, y);
        }
    }
}