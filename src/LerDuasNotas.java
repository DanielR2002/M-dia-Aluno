import java.util.Scanner;

public class LerDuasNotas {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Nota 1: ");
        double nota1 = sc.nextDouble();

        System.out.print("Nota 2: ");
        double nota2 = sc.nextDouble();

        sc.close();

        double media = (nota1 + nota2) / 2;

        System.out.printf("A média entre %.1f e %.1f é igual a %.1f%n", nota1, nota2, media);
    }
}
