package ex06;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== Sitema Institucional Completo ====");

        Aluno aluno1 = new Aluno("Andressa","114.456.220.15",18,"01845700","ADS",10);
        Professor professor1 = new Professor("Mafra","728.500.105.40",35,"TI",2500,40);

        System.out.println(aluno1.getNome() + " - " + aluno1.getCurso() + " - Média: " + aluno1.getMediaGeral());
        System.out.println(professor1.getNome() + " - " + professor1.getArea() + " - Salário: R$" + professor1.getSalario());
    }
}
