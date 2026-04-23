package UTIL;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;


import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class ManipularImagem {

    // 🔥 Redimensionamento simples (SEM HQ)
    public static BufferedImage redimensionarSimples(BufferedImage img, int largura, int altura) {

        Image imgRedimensionada = img.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);

        BufferedImage novaImagem = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_RGB);

        Graphics g = novaImagem.getGraphics();
        g.drawImage(imgRedimensionada, 0, 0, null);
        g.dispose();

        return novaImagem;
    }

    // 🔥 Redimensionamento proporcional (mantém proporção)
    public static BufferedImage redimensionarProporcional(BufferedImage img, int maxW, int maxH) {

        int imgW = img.getWidth();
        int imgH = img.getHeight();

        double scale = Math.min((double) maxW / imgW, (double) maxH / imgH);

        int newW = (int) (imgW * scale);
        int newH = (int) (imgH * scale);

        return redimensionarSimples(img, newW, newH);
    }

    // 🔥 Exibir imagem no JLabel
    public static void exibirImagemLabel(byte[] bytes, JLabel label) {

        if (bytes == null) {
            label.setIcon(null);
            return;
        }

        try {
            BufferedImage img = ImageIO.read(new ByteArrayInputStream(bytes));

            int largura = label.getWidth();
            int altura = label.getHeight();

            // 🔥 fallback caso ainda não tenha tamanho
            if (largura <= 0) largura = 180;
            if (altura <= 0) altura = 180;

            BufferedImage imgFinal = redimensionarProporcional(img, largura, altura);

            label.setIcon(new ImageIcon(imgFinal));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 Converter imagem para bytes (salvar no banco)
    public static byte[] getImgBytes(BufferedImage image) throws IOException {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        // 🔥 usar JPG (leve) ou PNG (melhor qualidade)
        ImageIO.write(image, "jpg", baos);

        baos.flush();
        byte[] bytes = baos.toByteArray();
        baos.close();

        return bytes;
    }
}

