package ex02;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("==== Verificação de Identidade para Login ====");

        System.out.println("Digite o nome informado: ");
        String nomeInformado = scanner.nextLine();
        System.out.println("Digite o nome cadastrado: ");
        String nomeCadastrado = scanner.nextLine();



        System.out.println("Digite o email informado: ");
        String emailInformado = scanner.nextLine();
        System.out.println("Digite o email cadastrado: ");
        String emailCadastrado = scanner.nextLine();


        nomeCadastrado  = nomeCadastrado.toLowerCase().trim();
        emailCadastrado= emailCadastrado.toLowerCase().trim();

        emailInformado= emailInformado.toLowerCase().trim();
        nomeInformado= nomeInformado.toLowerCase().trim();

        if(nomeInformado.equals(nomeCadastrado) && emailInformado.equals(emailCadastrado)){
            System.out.println("Nome informado->" + nomeInformado);
            System.out.println("Nome cadastrado->" + nomeCadastrado);
            System.out.println("Email informado->" + emailInformado);
            System.out.println("Email cadastrado->" + emailCadastrado);

            System.out.println("✅ PERTECEM AO MESMO USUÁRIO ✅");
        }else{
            System.out.println("Nome Informado-> " + nomeInformado);
            System.out.println("Nome Cadastrado-> " + nomeCadastrado);
            System.out.println("Email Informado-> " + emailInformado);
            System.out.println("Email Cadastrado-> " + emailCadastrado);

            System.out.println("❌ NÃO PERTECEM AO MESMO USUÁRIO ❌");
        }
    }
}
