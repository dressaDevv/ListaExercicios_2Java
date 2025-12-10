package ex08;

public class Main {
    public static void main(String[] args) {

        System.out.println("==== Controle Global de Sessões ====");
        SessaoUsuario sessaoUsuario1 = new SessaoUsuario("Jose","18:00h");
        SessaoUsuario sessaoUsuario2 = new SessaoUsuario("Maria","14:00h");
        SessaoUsuario sessaoUsuario3 = new SessaoUsuario("Carlos","19:00h");
        SessaoUsuario sessaoUsuario4 = new SessaoUsuario("Andressa","22:00h");
        SessaoUsuario sessaoUsuario5 = new SessaoUsuario("Juliana","16:00h");

        System.out.println("Sessão 1: " + sessaoUsuario1.getUsuario() + " " + sessaoUsuario1.getHorarioInicio());
        System.out.println("Sessão 2: " + sessaoUsuario2.getUsuario() + " " + sessaoUsuario2.getHorarioInicio());
        System.out.println("Sessão 3: " + sessaoUsuario3.getUsuario() + " " + sessaoUsuario3.getHorarioInicio());
        System.out.println("Sessão 4: " + sessaoUsuario4.getUsuario() + " " + sessaoUsuario4.getHorarioInicio());
        System.out.println("Sessão 5: " + sessaoUsuario5.getUsuario() + " " + sessaoUsuario5.getHorarioInicio());
        System.out.println("TOTAL DE SESSÕES --> " + SessaoUsuario.totalSessoes);

        sessaoUsuario1.encerrarSessoes();

        System.out.println("TOTAL DE SESSÕES --> " + SessaoUsuario.totalSessoes);
    }
}
