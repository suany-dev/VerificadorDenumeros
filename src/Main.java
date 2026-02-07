import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número inteiro :");
        int x = sc.nextInt();

        // Verificar se é positivo, negativo ou zero

        if (x > 0){
            System.out.println("O número " + x +" é positivo e ");
        } else if (x < 0) {
          System.out.println("O número " + x + " é negativo e ");
        } else {
            System.out.println(" O número "  + x + " é zero e ");
        }
      // Verifica se é par ou ímpar

        if (x % 2 == 0){
            System.out.println("O número é par");
        } else {
            System.out.println("O número é ímpar");
        }
sc.close();
    }
    }

