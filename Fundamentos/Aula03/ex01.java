package Fundamentos.Aula03;
import java.util.Scanner;

public class ex01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] vet = new int[5];

        for(int i = 0; i < 5; i++){
            System.out.printf("Digite o %d° número:", i + 1);
            vet[i] = sc.nextInt();
        }
        System.out.println("Quantidade de números cadastrados:");
        System.out.println(vet.length);
        System.out.println("Números cadastrados!");
        for(int j = 0; j < 5; j++){
            System.out.printf("%d\n", vet[j]);
        }

        sc.close();
    }
}
