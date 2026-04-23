package controle;

import JPanelRounder.PanelRound;
import javax.swing.*;
import java.awt.*;
import net.miginfocom.swing.MigLayout;


    public class BaseTela extends JPanel {

    protected JPanel wrapper;
    protected JPanel content;

    public BaseTela() {

        setLayout(new MigLayout(
            "insets 0, fill",
            "[grow]",
            "[top]"
        ));

        wrapper = new JPanel(new MigLayout(
            "insets 0, fill",
            "[900!]",
            "[top]"
        ));

        wrapper.setOpaque(false);

        add(wrapper, "alignx center, growx");
    }

    protected void setContent(JPanel panel) {
        wrapper.removeAll();
        wrapper.add(panel, "grow");
    }
}

