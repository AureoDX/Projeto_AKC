package splashscreen;
import java.awt.*;
import javax.swing.*;

public class SplashScreen extends JFrame {

    public SplashScreen() {

        setUndecorated(true);
        setIconImage(new ImageIcon(getClass().getResource("/imagens/02 AKÁCIAS SC (2).png")).getImage());
        setSize(700, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setBackground(new Color(0, 0, 0, 0));

        criarLogoCentro();

        JProgressBar bar = new JProgressBar();
        bar.setIndeterminate(true);
        add(bar, BorderLayout.SOUTH);
    }

    private void criarLogoCentro() {

        JLabel logo = new JLabel();

        ImageIcon icon = new ImageIcon(
            getClass().getResource("/imagens/02 AKÁCIAS SC (2).png")
        );

        Image img = icon.getImage().getScaledInstance(400, 400, Image.SCALE_SMOOTH);
        logo.setIcon(new ImageIcon(img));

        logo.setHorizontalAlignment(SwingConstants.CENTER);
        add(logo, BorderLayout.CENTER);
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        setSize(new java.awt.Dimension(416, 308));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

   
  /* public static void main(String args[]) {
       
        // 🔥 INICIAR INTERFACE (sempre com SwingUtilities)
        SwingUtilities.invokeLater(() -> {
            new SplashScreen().setVisible(true);
        });
        //java.awt.EventQueue.invokeLater(() -> new Tela_Auth().setVisible(true));
    }*/

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
