package ex08;

public class SessaoUsuario {
    static int totalSessoes = 0;

    private String usuario;
    private String horarioInicio;

    public SessaoUsuario(String usuario, String horarioInicio){
        this.usuario = usuario;
        this.horarioInicio = horarioInicio;
        totalSessoes++;
    }

    public String getUsuario(){
        return usuario;
    }

    public String getHorarioInicio(){
        return horarioInicio;
    }

    public void encerrarSessoes(){
        totalSessoes--;
        System.out.println("Sessão encerrada para " + usuario);
    }
}
