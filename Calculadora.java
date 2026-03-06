import java.util.Scanner;

/**
 * Una calculadora sencilla para practicar en BlueJ.
 */
public class Calculadora {

    // Método para sumar
    public double sumar(double a, double b) {
        return a + b;
    }

    // Método para restar
    public double restar(double a, double b) {
        return a - b;
    }

    // Método para multiplicar
    public double multiplicar(double a, double b) {
        return a * b;
    }

    // Método para dividir con protección contra división por cero
    public double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Error: No se puede dividir por cero.");
            return 0;
        }
        return a / b;
    }
    
    // Método principal para ejecutar como programa independiente
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora miCalc = new Calculadora();
        
        System.out.println("--- Calculadora Simple ---");
        System.out.print("Introduce el primer número: ");
        double n1 = sc.nextDouble();
        
        System.out.print("Introduce el segundo número: ");
        double n2 = sc.nextDouble();
        
        System.out.println("Suma: " + miCalc.sumar(n1, n2));
        System.out.println("Resta: " + miCalc.restar(n1, n2));
        System.out.println("Multiplicación: " + miCalc.multiplicar(n1, n2));
        System.out.println("División: " + miCalc.dividir(n1, n2));
    }
}