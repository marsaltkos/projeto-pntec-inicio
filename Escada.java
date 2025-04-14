import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;

public class EscadaElementos {

    public static void main(String[] args) {
        try {
            // Solicitação da entrada de dados do usuário
            double alturaTotal = Double.parseDouble(JOptionPane.showInputDialog(null, "Informe a altura entre pisos (em cm):"));
            double larguraTotal = Double.parseDouble(JOptionPane.showInputDialog(null, "Informe a largura total da escada (em cm):"));
            int temPatamar = JOptionPane.showConfirmDialog(null, "A escada terá patamar intermediário?", "Patamar", JOptionPane.YES_NO_OPTION);
            boolean comPatamar = (temPatamar == JOptionPane.YES_OPTION);
    
            EscadaParametros params = calcularParametrosEscada(alturaTotal, larguraTotal, comPatamar);
    
            if (params == null) {
                JOptionPane.showMessageDialog(null, "Não foi possível calcular a escada com os parâmetros ideais.");
                return;
            }
    
            JFrame frame = new JFrame("Componentes da Escada");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 400);
            frame.setLocationRelativeTo(null);
            frame.add(new PainelRetangulos(params));
            frame.setVisible(true);
    
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro na entrada. Tente novamente.");
        }
    }
    
    // Classe para armazenar os parâmetros da escada
    public static EscadaParametros calcularParametrosEscada(double alturaTotal, double larguraTotal, boolean comPatamar) {
        for (int degraus = 1; degraus <= 100; degraus++) {
            double h = alturaTotal / degraus;
            if (h >= 15.5 && h <= 19.0) {
                double profundidadePisada = (larguraTotal / 2) - 2; // Cálculo automático da profundidade da pisada
                return new EscadaParametros(degraus, h, profundidadePisada, larguraTotal, comPatamar);
            }
        }
        return null;
    }

    // Classe de parâmetros da escada
    static class EscadaParametros {
        int totalDegraus;
        double alturaDegrau;
        double profundidadePisada;
        double larguraTotal;
        boolean comPatamar;

        public EscadaParametros(int totalDegraus, double alturaDegrau, double profundidadePisada, double larguraTotal, boolean comPatamar) {
            this.totalDegraus = totalDegraus;
            this.alturaDegrau = alturaDegrau;
            this.profundidadePisada = profundidadePisada;
            this.larguraTotal = larguraTotal;
            this.comPatamar = comPatamar;
        }
    }

    // Painel para desenhar os componentes da escada
    static class PainelRetangulos extends JPanel {
        EscadaParametros params;

        public PainelRetangulos(EscadaParametros params) {
            this.params = params;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            desenharComponentes((Graphics2D) g);
        }

        private void desenharComponentes(Graphics2D g2) {
            // Configurações iniciais
            int startX = 50;
            int startY = 100;
            int escala = 4;
            int larguraRet = (int) (params.profundidadePisada * escala);
            int alturaRet = (int) (params.alturaDegrau * escala);
            Stroke tracejado = new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{5}, 0);

            // === Retângulo do ESPELHO ===
            g2.setColor(Color.WHITE);
            g2.fillRect(startX, startY, larguraRet, alturaRet);
            g2.setColor(Color.BLACK);
            g2.drawRect(startX, startY, larguraRet, alturaRet);
            g2.drawString("Espelho", startX + 25, startY - 15);
            g2.drawString(String.format("Altura: %.1f cm", params.alturaDegrau), startX + 10, startY + alturaRet / 2);

            // COTA - altura
            g2.setStroke(tracejado);
            g2.drawLine(startX - 20, startY, startX - 20, startY + alturaRet);
            g2.drawLine(startX - 25, startY, startX - 15, startY);
            g2.drawLine(startX - 25, startY + alturaRet, startX - 15, startY + alturaRet);
            g2.drawString(String.format("%.1f cm", params.alturaDegrau), startX - 45, startY + alturaRet / 2);

            // COTA - comprimento (largura igual à da pisada)
            g2.setStroke(tracejado);
            g2.drawLine(startX + larguraRet + 20, startY, startX + larguraRet + 20, startY + larguraRet); // linha da cota
            g2.drawLine(startX + larguraRet + 15, startY, startX + larguraRet + 25, startY); // extremidade esquerda
            g2.drawLine(startX + larguraRet + 15, startY + larguraRet, startX + larguraRet + 25, startY + larguraRet); // extremidade direita
            g2.drawString(String.format("%.1f cm", params.profundidadePisada), startX + larguraRet + 35, startY + larguraRet / 4); // texto da cota

            // Quantidade
            g2.setStroke(new BasicStroke(1));
            g2.drawString("Qtd: " + params.totalDegraus, startX + 25, startY + alturaRet + 40);

            // === Retângulo da PISADA ===
            int xPisada = startX + larguraRet + 200;
            g2.setColor(Color.WHITE);
            g2.fillRect(xPisada, startY, larguraRet, alturaRet);
            g2.setColor(Color.BLACK);
            g2.drawRect(xPisada, startY, larguraRet, alturaRet);
            g2.drawString("Pisada", xPisada + 25, startY - 15);
            g2.drawString(String.format("Largura: %.1f cm", params.profundidadePisada), xPisada + 5, startY + alturaRet / 2);

            // COTA - largura
            g2.setStroke(tracejado);
            g2.drawLine(xPisada + larguraRet + 20, startY, xPisada + larguraRet + 20, startY + larguraRet);
            g2.drawLine(xPisada + larguraRet + 15, startY, xPisada + larguraRet + 25, startY); // extremidade esquerda
            g2.drawLine(xPisada + larguraRet + 15, startY + larguraRet, xPisada + larguraRet + 25, startY + larguraRet); // extremidade direita
            g2.drawString(String.format("%.1f cm", params.profundidadePisada), xPisada + larguraRet + 35, startY + larguraRet / 4);

            // Quantidade
            g2.setStroke(new BasicStroke(1));
            g2.drawString("Qtd: " + params.totalDegraus, xPisada + 25, startY + alturaRet + 40);

            // === PATAMAR (se houver) ===
            if (params.comPatamar) {
                int xPatamar = xPisada + larguraRet + 200;
                int larguraPatamar = larguraRet * 2;
                g2.setColor(Color.WHITE);
                g2.fillRect(xPatamar, startY, larguraPatamar, alturaRet);
                g2.setColor(Color.BLACK);
                g2.drawRect(xPatamar, startY, larguraPatamar, alturaRet);
                g2.drawString("Patamar", xPatamar + 40, startY - 15);
                g2.drawString(String.format("Largura: %.1f cm", larguraPatamar), xPatamar + 15, startY + alturaRet / 2);

                // COTA
                g2.setStroke(tracejado);
                g2.drawLine(xPatamar + larguraRet + 20, startY, xPatamar + larguraPatamar + 20, startY);
                g2.drawLine(xPatamar + larguraRet + 15, startY, xPatamar + larguraRet + 25, startY); // extremidade esquerda
                g2.drawLine(xPatamar + larguraPatamar + 15, startY, xPatamar + larguraPatamar + 25, startY); // extremidade direita
                g2.drawString(String.format("%.1f cm", larguraPatamar), xPatamar + larguraPatamar / 2, startY + larguraRet / 4);

                // Quantidade
                g2.setStroke(new BasicStroke(1));
                g2.drawString("Qtd: 1", xPatamar + 50, startY + alturaRet + 40);
            }
        }
    }
}
