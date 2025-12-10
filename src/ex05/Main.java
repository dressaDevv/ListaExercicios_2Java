package ex05;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== Sistema de Importação de Dados ====");

        String clientesExportados = "Ana;Bruno;Carlos;Daniela;Eduardo";

        String[] clientes = clientesExportados.split(";");

        System.out.println( "Total de --> " + clientes.length + " clientes importados");


        String[] clientesFiltrados = new String[clientes.length];
        int index = 0;

        for (String cliente : clientes){
            if(cliente.length()>5){
             clientesFiltrados[index] = cliente;
             index++;
            }
        }

        System.out.println("Clientes filtrados com mais de 5 caracteres: ");
        for (int i = 0; i < index; i++) {
            System.out.println(clientesFiltrados[i]);
        }

    }
}
