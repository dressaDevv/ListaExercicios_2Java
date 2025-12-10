package ex01;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       System.out.println("===== Sistema de Atendimento Inteligente =====");


        System.out.println("Digite sua mensagem:");
        String mensagemOriginal = scanner.nextLine();


        String mensagemLimpa = mensagemOriginal.trim().toLowerCase();

        boolean temAlerta = mensagemLimpa.contains("erro") ||
                            mensagemLimpa.contains("falha") ||
                            mensagemLimpa.contains("problema");

        String mensagemResumida = mensagemLimpa.length() > 40 ? mensagemLimpa.substring(0,40) + "..." : mensagemLimpa;

        System.out.println("Mensagem Original: " + mensagemOriginal);
        System.out.println("Mensagem Limpa: " + mensagemLimpa);
        System.out.println("Contém alerta?" + (temAlerta ? " sim" : " nao"));
        System.out.println("Resumo: " + mensagemResumida);

        scanner.close();
    }
}
