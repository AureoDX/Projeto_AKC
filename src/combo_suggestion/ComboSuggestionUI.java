package combo_suggestion;

import borda_arredondada.RoundedBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.plaf.basic.*;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import combo_suggestion.ScrollBarCustom;
import javax.swing.border.AbstractBorder;

public class ComboSuggestionUI extends BasicComboBoxUI {
    RoundedBorder borda = new RoundedBorder(25, new Color(37, 99, 235), 1.5F);
    private Animator animator;
    private float location = 1f; // label embaixo
    private boolean showLabel;

   // @Override
    public void installUI(JComponent jc) {
        super.installUI(jc);

        comboBox.setOpaque(false);
        comboBox.setBorder(borda);
        //comboBox.setBorder(BorderFactory.createEmptyBorder()); // sem borda

        JTextField txt = (JTextField) comboBox.getEditor().getEditorComponent();
        txt.setBorder(new EmptyBorder(4, 8, 4, 8));
        txt.setSelectionColor(new Color(54, 189, 248));
        comboBox.setBackground(Color.WHITE);
        AutoCompleteDecorator.decorate(comboBox);

        txt.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent fe) {
                animateLabel(true);
            }
            public void focusLost(java.awt.event.FocusEvent fe) {
                if (comboBox.getSelectedIndex() == -1) animateLabel(false);
            }
        });

        comboBox.addPopupMenuListener(new PopupMenuListener() {
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                if (arrowButton != null) arrowButton.setBackground(new Color(180,180,180));
            }
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                if (arrowButton != null) arrowButton.setBackground(new Color(150,150,150));
            }
            public void popupMenuCanceled(PopupMenuEvent e) {
                if (arrowButton != null) arrowButton.setBackground(new Color(150,150,150));
            }
        });

        TimingTarget target = new TimingTargetAdapter() {
            public void timingEvent(float fraction) {
                if (showLabel) location = 1f - fraction;
                else location = fraction;
                comboBox.repaint();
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
        return new ShadowPopup(comboBox);
    }

    @Override
    protected ListCellRenderer createRenderer() {
        return (list, value, index, isSelected, cellHasFocus) -> {
            String text = value != null ? value.toString() : "";
            JLabel label = new JLabel(text);
            label.setFont(comboBox.getFont());
            if (index >= 0) label.setBorder(new EmptyBorder(5, 10, 5, 10));
            if (isSelected) {
                label.setOpaque(true);
                label.setBackground(new Color(240,240,240));
                label.setForeground(new Color(17,155,215));
            }
            return label;
        };
    }

    @Override
    public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {}

    @Override
    public void paint(Graphics g, JComponent c) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = comboBox.getWidth();
        int height = comboBox.getHeight();
        int arc = 20;

        g2.setColor(comboBox.getBackground());
        g2.fillRoundRect(0, 0, width, height, arc, arc);

        g2.setStroke(new BasicStroke(1.5f));
        g2.setColor(comboBox.isFocusOwner() ? new Color(128,189,255) : new Color(206,212,218));
        g2.drawRoundRect(0,0,width-1,height-1,arc,arc);

        drawLabel(g2);
        g2.dispose();
        super.paint(g, c);
    }

    private void drawLabel(Graphics2D g2) {
        Object item = comboBox.getEditor() != null ? comboBox.getEditor().getItem() : null;
        String label = item != null ? item.toString() :
                comboBox.getSelectedItem() != null ? comboBox.getSelectedItem().toString() : "";

        Insets in = comboBox.getInsets();
        Font baseFont = g2.getFont();

        int startY = comboBox.getHeight()/2 + g2.getFontMetrics().getAscent()/2;
        int endY = 18;
        int y = (int)(startY*location + endY*(1-location));
        float size = 16f*location + 12f*(1-location);

        g2.setFont(baseFont.deriveFont(size));
        g2.setColor(new Color(128,128,128));
        g2.drawString(label,in.left+10,y);
    }

    private class ArrowButton extends JButton {
        public ArrowButton() {
            setContentAreaFilled(false);
            setBorder(new EmptyBorder(5,5,5,5));
            setBackground(new Color(150,150,150));
        }
        public void paint(Graphics g) {
            super.paint(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int sizeX = 12; int sizeY = 8;
            int x = (width - sizeX)/2; int y = (height - sizeY)/2;
            int px[] = {x, x+sizeX, x+sizeX/2};
            int py[] = {y, y, y+sizeY};
            g2.setColor(getBackground());
            g2.fillPolygon(px, py, px.length);
            g2.dispose();
        }
    }

    private class ShadowPopup extends BasicComboPopup {

        public ShadowPopup(JComboBox combo) {
            super(combo);
            setBorder(borda);
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder()); // sem borda
        }

      /* @Override
        public void show() {
            // Criando sombra antes de mostrar
            JWindow shadowWindow = new JWindow();
            shadowWindow.setBackground(new Color(0,0,0,0));
            Dimension size = comboBox.getSize();
            Point loc = comboBox.getLocationOnScreen();

            BufferedImage shadow = new BufferedImage(size.width, size.height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = shadow.createGraphics();
            g2.setColor(new Color(0,0,0,80));
            g2.fillRoundRect(5,5,size.width-10,size.height-10,20,20);
            g2.dispose();

            JLabel shadowLabel = new JLabel(new ImageIcon(shadow));
            shadowWindow.add(shadowLabel);
            shadowWindow.setBounds(loc.x-5, loc.y+size.height-5, size.width+10, size.height+10);
            shadowWindow.setVisible(true);

            super.show();

            // Fecha a sombra quando popup fechar
            comboBox.addPopupMenuListener(new PopupMenuListener() {
                public void popupMenuWillBecomeInvisible(PopupMenuEvent e) { shadowWindow.dispose(); }
                public void popupMenuWillBecomeVisible(PopupMenuEvent e) {}
                public void popupMenuCanceled(PopupMenuEvent e) { shadowWindow.dispose(); }
            });
        }*/

       @Override
    protected JScrollPane createScroller() {
    JScrollPane scroll = super.createScroller();
    scroll.setBorder(BorderFactory.createEmptyBorder()); // sem borda   
    scroll.setOpaque(false);
    scroll.getViewport().setOpaque(false);
    list.setBackground(Color.WHITE);
    ScrollBarCustom sb = new ScrollBarCustom();
    sb.setPreferredSize(new Dimension(12, 70));
    scroll.setVerticalScrollBar(sb);
    return scroll;
    }
   
    }
     }