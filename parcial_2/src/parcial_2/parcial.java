package parcial_2;

public class parcial {

    public static double[] calcularRaices(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("El coeficiente 'a' no puede ser 0.");
        }

        double discriminante = b * b - 4 * a * c;

        if (discriminante < 0) {
            throw new IllegalArgumentException("El discriminante es negativo, las raíces serían complejas.");
        }

        double raiz1 = (-b + Math.sqrt(discriminante)) / (2 * a);
        double raiz2 = (-b - Math.sqrt(discriminante)) / (2 * a);

        return new double[]{raiz1, raiz2};
    }
}

