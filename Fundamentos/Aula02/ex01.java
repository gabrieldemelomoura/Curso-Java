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

        clacificacao(idade, nome);

        input.close();
    }
    public static void clacificacao(int idade, String nome){
        if(idade > 0 && idade < 12){
            System.out.printf("%s é Criança!\n", nome);
        }
        else if(idade >= 12 && idade <= 17){
            System.out.printf("%s é Adolecente!\n", nome);
        }
        else if(idade >= 18 && idade <= 59){
            System.out.printf("%s é Adulto!\n", nome);
        }
        else if(idade >= 60){
            System.out.printf("%s é Idoso!\n", nome);
        }
        else{
            System.out.printf("Opção inválida!");
        }
    }
}
