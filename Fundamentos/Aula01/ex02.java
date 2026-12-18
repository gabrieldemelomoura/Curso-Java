package Fundamentos.Aula01;
import java.util.Scanner;

public class ex02 {
    public static void main(){
        Scanner recebe = new Scanner(System.in);

        System.out.println("Digite um número:");
        int num = recebe.nextInt();

        System.out.println("Digite outro número:");
        int num2 = recebe.nextInt();

        int media = (num + num2) / 2;

        System.out.printf("Média: %d\n", media);
    }
}
