import java.util.Scanner;
public class Prova_01 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            double[] notas = new double[8];

            System.out.println("Digite as 8 notas anuais:");

            for (int i = 0; i < 8; i++) {
                System.out.print("Nota " + (i + 1) + ": ");
                notas[i] = scanner.nextDouble();
            }

            double mediaBimestre1 = (notas[0] + notas[1]) / 2.0;
            double mediaBimestre2 = (notas[2] + notas[3]) / 2.0;
            double mediaBimestre3 = (notas[4] + notas[5]) / 2.0;
            double mediaBimestre4 = (notas[6] + notas[7]) / 2.0;

            double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2.0;
            double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2.0;

            double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2.0;

            System.out.println("\nResultados:");
            System.out.println("1o Bimestre: " + String.format("%.1f", mediaBimestre1));
            System.out.println("2o Bimestre: " + String.format("%.1f", mediaBimestre2));
            System.out.println("1o Semestre: " + String.format("%.1f", mediaSemestre1));
            System.out.println("----------------------");
            System.out.println("3o Bimestre: " + String.format("%.1f", mediaBimestre3));
            System.out.println("4o Bimestre: " + String.format("%.1f", mediaBimestre4));
            System.out.println("2o Semestre: " + String.format("%.1f", mediaSemestre2));
            System.out.println("-----------------------");
            System.out.println("Média Final: " + String.format("%.1f", mediaFinal));

            scanner.close();
        }
    }