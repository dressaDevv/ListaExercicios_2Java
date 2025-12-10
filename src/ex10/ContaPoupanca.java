package ex10;

public class ContaPoupanca extends Conta{
    private final double taxaRendimento;

    public ContaPoupanca(String numero, double saldo, double taxaRendimento){
        super(numero, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public void aplicarRendimento(){
        double rendimento = getSaldo() * taxaRendimento;
        System.out.println("Rendimento aplicado: " + rendimento);
        depositar(rendimento);
    }
}
