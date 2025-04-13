import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class ProjetoPntec extends JPanel {
    private int length, width, sinkLength, sinkWidth, dryAreaLength;
    private boolean centralizada, temRodaMao;
    private int rodaMaoWidth, rodaMaoHeight;

    public ProjetoPntec(int length, int width, int sinkLength, int sinkWidth,
                        int dryAreaLength, boolean centralizada, boolean temRodaMao,
                        int rodaMaoWidth, int rodaMaoHeight) {
        this.length = length;
        this.width = width;
        this.sinkLength = sinkLength;
        this.sinkWidth = sinkWidth;
        this.dryAreaLength = dryAreaLength;
        this.centralizada = centralizada;
        this.temRodaMao = temRodaMao;
        this.rodaMaoWidth = rodaMaoWidth;
        this.rodaMaoHeight = rodaMaoHeight;

        setPreferredSize(new Dimension(1000, 800));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo branco
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, getWidth(), getHeight());

        double scale = 2.0;
        int panelWidth = (int) (length * scale);
        int panelHeight = (int) (width * scale);

        int extraTop = (int) (rodaMaoHeight * scale + 40); // espaço para o roda-mão e cotas

        int offsetX = (getWidth() - panelWidth) / 2;
        int offsetY = (getHeight() - (panelHeight + extraTop)) / 2 + extraTop;

        // Linha sólida padrão
        g2.setStroke(new BasicStroke(1));
        g2.setColor(Color.BLACK);

        // Bancada (agora branca)
        g2.setColor(Color.WHITE);
        g2.fillRect(offsetX, offsetY, panelWidth, panelHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(offsetX, offsetY, panelWidth, panelHeight);

        // Cuba (agora branca)
        int sinkX = centralizada ? offsetX + (int) ((length - sinkLength) / 2 * scale) : offsetX + (int)(20 * scale); // Adicionado pequeno offset se não centralizada
        int sinkY = offsetY + (int) ((width - sinkWidth) / 2 * scale);
        int sinkW = (int) (sinkLength * scale);
        int sinkH = (int) (sinkWidth * scale);

        g2.setColor(Color.WHITE);
        g2.fillRect(sinkX, sinkY, sinkW, sinkH);
        g2.setColor(Color.BLACK);
        g2.drawRect(sinkX, sinkY, sinkW, sinkH);

        // Linha da área seca (agora preta)
        int dryAreaPx = (int) (dryAreaLength * scale);
        g2.setStroke(new BasicStroke(2)); // Linha um pouco mais grossa para destacar
        g2.setColor(Color.BLACK);
        g2.drawLine(offsetX + dryAreaPx, offsetY, offsetX + dryAreaPx, offsetY + panelHeight);
        g2.setStroke(new BasicStroke(1)); // Restaura a espessura da linha

        // ---------------- RODA-MÃO SUPERIOR --------------------
        int rodaMaoWidthPx = panelWidth;
        int rodaMaoHeightPx = (int) (rodaMaoHeight * scale);

        int rodaX = offsetX;
        int rodaY = offsetY - rodaMaoHeightPx - 20;

        g2.setColor(Color.WHITE); // Roda-mão também branco
        g2.fillRect(rodaX, rodaY, rodaMaoWidthPx, rodaMaoHeightPx);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1));
        g2.drawRect(rodaX, rodaY, rodaMaoWidthPx, rodaMaoHeightPx);

        // Cotas roda-mão
        Stroke dashed = new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{5}, 0);
        g2.setStroke(dashed);
        g2.setColor(Color.RED);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));

        int yCotaLargura = rodaY - 15;
        g2.drawLine(rodaX, yCotaLargura, rodaX + rodaMaoWidthPx, yCotaLargura);
        g2.drawLine(rodaX, yCotaLargura - 5, rodaX, yCotaLargura + 5);
        g2.drawLine(rodaX + rodaMaoWidthPx, yCotaLargura - 5, rodaX + rodaMaoWidthPx, yCotaLargura + 5);
        g2.drawString(rodaMaoWidth + " cm", rodaX + rodaMaoWidthPx / 2 - 20, yCotaLargura - 5);

        int xCotaAltura = rodaX - 25;
        g2.drawLine(xCotaAltura, rodaY, xCotaAltura, rodaY + rodaMaoHeightPx);
        g2.drawLine(xCotaAltura - 5, rodaY, xCotaAltura + 5, rodaY);
        g2.drawLine(xCotaAltura - 5, rodaY + rodaMaoHeightPx, xCotaAltura + 5, rodaY + rodaMaoHeightPx);
        g2.drawString(rodaMaoHeight + " cm", xCotaAltura - 45, rodaY + rodaMaoHeightPx / 2 + 5);

        // Cotas da área seca
        int yCotaAreaSeca = offsetY + panelHeight + 20;
        g2.drawLine(offsetX, yCotaAreaSeca, offsetX + dryAreaPx, yCotaAreaSeca);
        g2.drawLine(offsetX, yCotaAreaSeca - 5, offsetX, yCotaAreaSeca + 5);
        g2.drawLine(offsetX + dryAreaPx, yCotaAreaSeca - 5, offsetX + dryAreaPx, yCotaAreaSeca + 5);
        g2.drawString(dryAreaLength + " cm", offsetX + dryAreaPx / 2 - 15, yCotaAreaSeca - 5);

        // Cota comprimento total
        int yCotaTotal = yCotaAreaSeca + 30;
        g2.drawLine(offsetX, yCotaTotal, offsetX + panelWidth, yCotaTotal);
        g2.drawLine(offsetX, yCotaTotal - 5, offsetX, yCotaTotal + 5);
        g2.drawLine(offsetX + panelWidth, yCotaTotal - 5, offsetX + panelWidth, yCotaTotal + 5);
        g2.drawString(length + " cm", offsetX + panelWidth / 2 - 20, yCotaTotal - 5);

        // Cota largura bancada
        g2.drawLine(offsetX - 20, offsetY, offsetX - 20, offsetY + panelHeight);
        g2.drawLine(offsetX - 25, offsetY, offsetX - 15, offsetY);
        g2.drawLine(offsetX - 25, offsetY + panelHeight, offsetX - 15, offsetY + panelHeight);
        g2.drawString(width + " cm", offsetX - 50, offsetY + panelHeight / 2 + 5);

        // Cotas da cuba
        g2.drawLine(sinkX, sinkY + sinkH + 10, sinkX + sinkW, sinkY + sinkH + 10);
        g2.drawLine(sinkX, sinkY + sinkH + 5, sinkX, sinkY + sinkH + 15);
        g2.drawLine(sinkX + sinkW, sinkY + sinkH + 5, sinkX + sinkW, sinkY + sinkH + 15);
        g2.drawString(sinkLength + " cm", sinkX + sinkW / 2 - 15, sinkY + sinkH + 25);

        g2.drawLine(sinkX - 10, sinkY, sinkX - 10, sinkY + sinkH);
        g2.drawLine(sinkX - 15, sinkY, sinkX - 5, sinkY);
        g2.drawLine(sinkX - 15, sinkY + sinkH, sinkX - 5, sinkY + sinkH);
        g2.drawString(sinkWidth + " cm", sinkX - 50, sinkY + sinkH / 2 + 5);
    }

    public void saveImage(String filename) {
        double scale = 2.0;
        int panelWidth = (int) (length * scale);
        int panelHeight = (int) (width * scale);
        int extraTop = (int) (rodaMaoHeight * scale + 50);
        int extraBottom = 50; // Espaço extra na parte inferior para garantir que todas as cotas apareçam

        int imageHeight = panelHeight + extraTop + extraBottom;
        int imageWidth = Math.max(panelWidth + 100, 800);

        BufferedImage image = new BufferedImage(imageWidth, imageHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo branco
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, image.getWidth(), image.getHeight());

        // Centralizar o desenho na imagem
        int offsetX = (imageWidth - panelWidth) / 2;
        int offsetY = 40 + (extraTop - 40 - (int)(rodaMaoHeight * scale)) + (imageHeight - (panelHeight + extraTop + extraBottom)) / 2;
        g2.translate(offsetX, offsetY);

        // Desenha o componente no Graphics2D da imagem
        paintComponent(g2);

        g2.dispose();

        try {
            ImageIO.write(image, "png", new File(filename));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}