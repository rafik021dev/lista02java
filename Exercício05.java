import java.util.Scanner;
public class Exercício05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
    
        System.out.println("Digite uma letra");
        char cLetra = scanner.next().toUpperCase().charAt(0);

        if ((cLetra == 'A') || (cLetra == 'E') || (cLetra == 'I') || (cLetra == 'O') || (cLetra == 'U')) {
            System.out.println("É vogal");
        } else {
            System.out.println("Não é vogal");
        }

        scanner.close();

    }
}
