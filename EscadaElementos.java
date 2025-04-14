import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;

public class EscadaElementos {

    public static void main(String[] args) {
        try {
            double alturaTotal = Double.parseDouble(JOptionPane.showInputDialog(null, "Informe a altura entre pisos (em cm):"));
            double larguraPisada = Double.parseDouble(JOptionPane.showInputDialog(null, "Informe o comprimento da pisada (em cm):"));
            double larguraEscada = Double.parseDouble(JOptionPane.showInputDialog(null, "Informe a largura da escada (em cm):"));
            int temPatamar = JOptionPane.showConfirmDialog(null, "A escada terá patamar intermediário?", "Patamar", JOptionPane.YES_NO_OPTION);
            boolean comPatamar = (temPatamar == JOptionPane.YES_OPTION);

            EscadaParametros params = calcularParametrosEscada(alturaTotal, larguraPisada, comPatamar);

            if (params == null) {
                JOptionPane.showMessageDialog(null, "Não foi possível calcular a escada com os parâmetros ideais usando essa pisada.");
                return;
            }

            JFrame frame = new JFrame("Componentes da Escada");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 500);
            frame.setLocationRelativeTo(null);
            frame.add(new PainelRetangulos(params, larguraEscada));
            frame.setVisible(true);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro na entrada. Tente novamente.");
        }
    }

    public static EscadaParametros calcularParametrosEscada(double alturaTotal, double larguraPisada, boolean comPatamar) {
        for (int degraus = 1; degraus <= 100; degraus++) {
            double h = alturaTotal / degraus;
            if (h >= 15.5 && h <= 19.0) {
                double blondel = 2 * h + larguraPisada;
                if (blondel >= 63 && blondel <= 64) {
                    return new EscadaParametros(degraus, h, larguraPisada, comPatamar);
                }
            }
        }
        return null;
    }

    static class PainelRetangulos extends JPanel {
        EscadaParametros params;
        double larguraEscada;

        public PainelRetangulos(EscadaParametros params, double larguraEscada) {
            this.params = params;
            this.larguraEscada = larguraEscada;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            desenharComponentes((Graphics2D) g);
        }

        private void desenharComponentes(Graphics2D g2) {
            int startX = 100;
            int startY = 100;
            int escala = 4;

            int larguraRet = (int) (params.larguraDegrau * escala);
            int profundidade = (int) (larguraEscada * escala);

            Stroke tracejado = new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{5}, 0);

            // === Retângulo do ESPELHO ===
            g2.setColor(Color.WHITE);
            g2.fillRect(startX, startY, larguraRet, profundidade);
            g2.setColor(Color.BLACK);
            g2.drawRect(startX, startY, larguraRet, profundidade);
            g2.drawString("Espelho", startX + 25, startY - 15);
            g2.drawString(String.format("Altura: %.1f cm", params.alturaDegrau), startX + 10, startY + profundidade / 2);

            // COTA - altura
            g2.setStroke(tracejado);
            g2.drawLine(startX - 20, startY, startX - 20, startY + profundidade);
            g2.drawLine(startX - 25, startY, startX - 15, startY);
            g2.drawLine(startX - 25, startY + profundidade, startX - 15, startY + profundidade);
            g2.drawString(String.format("%.1f cm", larguraEscada), startX - 70, startY + profundidade / 2);

            // COTA - comprimento (pisada)
            g2.drawLine(startX, startY + profundidade + 20, startX + larguraRet, startY + profundidade + 20);
            g2.drawLine(startX, startY + profundidade + 15, startX, startY + profundidade + 25);
            g2.drawLine(startX + larguraRet, startY + profundidade + 15, startX + larguraRet, startY + profundidade + 25);
            g2.drawString(String.format("%.1f cm", params.larguraDegrau), startX + larguraRet / 4, startY + profundidade + 40);

            g2.setStroke(new BasicStroke(1));
            g2.drawString("Qtd: " + params.totalDegraus, startX + 25, startY + profundidade + 60);

            // === Retângulo da PISADA ===
            int xPisada = startX + larguraRet + 100;
            g2.setColor(Color.WHITE);
            g2.fillRect(xPisada, startY, larguraRet, profundidade);
            g2.setColor(Color.BLACK);
            g2.drawRect(xPisada, startY, larguraRet, profundidade);
            g2.drawString("Pisada", xPisada + 25, startY - 15);
            g2.drawString(String.format("Largura: %.1f cm", params.larguraDegrau), xPisada + 5, startY + profundidade / 2);

            // COTA - largura pisada
            g2.setStroke(tracejado);
            g2.drawLine(xPisada, startY + profundidade + 20, xPisada + larguraRet, startY + profundidade + 20);
            g2.drawLine(xPisada, startY + profundidade + 15, xPisada, startY + profundidade + 25);
            g2.drawLine(xPisada + larguraRet, startY + profundidade + 15, xPisada + larguraRet, startY + profundidade + 25);
            g2.drawString(String.format("%.1f cm", params.larguraDegrau), xPisada + 20, startY + profundidade + 40);

            g2.setStroke(new BasicStroke(1));
            g2.drawString("Qtd: " + params.totalDegraus, xPisada + 25, startY + profundidade + 60);

            // === PATAMAR ===
            if (params.comPatamar) {
                int xPatamar = xPisada + larguraRet + 100;
                int larguraPatamar = larguraRet * 2;
                g2.setColor(Color.WHITE);
                g2.fillRect(xPatamar, startY, larguraPatamar, profundidade);
                g2.setColor(Color.BLACK);
                g2.drawRect(xPatamar, startY, larguraPatamar, profundidade);
                g2.drawString("Patamar", xPatamar + 40, startY - 15);
                g2.drawString(String.format("Largura: %.1f cm", params.larguraDegrau * 2), xPatamar + 15, startY + profundidade / 2);

                g2.setStroke(tracejado);
                g2.drawLine(xPatamar, startY + profundidade + 20, xPatamar + larguraPatamar, startY + profundidade + 20);
                g2.drawLine(xPatamar, startY + profundidade + 15, xPatamar, startY + profundidade + 25);
                g2.drawLine(xPatamar + larguraPatamar, startY + profundidade + 15, xPatamar + larguraPatamar, startY + profundidade + 25);
                g2.drawString(String.format("%.1f cm", params.larguraDegrau * 2), xPatamar + 30, startY + profundidade + 40);

                g2.setStroke(new BasicStroke(1));
                g2.drawString("Qtd: 1", xPatamar + 50, startY + profundidade + 60);
            }
        }
    }
}

// Classe auxiliar (se ainda não estiver no projeto):
class EscadaParametros {
    int totalDegraus;
    double alturaDegrau;
    double larguraDegrau;
    boolean comPatamar;

    public EscadaParametros(int totalDegraus, double alturaDegrau, double larguraDegrau, boolean comPatamar) {
        this.totalDegraus = totalDegraus;
        this.alturaDegrau = alturaDegrau;
        this.larguraDegrau = larguraDegrau;
        this.comPatamar = comPatamar;
    }
}
