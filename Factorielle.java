import java.util.Scanner;

public class Factorielle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez un nombre entier : ");
        int n = scanner.nextInt();
        
        long factorielle = 1;
        for (int i = 1; i <= n; i++) {
            factorielle *= i;
        }
        
        System.out.println("La factorielle de " + n + " est : " + factorielle);
        scanner.close();
    }
}
