import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ProjetoPntec extends JPanel {
    private int length, width, sinkLength, sinkWidth, dryAreaLength;
    private boolean embutida, centralizada;

    public ProjetoPntec(int length, int width, int sinkLength, int sinkWidth, int dryAreaLength, boolean embutida, boolean centralizada) {
        this.length = length;
        this.width = width;
        this.sinkLength = sinkLength;
        this.sinkWidth = sinkWidth;
        this.dryAreaLength = dryAreaLength;
        this.embutida = embutida;
        this.centralizada = centralizada;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        double scale = 2.0;
        int offsetX = 50;
        int offsetY = 50;

        int panelWidth = (int) (length * scale);
        int panelHeight = (int) (width * scale);

        // Bancada
        g2.setColor(Color.LIGHT_GRAY);
        g2.fillRect(offsetX, offsetY, panelWidth, panelHeight);

        g2.setColor(Color.BLACK);
        g2.drawRect(offsetX, offsetY, panelWidth, panelHeight);

        // Cuba
        int sinkX = centralizada ? offsetX + (int) ((length - sinkLength) / 2 * scale) : offsetX + 10;
        int sinkY = offsetY + (int) ((width - sinkWidth) / 2 * scale);
        int sinkW = (int) (sinkLength * scale);
        int sinkH = (int) (sinkWidth * scale);

        g2.setColor(Color.BLUE);
        g2.fillRect(sinkX, sinkY, sinkW, sinkH);
        g2.setColor(Color.BLACK);
        g2.drawRect(sinkX, sinkY, sinkW, sinkH);

        // Estilo das linhas de cota
        Stroke dashed = new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                0, new float[]{5}, 0);
        g2.setStroke(dashed);
        g2.setColor(Color.RED);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));

        // Cotas da bancada
        g2.drawLine(offsetX, offsetY + panelHeight + 20, offsetX + panelWidth, offsetY + panelHeight + 20);
        g2.drawLine(offsetX, offsetY + panelHeight + 15, offsetX, offsetY + panelHeight + 25);
        g2.drawLine(offsetX + panelWidth, offsetY + panelHeight + 15, offsetX + panelWidth, offsetY + panelHeight + 25);
        g2.drawString(length + " cm", offsetX + panelWidth / 2 - 15, offsetY + panelHeight + 35);

        g2.drawLine(offsetX - 20, offsetY, offsetX - 20, offsetY + panelHeight);
        g2.drawLine(offsetX - 25, offsetY, offsetX - 15, offsetY);
        g2.drawLine(offsetX - 25, offsetY + panelHeight, offsetX - 15, offsetY + panelHeight);
        g2.drawString(width + " cm", offsetX - 40, offsetY + panelHeight / 2 + 5);

        // Cotas da cuba
        g2.drawLine(sinkX, sinkY + sinkH + 10, sinkX + sinkW, sinkY + sinkH + 10);
        g2.drawLine(sinkX, sinkY + sinkH + 5, sinkX, sinkY + sinkH + 15);
        g2.drawLine(sinkX + sinkW, sinkY + sinkH + 5, sinkX + sinkW, sinkY + sinkH + 15);
        g2.drawString(sinkLength + " cm", sinkX + sinkW / 2 - 10, sinkY + sinkH + 25);

        g2.drawLine(sinkX - 10, sinkY, sinkX - 10, sinkY + sinkH);
        g2.drawLine(sinkX - 15, sinkY, sinkX - 5, sinkY);
        g2.drawLine(sinkX - 15, sinkY + sinkH, sinkX - 5, sinkY + sinkH);
        g2.drawString(sinkWidth + " cm", sinkX - 35, sinkY + sinkH / 2 + 5);
    }

    public void saveImage(String filename) {
        BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        paint(g2);
        g2.dispose();

        try {
            ImageIO.write(image, "png", new File(filename));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
