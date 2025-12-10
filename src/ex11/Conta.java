package ex11;

public class Conta {
    private final String numero;
    private double saldo;


    public Conta(String numero, double saldo){
        this.numero = numero;
        this.saldo = saldo;
    }
    public String getNumero(){
        return numero;
    }

    public double getSaldo(){
        return saldo;
    }

    public void depositar(double valor){
        this.saldo += valor;
        System.out.println("Você depositou -> R$" + valor + " Saldo atual = R$" + saldo);
    }

}
