package combobox;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.*;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import controle.ScrollBarCustom;

public class Combobox<E> extends JComboBox<E> {

    private String labeText = "Label";
    private Color lineColor = new Color(3, 155, 216);
    private boolean mouseOver;

    public Combobox() {
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(15, 3, 5, 3));
        setOpaque(false);
        installUI();
    }

    public String getLabeText() {
        return labeText;
    }

    public void setLabeText(String labeText) {
        this.labeText = labeText;
    }

    public Color getLineColor() {
        return lineColor;
    }

    public void setLineColor(Color lineColor) {
        this.lineColor = lineColor;
    }

    private void installUI() {
        setUI(new ComboUI(this));
        setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBorder(new EmptyBorder(5, 10, 5, 10));
                if (isSelected) {
                    c.setBackground(new Color(240, 240, 240));
                }
                return c;
            }
        });
    }

    private class ComboUI extends BasicComboBoxUI {

        private final Animator animator;
        private float location = 1f; // 1 = label embaixo, 0 = label no topo
        private boolean showLabel;
        private Combobox combo;

        public ComboUI(Combobox combo) {
            this.combo = combo;

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent me) {
                    mouseOver = true;
                    combo.repaint();
                }

                @Override
                public void mouseExited(MouseEvent me) {
                    mouseOver = false;
                    combo.repaint();
                }
            });

            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent fe) {
                    animateLabel(true);
                }

                @Override
                public void focusLost(FocusEvent fe) {
                    if (combo.getSelectedIndex() == -1) {
                        animateLabel(false);
                    }
                }
            });

            addItemListener(e -> {
                if (combo.getSelectedIndex() != -1) {
                    animateLabel(true);
                } else if (!combo.isFocusOwner()) {
                    animateLabel(false);
                }
            });

            TimingTarget target = new TimingTargetAdapter() {
                @Override
                public void timingEvent(float fraction) {
                    if (showLabel) {
                        location = 1f - fraction;
                    } else {
                        location = fraction;
                    }
                    combo.repaint();
                }
            };

            animator = new Animator(300, target);
            animator.setResolution(0);
            animator.setAcceleration(0.5f);
            animator.setDeceleration(0.5f);
        }

        private void animateLabel(boolean up) {
            showLabel = up;
            if (animator.isRunning()) animator.stop();
            animator.start();
        }

        @Override
        protected JButton createArrowButton() {
            return new ArrowButton();
        }

        @Override
        protected ComboPopup createPopup() {
            // Popup arredondado usando JPanel intermediário
            BasicComboPopup pop = new BasicComboPopup(comboBox) {
                @Override
                protected JScrollPane createScroller() {
                    list.setFixedCellHeight(30);
                    JScrollPane scroll = new JScrollPane(list);
                    scroll.setBackground(Color.WHITE);
                    ScrollBarCustom sb = new ScrollBarCustom();
                    sb.setUnitIncrement(30);
                    sb.setForeground(new Color(180, 180, 180));
                    scroll.setVerticalScrollBar(sb);
                    scroll.setBorder(BorderFactory.createEmptyBorder());
                    return scroll;
                }

                @Override
                
            public void show() {
            JPopupMenu popup = (JPopupMenu) getParent();
            popup.setBorder(BorderFactory.createEmptyBorder());
            // Tornando o popup arredondado
            popup.setOpaque(false);

            // Layout customizado (opcional)
            popup.setLayout(new BorderLayout() {
                @Override
                public void layoutContainer(Container target) {
                    super.layoutContainer(target);
                    target.setPreferredSize(new Dimension(target.getWidth(), target.getHeight()));
                }
            });

            super.show();
        }
            };

            return pop;
        }

        @Override
        public void paint(Graphics grphcs, JComponent jc) {
            Graphics2D g2 = (Graphics2D) grphcs.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);

            int width = combo.getWidth();
            int height = combo.getHeight();
            int arc = 25;

            // fundo arredondado
            g2.setColor(combo.getBackground());
            g2.fillRoundRect(0, 0, width, height, arc, arc);

            // borda arredondada
            g2.setStroke(new BasicStroke(1.5f));
            g2.setColor(mouseOver || combo.isFocusOwner() ? lineColor : new Color(180, 180, 180));
            g2.drawRoundRect(0, 0, width - 1, height - 1, arc, arc);

            // label animada
            drawHintText(g2);

            // linha de foco (mais fina)
            drawFocusLine(g2);

            g2.dispose();
        }

        private void drawHintText(Graphics2D g2) {
            Insets in = combo.getInsets();
            g2.setColor(new Color(150, 150, 150));

            Font baseFont = g2.getFont();
            int h = combo.getHeight();

            int startY = h / 2 + g2.getFontMetrics().getAscent() / 2;
            int endY = 15;

            int y = (int) (startY * location + endY * (1 - location));
            float size = 16f * location + 12f * (1 - location);
            g2.setFont(baseFont.deriveFont(size));

            g2.drawString(combo.getLabeText(), in.left + 5, y);
        }

        private void drawFocusLine(Graphics2D g2) {
            if (combo.isFocusOwner()) {
                int width = combo.getWidth();
                int height = combo.getHeight();
                g2.setColor(lineColor);

                int lineHeight = 2;
                int lineWidth = (int) (width * 0.6);
                int x = (width - lineWidth) / 2;
                g2.fillRect(x, height - lineHeight - 1, lineWidth, lineHeight);
            }
        }

        private class ArrowButton extends JButton {
            public ArrowButton() {
                setContentAreaFilled(false);
                setBorder(new EmptyBorder(5, 5, 5, 5));
                setBackground(new Color(150, 150, 150));
            }

            @Override
            public void paint(Graphics grphcs) {
                super.paint(grphcs);
                Graphics2D g2 = (Graphics2D) grphcs;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int width = getWidth();
                int height = getHeight();
                int size = 10;
                int x = (width - size) / 2;
                int y = (height - size) / 2 + 5;

                int px[] = {x, x + size, x + size / 2};
                int py[] = {y, y, y + size};
                g2.setColor(getBackground());
                g2.fillPolygon(px, py, px.length);
                g2.dispose();
            }
        }
    }
}