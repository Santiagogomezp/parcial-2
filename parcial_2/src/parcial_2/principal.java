package parcial_2;

import java.util.Scanner;

public class principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== Cálculo de raíces de una ecuación cuadrática ===");
            System.out.print("Ingrese el valor de a: ");
            double a = sc.nextDouble();

            System.out.print("Ingrese el valor de b: ");
            double b = sc.nextDouble();

            System.out.print("Ingrese el valor de c: ");
            double c = sc.nextDouble();

            double[] raices = parcial.calcularRaices(a, b, c);

            System.out.println("Las raíces reales son:");
            System.out.println("Raíz 1: " + raices[0]);
            System.out.println("Raíz 2: " + raices[1]);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor ingrese números válidos.");
        } finally {
            sc.close();
        }
    }
}

