import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] p = sc.nextLine().trim().split("\\s+");
        double a = Double.parseDouble(p[0]);
        String op = p[1];
        double b = Double.parseDouble(p[2]);
        double r;

        switch (op) {
            case "+": r = a + b; break;
            case "-": r = a - b; break;
            case "*": r = a * b; break;
            case "/":
                if (b == 0) {
                    System.out.println("Ошибка: деление на ноль");
                    return;
                }
                r = a / b;
                break;
            default:
                System.out.println("Ошибка: неизвестный оператор");
                return;
        }

        if (r == Math.floor(r)) {
            System.out.println((long) r);
        } else {
            System.out.println(r);
        }
    }
}