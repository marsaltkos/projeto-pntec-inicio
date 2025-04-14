import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class PecasDiversas {
    public static void main(String[] args) {
        String[] options = {"Soleira", "Baguete", "Peitoril"};
        String choice = (String) JOptionPane.showInputDialog(null, "Escolha o tipo:", "Menu", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        String lengthInput = JOptionPane.showInputDialog(null, "Digite o comprimento (cm):", "Entrada de Dados", JOptionPane.QUESTION_MESSAGE);
        String widthInput = JOptionPane.showInputDialog(null, "Digite a largura (cm):", "Entrada de Dados", JOptionPane.QUESTION_MESSAGE);

        int finishOption = JOptionPane.showConfirmDialog(null, "A peça terá acabamento?", "Opções", JOptionPane.YES_NO_OPTION);
        String finishSide = "";
        if (finishOption == JOptionPane.YES_OPTION) {
            Object[] sideOptions = {"Comprimento", "Largura", "Ambos"};
            finishSide = (String) JOptionPane.showInputDialog(null, "Escolha o(s) lado(s) do acabamento:", "Opções", JOptionPane.QUESTION_MESSAGE, null, sideOptions, sideOptions[0]);
        }

        String quantityInput = JOptionPane.showInputDialog(null, "Digite o número de peças:", "Entrada de Dados", JOptionPane.QUESTION_MESSAGE);

        try {
            int length = Integer.parseInt(lengthInput);
            int width = Integer.parseInt(widthInput);
            int quantity = Integer.parseInt(quantityInput);

            JFrame frame = new JFrame("Desenho de " + choice);
            PecasPanel panel = new PecasPanel(length, width, quantity, choice, finishOption == JOptionPane.YES_OPTION, finishSide);
            frame.getContentPane().add(panel);
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
            panel.saveImage(choice.toLowerCase() + "_drawing.png");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro ao converter as entradas para números. Por favor, tente novamente.");
        }
    }
}

class PecasPanel extends JPanel {
    private int length, width, quantity;
    private String choice, finishSide;
    private boolean hasFinish;

    public PecasPanel(int length, int width, int quantity, String choice, boolean hasFinish, String finishSide) {
        this.length = length * 5;
        this.width = width * 5;
        this.quantity = quantity;
        this.choice = choice;
        this.hasFinish = hasFinish;
        this.finishSide = finishSide;
        setPreferredSize(new Dimension(800, 600));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, getWidth(), getHeight());

        int margem = 50;
        int offsetX = Math.max((getWidth() - length) / 2, margem);
        int offsetY = Math.max((getHeight() - width) / 2, margem);

        g2.setColor(Color.BLACK);
        g2.drawRect(offsetX, offsetY, length, width);

        // Cotas horizontais
        g2.setColor(Color.RED);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        int alturaCota = 40;  // nova distância vertical da cota em relação ao topo da peça
        g2.drawLine(offsetX, offsetY - alturaCota, offsetX + length, offsetY - alturaCota);
        g2.drawLine(offsetX, offsetY - alturaCota - 5, offsetX, offsetY - alturaCota + 5);
        g2.drawLine(offsetX + length, offsetY - alturaCota - 5, offsetX + length, offsetY - alturaCota + 5);
        g2.drawString((length / 5) + " cm", offsetX + length / 2 - 20, offsetY - alturaCota - 10);
        

        // Cotas verticais
        g2.drawLine(offsetX - 40, offsetY, offsetX - 40, offsetY + width);
        g2.drawLine(offsetX - 45, offsetY, offsetX - 35, offsetY);
        g2.drawLine(offsetX - 45, offsetY + width, offsetX - 35, offsetY + width);
        String larguraTexto = (width / 5) + " cm";
        int textoLargura = g2.getFontMetrics().stringWidth(larguraTexto);
        g2.drawString(larguraTexto, offsetX - 40 - textoLargura - 10, offsetY + width / 2 + 5);

        // Legenda
        g2.setColor(Color.DARK_GRAY);
        g2.drawRect(offsetX, offsetY + width + 40, 250, 60);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.drawString("Tipo: " + choice, offsetX + 10, offsetY + width + 60);
        g2.drawString("Quantidade: " + quantity, offsetX + 10, offsetY + width + 80);

        // Acabamento
        if (hasFinish) {
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            FontMetrics fm = g2.getFontMetrics();
            int fWidth = fm.stringWidth("FS");
            int fHeight = fm.getAscent();

            if ("Comprimento".equals(finishSide) || "Ambos".equals(finishSide)) {
                int x = offsetX + (length - fWidth) / 2;
                int y = offsetY - 10;
                g2.drawString("FS", x, y);
            }

            if ("Largura".equals(finishSide) || "Ambos".equals(finishSide)) {
                int x = offsetX - fWidth - 10;
                int y = offsetY + (width + fHeight) / 2 - 5;
                g2.drawString("FS", x, y);
            }
        }
    }

    public void saveImage(String filename) {
        int imgWidth = 1600;
        int imgHeight = 1200;
        BufferedImage image = new BufferedImage(imgWidth, imgHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        this.setSize(imgWidth, imgHeight);
        this.paint(g2);
        g2.dispose();
        try {
            ImageIO.write(image, "png", new File(filename));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
