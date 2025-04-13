import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class ProjetoBancada {

    public static void main(String[] args) {
        String[] entradas1 = new String[3];
        String[] entradas2 = new String[3];
        String[] entradas3 = new String[3];

        // Grupo 1 de entradas
        entradas1[0] = JOptionPane.showInputDialog(null, "1. Comprimento da bancada (cm):", "Entrada de Dados (1/3)", JOptionPane.QUESTION_MESSAGE);
        entradas1[1] = JOptionPane.showInputDialog(null, "2. Largura da bancada (cm):", "Entrada de Dados (1/3)", JOptionPane.QUESTION_MESSAGE);
        entradas1[2] = JOptionPane.showInputDialog(null, "3. Altura do roda-mão (cm):", "Entrada de Dados (1/3)", JOptionPane.QUESTION_MESSAGE);

        // Grupo 2 de entradas
        entradas2[0] = JOptionPane.showInputDialog(null, "4. Largura do roda-mão (cm):", "Entrada de Dados (2/3)", JOptionPane.QUESTION_MESSAGE);
        entradas2[1] = JOptionPane.showInputDialog(null, "5. Comprimento da cuba (cm):", "Entrada de Dados (2/3)", JOptionPane.QUESTION_MESSAGE);
        entradas2[2] = JOptionPane.showInputDialog(null, "6. Largura da cuba (cm):", "Entrada de Dados (2/3)", JOptionPane.QUESTION_MESSAGE);

        // Grupo 3 de entradas (incluindo a área seca e as opções)
        entradas3[0] = JOptionPane.showInputDialog(null, "7. Medida da área seca (cm):", "Entrada de Dados (3/3)", JOptionPane.QUESTION_MESSAGE);
        int embutidaOption = JOptionPane.showConfirmDialog(null, "8. A bancada vai ser embutida na parede?", "Opções (3/3)", JOptionPane.YES_NO_OPTION);
        int centralizadaOption = JOptionPane.showConfirmDialog(null, "9. A cuba é centralizada na bancada?", "Opções (3/3)", JOptionPane.YES_NO_OPTION);

        try {
            int length = Integer.parseInt(entradas1[0]);
            int width = Integer.parseInt(entradas1[1]);
            int rodaMaoAltura = Integer.parseInt(entradas1[2]);
            int rodaMaoLargura = Integer.parseInt(entradas2[0]);
            int sinkLength = Integer.parseInt(entradas2[1]);
            int sinkWidth = Integer.parseInt(entradas2[2]);
            int dryAreaLength = Integer.parseInt(entradas3[0]);
            boolean embutida = (embutidaOption == JOptionPane.YES_OPTION);
            boolean centralizada = (centralizadaOption == JOptionPane.YES_OPTION);

            JFrame frame = new JFrame("Desenho da Bancada de Cozinha");
            ProjetoPntec panel = new ProjetoPntec(length, width, sinkLength, sinkWidth, dryAreaLength, centralizada, embutida, rodaMaoLargura, rodaMaoAltura);
            frame.getContentPane().add(panel);
            frame.setSize(1000, 800);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

            panel.saveImage("ordem_servico.png");

            gerarOrdemServico(length, width, sinkLength, sinkWidth, dryAreaLength, embutida, centralizada, rodaMaoAltura, rodaMaoLargura, "ordem_servico.png");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro ao converter as entradas para números. Por favor, tente novamente.");
        }
    }

    public static void gerarOrdemServico(int length, int width, int sinkLength, int sinkWidth, int dryAreaLength, boolean embutida, boolean centralizada, int rodaMaoAltura, int rodaMaoLargura, String imagePath) {
        JFrame osFrame = new JFrame("Ordem de Serviço");
        osFrame.setSize(1200, 1000);
        osFrame.setLayout(new BorderLayout());

        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        JTextArea textArea1 = new JTextArea();
        textArea1.setText("INFORMAÇÕES DA BANCADA:\n" +
                "Comprimento: " + length + " cm\n" +
                "Largura: " + width + " cm\n" +
                "Roda-mão - Altura: " + rodaMaoAltura + " cm, Largura: " + rodaMaoLargura + " cm\n" +
                "Embutida na parede: " + (embutida ? "Sim" : "Não") + "\n" +
                "CUBA:\n" +
                "Comprimento: " + sinkLength + " cm\n" +
                "Largura: " + sinkWidth + " cm\n" +
                "Centralizada: " + (centralizada ? "Sim" : "Não") + "\n" +
                "ÁREA SECA:\n" +
                "Comprimento: " + dryAreaLength + " cm\n" +
                "MATERIAL E STATUS:\n" +
                "Material: Mármore\n" +
                "Status: Em produção\n");
        textArea1.setEditable(false);
        infoPanel.add(new JScrollPane(textArea1));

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

        osFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        osFrame.setVisible(true);
    }
}