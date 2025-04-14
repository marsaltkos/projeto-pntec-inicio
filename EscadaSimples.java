import java.util.Scanner;

public class EscadaSimples {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a altura entre pisos (em cm): ");
        double alturaTotal = scanner.nextDouble();

        System.out.print("Informe a profundidade da pisada (em cm): ");
        double profundidadePisada = scanner.nextDouble();

        boolean encontrou = false;

        for (int degraus = 1; degraus <= 100; degraus++) {
            double alturaDegrau = alturaTotal / degraus;
            double blondel = 2 * alturaDegrau + profundidadePisada;

            if (alturaDegrau >= 15.5 && alturaDegrau <= 19.0 && blondel >= 63 && blondel <= 64) {
                System.out.println("\n--- Parâmetros da Escada ---");
                System.out.printf("Quantidade de degraus: %d%n", degraus);
                System.out.printf("Altura de cada degrau: %.2f cm%n", alturaDegrau);
                System.out.printf("Profundidade da pisada: %.2f cm%n", profundidadePisada);
                System.out.printf("Fórmula de Blondel: 2 x %.2f + %.2f = %.2f cm%n",
                        alturaDegrau, profundidadePisada, blondel);
                encontrou = true;
                break;
            }
        }

        if (!encontrou) {
            System.out.println("Não foi possível calcular uma escada com esses parâmetros.");
        }

        scanner.close();
    }
}
