package ex11;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== Sistema de Contas VIP ====");

        List<Conta> contas = new ArrayList<>();
        contas.add(new Conta("001", 1000));
        contas.add(new ContaVip("002", 800));
        contas.add(new Conta("003", 500));
        contas.add(new ContaVip("004", 300));


        for (Conta conta : contas) {
            System.out.println("\nConta número: " + conta.getNumero());
            conta.depositar(100);
        }
    }
}
