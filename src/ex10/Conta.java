package ex10;

public class Conta {

    private final String numero;
    private double saldo;

    public Conta(String numero, double saldo){
        this.numero = numero;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumero() {
        return numero;
    }

    public void depositar(double saldo){
        this.saldo += saldo;
        System.out.println("Foi depositado -> R$" + saldo + " Seu saldo atual é de: R$" + this.saldo);
    }

    public void sacar(double saldo){
        if(this.saldo >= saldo){
            this.saldo -= saldo;
            System.out.println("Foi sacado -> R$" + saldo + " Seu saldo atual é de: R$" + this.saldo);
        }else {
            System.out.println("Saldo negativo, não foi possível sacar");
        }
    }
}
