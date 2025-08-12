import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        double dNum1, dNum2, dMedia;

        System.out.print("Digite a primeira e a segunda nota");
        dNum1 = scanner.nextDouble();
        dNum2 = scanner.nextDouble();

        dMedia = (dNum1 + dNum2) / 2;

        if (dMedia >= 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

        scanner.close();
    }
}
