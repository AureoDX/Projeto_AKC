import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class PDFUploadViewer extends JFrame {

    private JTextField txtCaminho;
    private File arquivoSelecionado;

    public PDFUploadViewer() {

        setTitle("Upload e Visualização de PDF");
        setSize(500, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JPanel painel = new JPanel();
        painel.setLayout(new GridBagLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        // Campo de texto
        txtCaminho = new JTextField(25);
        txtCaminho.setEditable(false);

        // Botão escolher
        JButton btnEscolher = new JButton("Selecionar PDF");
        btnEscolher.addActionListener(e -> escolherPDF());

        // Botão abrir
        JButton btnAbrir = new JButton("Abrir PDF");
        btnAbrir.addActionListener(e -> abrirPDF());

        gbc.gridx = 0;
        gbc.gridy = 0;
        painel.add(txtCaminho, gbc);

        gbc.gridx = 1;
        painel.add(btnEscolher, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        painel.add(btnAbrir, gbc);

        add(painel, BorderLayout.CENTER);
    }

    // ===== Escolher PDF =====
    private void escolherPDF() {

        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Arquivos PDF", "pdf"));

        int resultado = chooser.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {

            arquivoSelecionado = chooser.getSelectedFile();

            txtCaminho.setText(arquivoSelecionado.getName());
        }
    }

    // ===== Abrir PDF =====
    private void abrirPDF() {

        if (arquivoSelecionado != null && arquivoSelecionado.exists()) {

            try {
                Desktop.getDesktop().open(arquivoSelecionado);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao abrir PDF!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

        } else {
            JOptionPane.showMessageDialog(this,
                    "Nenhum PDF selecionado!",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PDFUploadViewer().setVisible(true);
        });
    }
}
