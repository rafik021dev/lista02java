import java.util.Scanner;

public class Exercício02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero");
        float iNum1 = scanner.nextInt();

        if (iNum1 > 0) {
            System.out.println("Positivo");
        } else if (iNum1 < 0) {
            System.out.println("Negativo");
        } else {
            System.out.println("Zero");
        }

        scanner.close();
    }
}