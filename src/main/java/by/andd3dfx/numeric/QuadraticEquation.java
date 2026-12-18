package by.andd3dfx.numeric;

/**
 * Реализовать функцию решения уравнения вида ax^2 + bx + c = 0.
 */
public class QuadraticEquation {

    public static double[] solve(int a, int b, int c) {
        double d = (double) b * b - 4.0 * a * c;
        if (d < 0) {
            return null;
        }
        double denominator = 2.0 * a;
        return new double[]{(-(double) b - Math.sqrt(d)) / denominator, (-(double) b + Math.sqrt(d)) / denominator};
    }
}
