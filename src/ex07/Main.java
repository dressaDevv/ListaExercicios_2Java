package ex07;

public class Main {
    public static void main(String[] args) {
        System.out.println("====  Sistema Empresarial de Cargos ====");

        Funcionario funcionario1 = new Funcionario("Carlos",2500);
        Funcionario funcionario2 = new Funcionario("Maria",3000);

        Gerente gerente = new Gerente("Renata",5200,500,2);

        System.out.println("GERENTES -->");
        System.out.println(gerente.getNome() + " - Salário base: R$" + gerente.getSalarioBase() + " - Bônus gerência: R$" + gerente.getBonusGerencia() + " - Subordinados: " + gerente.getNumeroDeSubordinados());
        System.out.println(" ");
        System.out.println("FUNCIONARIOS -->");
        System.out.println(funcionario1.getNome() + " - Salário base: R$" + funcionario1.getSalarioBase());
        System.out.println(funcionario2.getNome() + " - Salário base: R$" + funcionario2.getSalarioBase());


    }
}
