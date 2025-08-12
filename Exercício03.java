import java.util.Scanner;

public class Exercício03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite F ou M");
        
        char cLetra = scanner.next().toUpperCase().charAt(0);

        if (cLetra == 'F') {
            System.out.println("F - Feminino");
        } else if (cLetra == 'M') {
            System.out.println("M - Masculino");
        } else {
            System.out.println("Inválido");
        }

        scanner.close();

    }
}