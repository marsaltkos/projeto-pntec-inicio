import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class DesenhoPecaEscada extends JPanel {
    private final double alturaTotal;
    private final double larguraEscada;
    private final double alturaEspelho = 18.0;
    private final double profundidadePisada;
    private final int numeroDegraus;

    public DesenhoPecaEscada(double alturaTotal, double larguraEscada) {
        this.alturaTotal = alturaTotal;
        this.larguraEscada = larguraEscada;
        this.numeroDegraus = (int) Math.round(alturaTotal / alturaEspelho);
        this.profundidadePisada = 63 - (2 * alturaEspelho);
        setPreferredSize(new Dimension(800, 400));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setFont(new Font("Arial", Font.PLAIN, 12));

        double escala = 2.5;

        // Retângulo da Pisada
        int pisadaX = 100;
        int pisadaY = 50;
        int pisadaLargura = (int)(larguraEscada * escala);
        int pisadaProfundidade = (int)(profundidadePisada * escala);

        g2.setColor(new Color(173, 216, 230)); // azul claro
        g2.fillRect(pisadaX, pisadaY, pisadaLargura, pisadaProfundidade);
        g2.setColor(Color.BLACK);
        g2.drawRect(pisadaX, pisadaY, pisadaLargura, pisadaProfundidade);

        // Cota horizontal (largura da pisada)
        int cotaYHorizontal = pisadaY + pisadaProfundidade + 20;
        g2.drawLine(pisadaX, cotaYHorizontal, pisadaX + pisadaLargura, cotaYHorizontal);
        g2.drawLine(pisadaX, cotaYHorizontal - 5, pisadaX, cotaYHorizontal + 5);
        g2.drawLine(pisadaX + pisadaLargura, cotaYHorizontal - 5, pisadaX + pisadaLargura, cotaYHorizontal + 5);
        g2.drawString(String.format("%.0f cm", larguraEscada), pisadaX + pisadaLargura / 2 - 15, cotaYHorizontal - 5);

        // Cota vertical (profundidade) - ROTACIONADA
        int cotaXVertical = pisadaX - 25;
        g2.drawLine(cotaXVertical, pisadaY, cotaXVertical, pisadaY + pisadaProfundidade);
        g2.drawLine(cotaXVertical - 5, pisadaY, cotaXVertical + 5, pisadaY);
        g2.drawLine(cotaXVertical - 5, pisadaY + pisadaProfundidade, cotaXVertical + 5, pisadaY + pisadaProfundidade);

        String textoProfundidade = String.format("%.1f cm", profundidadePisada);
        AffineTransform originalTransform = g2.getTransform();
        AffineTransform rotateTransform = new AffineTransform();
        rotateTransform.rotate(-Math.PI / 2);
        g2.setTransform(rotateTransform);
        g2.drawString(textoProfundidade, -pisadaY - pisadaProfundidade / 2 - 15, cotaXVertical - 35);
        g2.setTransform(originalTransform);

        // Quantidade de Pisadas
        g2.drawString("Quantidade: " + numeroDegraus + " Pisadas", pisadaX, pisadaY + pisadaProfundidade + 50);

        // Retângulo do Espelho
        int espelhoX = 100;
        int espelhoY = pisadaY + pisadaProfundidade + 100;
        int espelhoLargura = (int)(larguraEscada * escala);
        int espelhoAltura = (int)(alturaEspelho * escala);

        g2.setColor(new Color(255, 182, 193)); // rosa claro
        g2.fillRect(espelhoX, espelhoY, espelhoLargura, espelhoAltura);
        g2.setColor(Color.BLACK);
        g2.drawRect(espelhoX, espelhoY, espelhoLargura, espelhoAltura);

        // Cota horizontal (largura do espelho)
        int cotaYEspelho = espelhoY + espelhoAltura + 20;
        g2.drawLine(espelhoX, cotaYEspelho, espelhoX + espelhoLargura, cotaYEspelho);
        g2.drawLine(espelhoX, cotaYEspelho - 5, espelhoX, cotaYEspelho + 5);
        g2.drawLine(espelhoX + espelhoLargura, cotaYEspelho - 5, espelhoX + espelhoLargura, cotaYEspelho + 5);
        g2.drawString(String.format("%.0f cm", larguraEscada), espelhoX + espelhoLargura / 2 - 15, cotaYEspelho - 5);

        // Cota vertical (altura do espelho) - ROTACIONADA
        int cotaXEspelho = espelhoX - 25;
        g2.drawLine(cotaXEspelho, espelhoY, cotaXEspelho, espelhoY + espelhoAltura);
        g2.drawLine(cotaXEspelho - 5, espelhoY, cotaXEspelho + 5, espelhoY);
        g2.drawLine(cotaXEspelho - 5, espelhoY + espelhoAltura, cotaXEspelho + 5, espelhoY + espelhoAltura);

        String textoAltura = String.format("%.0f cm", alturaEspelho);
        g2.setTransform(rotateTransform);
        g2.drawString(textoAltura, -espelhoY - espelhoAltura / 2 - 15, cotaXEspelho - 35);
        g2.setTransform(originalTransform);

        // Quantidade de Espelhos
        g2.drawString("Quantidade: " + numeroDegraus + " Espelhos", espelhoX, espelhoY + espelhoAltura + 50);
    }

    public static void main(String[] args) {
        double alturaTotal = Double.parseDouble(JOptionPane.showInputDialog("Digite a altura total da escada (em cm):"));
        double largura = Double.parseDouble(JOptionPane.showInputDialog("Digite a largura da escada (em cm):"));

        JFrame frame = new JFrame("Peças da Escada - Pisada e Espelho");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(new DesenhoPecaEscada(alturaTotal, largura));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
