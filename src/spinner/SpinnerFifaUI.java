package spinner;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.plaf.basic.BasicSpinnerUI;

public class SpinnerFifaUI extends BasicSpinnerUI {

    private final Color bgColor = new Color(255, 255, 255);
    private final Color borderColor = new Color(210, 210, 210);
    private final Color focusColor = new Color(0, 120, 215);
    private final Color textColor = new Color(60, 60, 60);

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);

        spinner.setOpaque(false);
        spinner.setBorder(new EmptyBorder(8, 15, 8, 15));
        spinner.setFont(new Font("Segoe UI", Font.BOLD, 16));

        spinner.setEditor(new Editor(spinner));

        spinner.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                spinner.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                spinner.repaint();
            }
        });
    }

    // 🎨 DESENHO DO SPINNER
    @Override
    public void paint(Graphics g, JComponent c) {
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo branco
        g2.setColor(bgColor);
        g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 15, 15);

        // Borda
        if (spinner.isFocusOwner()) {
            g2.setColor(focusColor);
            g2.setStroke(new BasicStroke(2f));
        } else {
            g2.setColor(borderColor);
        }

        g2.drawRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 15, 15);

        super.paint(g, c);
    }

    @Override
    protected Component createNextButton() {
        ArrowButton btn = new ArrowButton(true);
        installNextButtonListeners(btn);
        return btn;
    }

    @Override
    protected Component createPreviousButton() {
        ArrowButton btn = new ArrowButton(false);
        installPreviousButtonListeners(btn);
        return btn;
    }

    // 🔺🔻 BOTÕES COM SETAS MODERNAS
    private class ArrowButton extends JButton {

    private final boolean isUp;
    private boolean hover = false;
    private boolean pressed = false;

    public ArrowButton(boolean isUp) {
        this.isUp = isUp;

        setContentAreaFilled(false);
        setBorder(null);
        setOpaque(false);
        setFocusable(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        // 🔹 define tamanho fixo para não sumir
        setPreferredSize(new Dimension(20, 20));
        setMinimumSize(new Dimension(20, 20));
        setMaximumSize(new Dimension(20, 20));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hover = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hover = false;
                pressed = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                pressed = true;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                pressed = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // 🎨 cor dinâmica
        Color cor;
        if (pressed) cor = new Color(0, 90, 180);
        else if (hover) cor = new Color(0, 120, 215);
        else cor = new Color(120, 120, 120);

        g2.setColor(cor);

        int size = 8; // tamanho da seta
        int x = (w - size) / 2;
        int y = (h - size) / 2;

        int[] px;
        int[] py;

        if (isUp) {
            px = new int[]{x, x + size, x + size / 2};
            py = new int[]{y + size, y + size, y};
        } else {
            px = new int[]{x, x + size, x + size / 2};
            py = new int[]{y, y, y + size};
        }

        g2.fillPolygon(px, py, px.length);
    }
}

    // 🧠 EDITOR
    private class Editor extends JTextField implements ChangeListener {

        private final JSpinner spinner;

        public Editor(JSpinner spinner) {
            this.spinner = spinner;

            spinner.addChangeListener(this);

            setBorder(null);
            setOpaque(false);
            setHorizontalAlignment(JTextField.CENTER);

            setForeground(textColor);
            setCaretColor(focusColor);
            setFont(new Font("Segoe UI", Font.BOLD, 16));

            setText("0");

            addKeyListener(new KeyAdapter() {
                @Override
                public void keyReleased(KeyEvent e) {
                    updateValue();
                }
            });
        }

        private void updateValue() {
            try {
                spinner.setValue(Integer.parseInt(getText()));
            } catch (NumberFormatException e) {
                // ignora
            }
        }

        @Override
        public void stateChanged(ChangeEvent e) {
            setText(spinner.getValue().toString());
        }
    }
}