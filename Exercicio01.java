import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite 2 números");
        int iNum1 = scanner.nextInt();
        int iNum2 = scanner.nextInt();

        if (iNum1 > iNum2) {
            System.out.println(iNum1 + " é o maior número");
        } else if (iNum2 > iNum1) {
            System.out.println(iNum2 + " é maior número");
        } else {
            System.out.println("São iguais");
        }

        scanner.close();
    }
}