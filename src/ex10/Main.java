package ex10;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== Banco com Múltiplos Tipos de Conta ====");
        System.out.println(" ");

        ContaPoupanca contaPoupanca = new ContaPoupanca("123456789",1000,0.05);

        System.out.println("=== CONTA POUPANÇA ===");
        System.out.println("Conta de numero: " + contaPoupanca.getNumero());
        contaPoupanca.depositar(200);
        contaPoupanca.sacar(50);
        contaPoupanca.aplicarRendimento();

        System.out.println(" ");

        Conta contaCorrente = new Conta("159357248",5000);

        System.out.println("=== CONTA CORRENTE ===");

        System.out.println("Conta de numero: " + contaCorrente.getNumero());
        contaCorrente.depositar(500);
        contaCorrente.sacar(100);

    }
}
