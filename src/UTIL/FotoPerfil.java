
package UTIL;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import javax.swing.JLabel;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;

public class FotoPerfil extends JLabel {
    private BufferedImage imagem;

    public FotoPerfil() {
        setPreferredSize(new Dimension(150, 150));
        setOpaque(false);
    }

    public void setImagem(byte[] imgBytes) {
        try {
            if (imgBytes != null && imgBytes.length > 0) {
                imagem = ImageIO.read(new ByteArrayInputStream(imgBytes));
            } else {
                imagem = null;
            }
            repaint();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (imagem == null) return;

        int largura = getWidth();
        int altura = getHeight();

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // clip arredondado
        Shape clip = new RoundRectangle2D.Double(0, 0, largura, altura, 40, 40);
        g2.setClip(clip);

        // cover (preencher o JLabel)
        int imgW = imagem.getWidth();
        int imgH = imagem.getHeight();
        double scale = Math.max((double) largura / imgW, (double) altura / imgH);

        int newW = (int) (imgW * scale);
        int newH = (int) (imgH * scale);

        int x = (largura - newW) / 2;
        int y = (altura - newH) / 2;

        g2.drawImage(imagem, x, y, newW, newH, null);
        g2.dispose();
    }
}
