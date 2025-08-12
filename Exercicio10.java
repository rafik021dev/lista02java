import java.util.Scanner;
import java.util.Arrays;
public class Exercicio10 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        Integer[] iNumeros = new Integer[3];

        System.out.println("Digite 3 numeros");
        for (int i=0; i<3; i++) {
            iNumeros[i] = scanner.nextInt();
        }
        Arrays.sort(iNumeros);
        int iMenor = iNumeros[0];
        int iMaior = iNumeros[2];

        System.out.println("Maior: " + iMaior);
        System.out.println("Menor: " + iMenor);

        scanner.close();
    }
}
