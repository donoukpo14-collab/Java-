import java.util.Scanner; 

public class SommeDeuxNombres {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le premier nombre entier : ");
        int nombre1 = scanner.nextInt();
        System.out.print("Entrez le deuxième nombre entier : ");
        int nombre2 = scanner.nextInt();
        int somme = nombre1 + nombre2;
        System.out.println("La somme de " + nombre1 + " et " + nombre2 + " est : " + somme);

        scanner.close();
    }
}
