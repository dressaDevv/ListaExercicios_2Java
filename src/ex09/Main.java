package ex09;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {

        System.out.println("==== Registro de Produtos Únicos ====");

        Produto produto1 = new Produto("159357","Caderneta ",45,5);
        Produto produto2 = new Produto("456789","Caneta ",8,20);
        Produto produto3 = new Produto("123456","Lapiseira ",10,15);
        Produto produto4 = new Produto("789456","Agenda ",55,10);

        System.out.println("PRODUTO -> " + produto1.getDescricao() + "QUANTIDADE -> " + produto1.getQuantidade());
        System.out.println("PRODUTO -> " + produto2.getDescricao() + "QUANTIDADE -> " + produto2.getQuantidade());
        System.out.println("PRODUTO -> " + produto3.getDescricao() + "QUANTIDADE -> " + produto3.getQuantidade());
        System.out.println("PRODUTO -> " + produto4.getDescricao() + "QUANTIDADE -> " + produto4.getQuantidade());
        System.out.println(" ");

        produto1.adicionarEstoque(3);
        produto3.removerEstoque(5);

        System.out.println(" ");
        System.out.println("==== ESTOQUE ATUAL ====");
        System.out.println("PRODUTO ->" + produto1.getDescricao() + "QUANTIDADE -> " + produto1.getQuantidade());
        System.out.println("PRODUTO ->" + produto2.getDescricao() + "QUANTIDADE -> " + produto2.getQuantidade());
        System.out.println("PRODUTO ->" + produto3.getDescricao() + "QUANTIDADE -> " + produto3.getQuantidade());
        System.out.println("PRODUTO ->" + produto4.getDescricao() + "QUANTIDADE -> " + produto4.getQuantidade());

    }
}
