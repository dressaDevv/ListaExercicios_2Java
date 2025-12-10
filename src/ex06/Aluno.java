package ex06;

public class Aluno extends Pessoa{
    private String matricula;
    private String curso;
    private double mediaGeral;


    public Aluno(String nome, String cpf, int idade, String matricula, String curso, double mediaGeral){
        super(nome,cpf,idade);
        this.matricula = matricula;
        this.curso = curso;
        this.mediaGeral = mediaGeral;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    public double getMediaGeral() {
        return mediaGeral;
    }
}
