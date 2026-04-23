package UTIL;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.io.File;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class LabelImageUpload extends JLabel {

    private float progress = 0f;
    private boolean hovering = false;
    private Timer timer;

    private Image selectedImage;
    private Image overlayIcon;

    private final int cornerRadius = 22;
    private final int maxElevation = 4;

    public LabelImageUpload() {

        setPreferredSize(new Dimension(190, 160));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setOpaque(false);

        // Timer mais suave
        timer = new Timer(15, e -> animate());

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                hovering = true;
                timer.start();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovering = false;
                timer.start();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                chooseImage();
            }
        });
    }

    // ==============================
    // ANIMAÇÃO SUAVE E LENTA
    // ==============================
    private void animate() {

        float speed = 0.04f; // MAIS LENTO

        if (hovering) {
            progress += speed;
            if (progress >= 1f) {
                progress = 1f;
                timer.stop();
            }
        } else {
            progress -= speed;
            if (progress <= 0f) {
                progress = 0f;
                timer.stop();
            }
        }

        repaint();
    }

    // ==============================
    // ABRIR EXPLORADOR DO SISTEMA
    // ==============================
    private void chooseImage() {

        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter(
                "Imagens", "jpg", "png", "jpeg"
        ));

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            selectedImage = new ImageIcon(file.getAbsolutePath()).getImage();
            repaint();
        }
    }

    // ==============================
    // DEFINIR ÍCONE DO PROJETO
    // ==============================
    public void setOverlayIcon(ImageIcon icon) {
        if (icon != null) {
            overlayIcon = icon.getImage();
        }
        repaint();
    }

    // ==============================
    // DESENHO PROFISSIONAL
    // ==============================
    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Easing suave (SmoothStep)
        float eased = (float)(progress * progress * (3 - 2 * progress));

        int elevation = (int)(eased * maxElevation);

        // ===== SOMBRA SUAVE =====
        g2.setColor(new Color(0, 0, 0, (int)(20 * eased)));
        g2.fillRoundRect(
                6,
                12 - elevation,
                width - 12,
                height - 12,
                cornerRadius,
                cornerRadius
        );

        Shape shape = new RoundRectangle2D.Double(
                0,
                -elevation,
                width,
                height,
                cornerRadius,
                cornerRadius
        );

        g2.setClip(shape);

        // Fundo branco
        g2.setColor(Color.WHITE);
        g2.fill(shape);

        // ===== IMAGEM =====
        if (selectedImage != null) {

            Image scaled = selectedImage.getScaledInstance(
                    width,
                    height,
                    Image.SCALE_SMOOTH
            );

            g2.drawImage(scaled, 0, -elevation, null);
        }

        // ===== OVERLAY LEVE =====
        g2.setColor(new Color(0, 0, 0, (int)(40 * eased)));
        g2.fill(shape);

        // ===== ÍCONE DO PROJETO =====
        if (overlayIcon != null && progress > 0.01f) {

            int iconSize = (int)(44 + (4 * eased));

            Image scaledIcon = overlayIcon.getScaledInstance(
                    iconSize,
                    iconSize,
                    Image.SCALE_SMOOTH
            );

            int x = (width - iconSize) / 2;
            int y = (height - iconSize) / 2 - elevation;

            g2.drawImage(scaledIcon, x, y, null);
        }

        g2.setClip(null);

        // ===== BORDA MODERNA =====
        g2.setColor(new Color(230, 230, 230));
        g2.drawRoundRect(
                0,
                -elevation,
                width - 1,
                height - 1,
                cornerRadius,
                cornerRadius
        );

        g2.dispose();
    }
}