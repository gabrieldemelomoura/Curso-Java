package Fundamentos.Aula01;
import java.util.Scanner;
import java.util.Locale;

public class ex03 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        int codigo = 0;
        String nome = "";
        int idade = 0;
        double peso = 0.0;
        boolean cadastro= false;

        System.out.println("Sistema de cadastro:");
        System.out.println("==========================");

        System.out.println("Escolha uma opção:");
        System.out.println("1 - Cadastro");
        System.out.println("2 - Exibir cadastro");
        System.out.println("0 - Sair");
        int opcao = input.nextInt();
        input.nextLine();

        while(opcao != 0){
            switch(opcao){
                case 1:
                    System.out.println("Digite o código:");
                    codigo = input.nextInt();
                    input.nextLine();

                    System.out.println("Digite o nome:");
                    nome = input.nextLine();

                    System.out.println("Digite sua idade:");
                    idade = input.nextInt();
                    input.nextLine();

                    System.out.println("Digite seu peso:");
                    peso = input.nextDouble();
                    input.nextLine();

                    cadastro = true;
                    System.out.println("Cadastro salvo com sucesso!");

                    break;
                
                case 2:
                    if (!cadastro) {
                        System.out.println("Nenhum cadastro realizado ainda.");
                        break;
                    }
                    System.out.println("Formulário:");
                    System.out.println("==========================");
                    System.out.printf("Código de identificação: %d\n", codigo);
                    System.out.printf("Nome: %s\n", nome);
                    System.out.printf("Idade: %d\n", idade);
                    System.out.printf("Peso: %.2f\n", peso);

                    break;
                
                default:
                    System.out.println("Opção inválida!");
                
            }
            System.out.println("Sistema de cadastro:");
            System.out.println("==========================");

            System.out.println("Escolha uma opção:");
            System.out.println("1 - Cadastro");
            System.out.println("2 - Exibir cadastro");
            System.out.println("0 - Sair");
            opcao = input.nextInt();
            input.nextLine();
        }
        input.close();
    }
}
