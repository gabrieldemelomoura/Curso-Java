package Fundamentos.Aula01;
import java.util.Scanner;

public class ex01 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in); // Definição do objeto input

        System.out.println("Digite seu nome completo:");
        String nome = input.nextLine();

        System.out.println("Digite sua idade:");
        int idade = input.nextInt();

        System.out.println("Digite sua altura:");
        double altura = input.nextDouble();

        input.nextLine(); // Consome o \n deixado por nextDouble e evita retornar uma string vazia

        System.out.println("Curso que está estudando:");
        String curso = input.nextLine();

        System.out.println("Exibição:");
        System.out.println("====================");

        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Idade: %d\n", idade);
        System.out.printf("Altura: %.2f\n", altura);
        System.out.printf("Curso que está cursando: %s\n", curso);

        input.close(); // Encerra o programa
    }
}
