import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;

public class Exercicio07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Integer[] iNumeros = new Integer[3];
        System.out.println("Digite 3 numeros");

        for (int i = 0; i < 3; i++) {
            iNumeros[i] = scanner.nextInt();
        }
        Arrays.sort(iNumeros, Collections.reverseOrder());
        System.out.println(Arrays.toString(iNumeros));

        scanner.close();
    }
}
