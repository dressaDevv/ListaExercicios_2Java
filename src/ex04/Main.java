package ex04;

public class Main {
    public static void main(String[] args) {

        System.out.println("====  Cadastro de Turma com Distribuição Estatística ====");

        double[] notas = {9,8,7,5,3,6,10,9,9,8,7,10,9.5,4.5,8.8,7,7,9,6,5};

        int aprovados = 0;
        int recuperacao = 0;
        int reprovados = 0;


        for(double nota : notas){
            if(nota >=7){
                aprovados++;
            } else if (nota<7 && nota >=4) {
                recuperacao++;
            }else {
                reprovados++;
            }
        }

        System.out.println(aprovados + " alunos aprovados");
        System.out.println(recuperacao + " alunos de recuperação");
        System.out.println(reprovados + " alunos reprovados");
    }
}
