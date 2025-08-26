package atv2;

public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        int resultado1 = calc.soma(2, 3);
        System.out.println("Soma de 2 inteiros: " + resultado1);

        double resultado2 = calc.soma(2.5, 3.7);
        System.out.println("Soma de 2 doubles: " + resultado2);

        int resultado3 = calc.soma(1, 2, 3);
        System.out.println("Soma de 3 inteiros: " + resultado3);
    }
}