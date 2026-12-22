package Fundamentos.Aula02;
import java.util.Scanner;
import java.util.Locale;

public class ex02 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        int op;
        int adicao, subtracao, multiplicacao;
        double divisao;
        int num1, num2;

        do{
            cabecalho();
            op = input.nextInt();

            switch(op){
                case 1:{
                    System.out.println("Digite o primeiro número:");
                    num1 = input.nextInt();
                    System.out.println("Digite o segundo número:");
                    num2 = input.nextInt();

                    adicao = adicao(num1, num2);
                    System.out.printf("Soma: %d\n", adicao);
                    break;
                }
                case 2:{
                    System.out.println("Digite o primeiro número:");
                    num1 = input.nextInt();
                    System.out.println("Digite o segundo número:");
                    num2 = input.nextInt();

                    subtracao = subtracao(num1, num2);
                    System.out.printf("Subtração: %d\n", subtracao);
                    break;
                }
                case 3:{
                    System.out.println("Digite o primeiro número:");
                    num1 = input.nextInt();
                    System.out.println("Digite o segundo número:");
                    num2 = input.nextInt();

                    multiplicacao = multiplicacao(num1, num2);
                    System.out.printf("Multiplicação: %d\n", multiplicacao);
                    break;
                }
                case 4:{
                    System.out.println("Digite o primeiro número:");
                    num1 = input.nextInt();
                    System.out.println("Digite o segundo número:");
                    num2 = input.nextInt();

                    divisao = divisao(num1, num2);
                    System.out.printf("Divisão: %d\n", divisao);
                    break;
                }
                case 0:{
                    System.out.println("Sistema finalizado!");
                    break;
                }
                default:{
                    System.out.println("Opção inválida!");
                    break;
                }
            }
        }while(op != 0);

        input.close();
        
    }
    public static void cabecalho(){
        System.out.println("Calculadora simples!");
        System.out.println("=======================");
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Adição");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.println("0 - Sair");
    }
    public static int adicao(int a, int b){
        int soma;

        soma = a + b;
        return soma;
    }
    public static int subtracao(int a, int b){
        int subtracao;

        subtracao = a - b;
        return subtracao;
    }
    public static int multiplicacao(int a, int b){
        int multiplicacao;

        multiplicacao = a * b;
        return multiplicacao;
    }
    public static double divisao(int a, int b){
        double divisao;

        if(b == 0){
            System.out.println("Operação inválida!");
            return 0;
        }

        divisao = a / b;
        return divisao;
    }
}
