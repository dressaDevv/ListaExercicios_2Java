package ex11;

public class ContaVip extends Conta{

    public ContaVip(String numero, double saldo){
        super(numero,saldo);
    }

    @Override
    public void depositar(double valor) {
        super.depositar(valor);
        double bonus = valor * 0.15;
        super.depositar(bonus);
        System.out.println("Bônus VIP de 15% aplicado R$" + bonus);
    }
}
