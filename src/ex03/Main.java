package ex03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== Análise Estatística de Vendas ====");
        Scanner scanner = new Scanner(System.in);

        double[] faturamento = new double[16];

        for (int i = 1; i < faturamento.length; i++) {
            System.out.println("Digite o valor do dia " + i + ": ");
            double valorDiaro = scanner.nextDouble();
            faturamento[i] = valorDiaro;
        }

        double total = 0;
        for (int i = 0; i < faturamento.length; i++) {
            total += faturamento[i];
        }


        double media = total/ faturamento.length;
        int diasAcimaDaMedia = 0;
        for (int i = 0; i < faturamento.length; i++) {
            if(faturamento[i] > media){
                diasAcimaDaMedia++;
            }
        }


        double maior = faturamento[0];
        double menor = faturamento[0];
        for (int i = 0; i < faturamento.length; i++) {
            if(faturamento[i] > maior){
                maior = faturamento[i];
            }
        }

        for (int i = 0; i < faturamento.length; i++) {
            if(faturamento[i] < menor){
                menor = faturamento[i];
            }
        }

        System.out.println("O maior faturamento foi de: " + maior);
        System.out.println("O menor faturamento foi de: " + menor);
        System.out.println("Seu faturamento total foi de: " + total);
        System.out.println("A média de faturamento foi de: " + media);
        System.out.println("E os dias acima da media foram de: " + diasAcimaDaMedia + " dias");
    }
}
