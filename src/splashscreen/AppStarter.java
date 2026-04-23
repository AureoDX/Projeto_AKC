package splashscreen;

import autenticador.Tela_Auth;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;

public class AppStarter {

    public static void main(String[] args) {

               // 🔥 APLICA TEMA
        try {
            //FlatDarkLaf.setup();
            FlatLightLaf.setup();

            // 🎨 CUSTOMIZAÇÃO GLOBAL (UIManager)
            UIManager.put("Component.arc", 15);
            UIManager.put("Button.arc", 20);
            UIManager.put("Label.arc", 20);
            UIManager.put("TextComponent.arc", 15);
            UIManager.put("ProgressBar.arc", 15);

            UIManager.put("Button.font", new java.awt.Font("Poppins", java.awt.Font.BOLD, 14));
            UIManager.put("Label.font", new java.awt.Font("Poppins", java.awt.Font.BOLD, 13));
            UIManager.put("Label.foreground", new Color(75, 85, 99));
            UIManager.put("TextField.font", new java.awt.Font("Poppins", java.awt.Font.PLAIN, 13));
            UIManager.put("ComboBox.font", new java.awt.Font("Poppins", java.awt.Font.PLAIN, 13));
            
            UIManager.put("Component.focusWidth", 2);
            UIManager.put("Component.innerFocusWidth", 1);
            UIManager.put("Button.borderWidth", 1);
            UIManager.put("TextComponent.borderWidth", 1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🔒 evita abrir múltiplas instâncias
        if (AppLock.isRunning()) {
            System.out.println("Já está em execução!");
            return;
        }

        SwingUtilities.invokeLater(() -> {

            // 🚀 abre splash
            SplashScreen splash = new SplashScreen();
            splash.setVisible(true);

            // ⏱ tempo da splash (3 segundos)
            Timer timer = new Timer(80000, e -> {

                splash.dispose(); // fecha splash

                // 🔑 abre login
                new Tela_Auth().setVisible(true);
            });

            timer.setRepeats(false); // 🔥 executa só uma vez
            timer.start();
        });
    }
}