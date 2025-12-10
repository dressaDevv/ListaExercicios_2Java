package ex07;

public class Gerente extends Funcionario{
    private double bonusGerencia;
    private int numeroDeSubordinados;

    public Gerente (String nome, double salarioBase, double bonusGerencia, int numeroDeSubordinados){
        super(nome, salarioBase);
        this.bonusGerencia = bonusGerencia;
        this.numeroDeSubordinados = numeroDeSubordinados;
    }

    public double getBonusGerencia(){
        return bonusGerencia;
    }

    public int getNumeroDeSubordinados(){
        return numeroDeSubordinados;
    }
}
