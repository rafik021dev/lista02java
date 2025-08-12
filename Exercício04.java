import java.util.Scanner;

public class Exercício04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um ano no formato 4 digitos");
        int iAno = scanner.nextInt();

        if ((iAno % 4 == 0 && iAno % 100 != 0) || (iAno % 400 == 0)) {
            System.out.println("Bissexto");
        } else {
            System.out.println("Não é bissexto");
        }

        scanner.close();

    }
}
