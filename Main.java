import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Лабораторна робота 2.1 - Варіант 1 (3 рівень) ===");
        System.out.println("Виконала: Світлана Єна\n");

        // ==================== 1. ОБЧИСЛЕННЯ ІНТЕГРАЛА ====================
        System.out.println("1. Обчислення інтеграла ∫(2x² + x + sin(x)) dx від 0 до 1 (h = 0.5)");
        double a = 0, b = 1, h = 0.5;

        double rect = leftRectangleMethod(a, b, h);   // Ліві прямокутники
        double trap = trapezoidMethod(a, b, h);
        double simp = simpsonMethod(a, b, h);

        System.out.printf("Метод лівих прямокутників:   %.6f%n", rect);
        System.out.printf("Метод трапецій:               %.6f%n", trap);
        System.out.printf("Метод Сімпсона:               %.6f%n", simp);
        System.out.println(" (Точне значення ≈ 1.55988)");

        // ==================== 3. ДИФЕРЕНЦІАЛЬНЕ РІВНЯННЯ ====================
        System.out.println("\n3. Розв'язання ДР: dy/dx = -x * e^x , y(0) = 1");
        System.out.print("Введіть кінцеве значення x (наприклад 1.0 або 2.0): ");
        double xEnd = sc.nextDouble();
        
        System.out.print("Введіть крок h (наприклад 0.1 або 0.2): ");
        double step = sc.nextDouble();

        System.out.println("\nТаблиця розв'язку (Рунге-Кутта 2-го порядку):");
        System.out.println("x\t\t\t y");
        rungeKutta2(0.0, xEnd, step);

        System.out.println("\n=== Лабораторна робота 2.1 виконана успішно (3 рівень) ===");
        sc.close();
    }

    private static double f(double x) {
        return 2 * x * x + x + Math.sin(x);
    }

    // Метод ЛІВИХ прямокутників (строго по ТЗ)
    private static double leftRectangleMethod(double a, double b, double h) {
        int n = (int) ((b - a) / h);
        double sum = 0;
        for (int i = 0; i < n; i++) {
            double x = a + i * h;        // ліва межа
            sum += f(x);
        }
        return sum * h;
    }

    private static double trapezoidMethod(double a, double b, double h) {
        int n = (int) ((b - a) / h);
        double sum = 0.5 * (f(a) + f(b));
        for (int i = 1; i < n; i++) {
            sum += f(a + i * h);
        }
        return sum * h;
    }

    private static double simpsonMethod(double a, double b, double h) {
        int n = (int) ((b - a) / h);
        if (n % 2 == 1) n++;
        h = (b - a) / n;
        double sum = f(a) + f(b);
        for (int i = 1; i < n; i += 2) sum += 4 * f(a + i * h);
        for (int i = 2; i < n; i += 2) sum += 2 * f(a + i * h);
        return sum * h / 3.0;
    }

    private static void rungeKutta2(double x0, double xEnd, double h) {
        double y = 1.0;
        System.out.printf("%.3f\t\t%.6f%n", x0, y);

        for (double x = x0 + h; x <= xEnd + 1e-9; x += h) {
            double k1 = h * g(x - h, y);
            double k2 = h * g(x, y + k1);
            y += (k1 + k2) / 2.0;
            System.out.printf("%.3f\t\t%.6f%n", x, y);
        }
    }

    private static double g(double x, double y) {
        return -x * Math.exp(x);
    }
}