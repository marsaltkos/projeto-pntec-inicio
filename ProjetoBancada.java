import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class ProjetoBancada {

    public static void main(String[] args) {
        int length = Integer.parseInt(JOptionPane.showInputDialog("Digite o comprimento da bancada de cozinha (cm):"));
        int width = Integer.parseInt(JOptionPane.showInputDialog("Digite a largura da bancada de cozinha (cm):"));
        int sinkLength = Integer.parseInt(JOptionPane.showInputDialog("Digite o comprimento da cuba (cm):"));
        int sinkWidth = Integer.parseInt(JOptionPane.showInputDialog("Digite a largura da cuba (cm):"));
        int dryAreaLength = Integer.parseInt(JOptionPane.showInputDialog("Digite a medida da área seca (cm):"));
        int embutidaOption = JOptionPane.showConfirmDialog(null, "A bancada vai ser embutida na parede?", "Bancada Embutida", JOptionPane.YES_NO_OPTION);
        boolean embutida = (embutidaOption == JOptionPane.YES_OPTION);
        int centralizadaOption = JOptionPane.showConfirmDialog(null, "A cuba é centralizada na bancada?", "Cuba Centralizada", JOptionPane.YES_NO_OPTION);
        boolean centralizada = (centralizadaOption == JOptionPane.YES_OPTION);

        JFrame frame = new JFrame("Desenho da Bancada de Cozinha");
        ProjetoPntec panel = new ProjetoPntec(length, width, sinkLength, sinkWidth, dryAreaLength, embutida, centralizada);
        frame.add(panel);
        frame.setSize(1000, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        panel.saveImage("ordem_servico.png");

        gerarOrdemServico(length, width, sinkLength, sinkWidth, dryAreaLength, embutida, centralizada, "ordem_servico.png");
    }

    public static void gerarOrdemServico(int length, int width, int sinkLength, int sinkWidth, int dryAreaLength, boolean embutida, boolean centralizada, String imagePath) {
        JFrame osFrame = new JFrame("Ordem de Serviço");
        osFrame.setSize(1200, 1000);
        osFrame.setLayout(new BorderLayout());

        JPanel infoPanel = new JPanel(new GridLayout(1, 2));
        JTextArea textArea1 = new JTextArea();
        textArea1.setText("Dimensões da bancada de cozinha:\n" +
                "Comprimento: " + length + " cm\n" +
                "Largura: " + width + " cm\n" +
                "Dimensões da cuba:\n" +
                "Comprimento: " + sinkLength + " cm\n" +
                "Largura: " + sinkWidth + " cm\n");
        textArea1.setEditable(false);
        infoPanel.add(new JScrollPane(textArea1));

        JTextArea textArea2 = new JTextArea();
        textArea2.setText("Dimensões da área seca:\n" +
                "Comprimento: " + dryAreaLength + " cm\n" +
                "Material: Mármore\n" +
                "Status: Em produção\n" +
                "Bancada embutida: " + (embutida ? "Sim" : "Não") + "\n" +
                "Cuba centralizada: " + (centralizada ? "Sim" : "Não") + "\n");
        textArea2.setEditable(false);
        infoPanel.add(new JScrollPane(textArea2));

        osFrame.add(infoPanel, BorderLayout.NORTH);

        // Adiciona a imagem
        try {
            BufferedImage image = ImageIO.read(new File(imagePath));
            JLabel imageLabel = new JLabel(new ImageIcon(image));
            JScrollPane scrollPane = new JScrollPane(imageLabel);
            osFrame.add(scrollPane, BorderLayout.CENTER);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao carregar a imagem: " + e.getMessage());
        }

        osFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        osFrame.setVisible(true);
    }
}
