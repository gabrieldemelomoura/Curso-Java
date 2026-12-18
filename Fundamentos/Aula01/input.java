package Fundamentos.Aula01;
import java.util.Scanner;

public class input {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in); // Definição do objeto chamado entrada, responsável por receber os inputs dos usuários

        System.out.println("Digite seu nome:");
        String nome = entrada.nextLine(); // Crio a variável "nome", recebo o objeto "entrada", esse comando lê uma linha de texto digitada pelo usuário

        System.out.println("Digite sua idade:");
        int idade = entrada.nextInt(); // Lê um número inteiro

        System.out.println("Exibindo:");
        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Idade: %d anos\n", idade);
    }
}
