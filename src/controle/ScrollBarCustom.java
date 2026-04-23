package controle;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JScrollBar;

public class ScrollBarCustom extends JScrollBar {

    public ScrollBarCustom() {
        setUI(new ModernScrollBarUI());
        setPreferredSize(new Dimension(10, 10));
        setForeground(new Color(45, 59, 100)); // cinza elegante
        //setBackground(new Color(15, 23, 42)); // fundo
        setUnitIncrement(40);
        setOpaque(false);
    }
}
