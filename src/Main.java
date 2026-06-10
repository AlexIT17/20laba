import java.util.Scanner;

class Primer {
    private static Primer primer = new Primer();

    private Primer() {
    }

    public static Primer getInstance() {
        return primer;
    }

    public double getRes(double x, double y) {
        if (y == 0) {
            System.out.println("Ошибка!");
        }
        return 2 * x + 3 / y;
    }
}

class Main {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Пример 2*х+3/y");
        System.out.println("Ввод x:");
        double x = scan.nextDouble();
        System.out.println("Ввод y:");
        double y = scan.nextDouble();
        Primer pr = Primer.getInstance();
        System.out.println("Результат: " + pr.getRes(x, y));
    }
}