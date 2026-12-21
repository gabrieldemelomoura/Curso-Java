package Fundamentos.Aula02;
import java.util.Scanner;
import java.util.Locale;

public class ex01 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        int idade;
        String nome;

        System.out.println("Digite seu nome:");
        nome = input.nextLine();

        System.out.println("Digite sua idade:");
        idade = input.nextInt();

        clacificacao(idade);

        input.close();
    }
    public static void clacificacao(int idade){
        if(idade > 0 && idade < 12){
            System.out.println("Criança!");
        }
        else if(idade >= 12 && idade <= 17){
            System.out.println("Adolecente!");
        }
        else if(idade >= 18 && idade <= 59){
            System.out.println("Adulto!");
        }
        else if(idade >= 60){
            System.out.println("Idoso!");
        }
        else{
            System.out.println("Opção inválida!");
        }
    }
}
