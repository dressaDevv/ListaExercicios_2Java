package ex06;

public class Professor extends Pessoa{
    private String area;
    private double salario;
    private int horasAula;

    public Professor(String nome, String cpf, int idade, String area, double salario, int horasAula){
        super(nome, cpf, idade);
        this.area = area;
        this.salario = salario;
        this.horasAula = horasAula;
    }

    public String getArea(){
        return area;
    }

    public double getSalario(){
        return salario;
    }

    public int getHorasAula(){
        return horasAula;
    }
}
