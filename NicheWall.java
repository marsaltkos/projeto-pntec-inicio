import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class NicheWall {
    public static void main(String[] args) {
        String widthInput = JOptionPane.showInputDialog(null, "Digite a largura do nicho (cm):", "Entrada de Dados", JOptionPane.QUESTION_MESSAGE);
        String heightInput = JOptionPane.showInputDialog(null, "Digite a altura do nicho (cm):", "Entrada de Dados", JOptionPane.QUESTION_MESSAGE);
        String depthInput = JOptionPane.showInputDialog(null, "Digite a profundidade do nicho (cm):", "Entrada de Dados", JOptionPane.QUESTION_MESSAGE);
        int borderOption = JOptionPane.showConfirmDialog(null, "O nicho terá borda?", "Opções", JOptionPane.YES_NO_OPTION);
        String borderWidthInput = "0";
        if (borderOption == JOptionPane.YES_OPTION) {
            borderWidthInput = JOptionPane.showInputDialog(null, "Digite a largura da borda (cm):", "Entrada de Dados", JOptionPane.QUESTION_MESSAGE);
        }

        try {
            int width = Integer.parseInt(widthInput);
            int height = Integer.parseInt(heightInput);
            int depth = Integer.parseInt(depthInput);
            int borderWidth = Integer.parseInt(borderWidthInput);

            JFrame frame = new JFrame("Desenho do Niche de Parede");
            NichePanel panel = new NichePanel(width, height, depth, borderWidth, borderOption == JOptionPane.YES_OPTION);
            frame.getContentPane().add(panel);
            frame.setSize(6000, 4500); // Aumenta o tamanho da janela
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
            panel.saveImage("niche_wall.png");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro ao converter as entradas para números. Por favor, tente novamente.");
        }
    }
}

class NichePanel extends JPanel {
    private int width, height, depth, borderWidth;
    private boolean hasBorder;

    public NichePanel(int width, int height, int depth, int borderWidth, boolean hasBorder) {
        this.width = width * 5; // Aumenta o tamanho em 5 vezes
        this.height = height * 5; // Aumenta o tamanho em 5 vezes
        this.depth = depth * 5; // Aumenta o tamanho em 5 vezes
        this.borderWidth = borderWidth * 5; // Aumenta o tamanho da borda em 5 vezes
        this.hasBorder = hasBorder;
        setPreferredSize(new Dimension(6000, 4500)); // Ajusta o tamanho preferido
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    
        // Fundo branco
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, getWidth(), getHeight());
    
        // Centraliza o desenho
        int offsetX = (getWidth() - width) / 2;
        int offsetY = (getHeight() - height) / 2;
    
        // Desenha o nicho
        g2.setColor(Color.WHITE);
        g2.fillRect(offsetX, offsetY, width, height);
        g2.setColor(Color.BLACK);
        g2.drawRect(offsetX, offsetY, width, height);
    
        // Desenha a borda se necessário
        if (hasBorder) {
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(1)); // Linha fina para a borda
            g2.drawRect(offsetX - borderWidth, offsetY - borderWidth, width + 2 * borderWidth, height + 2 * borderWidth);
    
            // Adiciona as cotas da largura da borda
            g2.setStroke(new BasicStroke(1));
            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.PLAIN, 12));
            g2.drawLine(offsetX - borderWidth, offsetY - borderWidth - 20, offsetX - borderWidth + borderWidth, offsetY - borderWidth - 20);
            g2.drawLine(offsetX - borderWidth, offsetY - borderWidth - 25, offsetX - borderWidth, offsetY - borderWidth - 15);
            g2.drawLine(offsetX - borderWidth + borderWidth, offsetY - borderWidth - 25, offsetX - borderWidth + borderWidth, offsetY - borderWidth - 15);
            g2.drawString(borderWidth / 5 + " cm", offsetX - borderWidth + borderWidth / 2 - 20, offsetY - borderWidth - 30);
        }
    
        // Adiciona as cotas
        g2.setStroke(new BasicStroke(1));
        g2.setColor(Color.RED);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.drawLine(offsetX, offsetY - 20 - borderWidth, offsetX + width, offsetY - 20 - borderWidth);
        g2.drawLine(offsetX, offsetY - 25 - borderWidth, offsetX, offsetY - 15 - borderWidth);
        g2.drawLine(offsetX + width, offsetY - 25 - borderWidth, offsetX + width, offsetY - 15 - borderWidth);
        g2.drawString((width / 5) + " cm", offsetX + width / 2 - 20, offsetY - 30 - borderWidth);
        g2.drawLine(offsetX - 20 - borderWidth, offsetY, offsetX - 20 - borderWidth, offsetY + height);
        g2.drawLine(offsetX - 25 - borderWidth, offsetY, offsetX - 15 - borderWidth, offsetY);
        g2.drawLine(offsetX - 25 - borderWidth, offsetY + height, offsetX - 15 - borderWidth, offsetY + height);
        g2.drawString((height / 5) + " cm", offsetX - 50 - borderWidth, offsetY + height / 2 + 5);
    
        // Desenha o losango da profundidade
        int losangoOffsetX = offsetX + width + 50; // Espaço entre os desenhos
        int losangoOffsetY = offsetY; // Alinha a altura com o desenho principal
        g2.setColor(Color.BLACK);
        g2.drawRect(losangoOffsetX, losangoOffsetY, depth, height);
    
        // Adiciona as cotas da profundidade
        g2.setStroke(new BasicStroke(1));
        g2.setColor(Color.RED);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.drawLine(losangoOffsetX, losangoOffsetY - 20, losangoOffsetX + depth, losangoOffsetY - 20);
        g2.drawLine(losangoOffsetX, losangoOffsetY - 25, losangoOffsetX, losangoOffsetY - 15);
        g2.drawLine(losangoOffsetX + depth, losangoOffsetY - 25, losangoOffsetX + depth, losangoOffsetY - 15);
        g2.drawString((depth / 5) + " cm", losangoOffsetX + depth / 2 - 20, losangoOffsetY - 30);
    
        // Desenha o novo losango no eixo do losango da profundidade
        int newLosangoOffsetX = losangoOffsetX + depth; // Alinha com o losango da profundidade
        int newLosangoOffsetY = losangoOffsetY + (height - (height + 2 * borderWidth)) / 2; // Centraliza verticalmente
        g2.setColor(Color.BLACK); // Define a cor da linha como azul (ou qualquer outra cor desejada)
        g2.drawRect(newLosangoOffsetX, newLosangoOffsetY, borderWidth, height + 2 * borderWidth);
    }
    
    public void saveImage(String filename) {
        BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        paintComponent(g2);
        g2.dispose();
        try {
            ImageIO.write(image, "png", new File(filename));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
