package Fundamentos.Aula02;
import java.util.Scanner;

public class ex04 {
    public static void main(String[] args){
        entrada();
    }
    public static void entrada(){
        Scanner input = new Scanner(System.in);
        boolean situacao = false;

        System.out.println("Digite seu usuário:");
        String nome = input.nextLine();

        System.out.println("Digite sua senha:");
        String senha = input.nextLine();

        System.out.println("Digite sua idade:");
        int idade = input.nextInt();

        System.out.println("Status de ativação (True/False)");
        situacao = input.nextBoolean();

        autenticacao(nome, senha, idade, situacao);
    }
    public static void autenticacao(String nome, String senha, int idade, boolean situacao){
        String login = "admin";
        String sen = "java123";

        if(nome.equals(login) && senha.equals(sen)){ // .equals() faz comparação de string, seria o mesmo que strcmp em C!
            if(idade >= 18){
                if(situacao){
                    System.out.println("Acesso liberado!");
                }
                else if(!situacao){
                    System.out.println("Acesso negado, usuário não está ativo!");
                }
                else{
                    System.out.println("Opção inválida!");
                }
            }
            else{
                System.out.println("[ERROR] Idade mínima não correspondida!");
            }
        }
        else{
            System.out.println("[ERROR] Usuário ou senha inválidos!");
        }
    }
}
