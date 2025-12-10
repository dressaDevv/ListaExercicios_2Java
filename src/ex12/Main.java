package ex12;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== Biblioteca de Operações Matemáticas ====");

        Calculadora calculadora = new Calculadora();

        System.out.println("int + int = " + calculadora.somar(2, 3));
        System.out.println("int + int + int = " + calculadora.somar(1, 2, 3));
        System.out.println("double + double = " + calculadora.somar(2.5, 3.5));
        System.out.println("double + double + double = " + calculadora.somar(1.1, 2.2, 3.3));
    }
}
