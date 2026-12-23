package Fundamentos.Aula02;
import java.util.Scanner;
import java.util.Locale;

public class ex05 {
    public static void main(String[] args){
        Scanner enter = new Scanner(System.in);
        int op;

        cabecalho();
        op = enter.nextInt();
        while(op == 1){
            cadastroDeCliente();
            cabecalho();
            op = enter.nextInt();
        }
    }
    public static void cabecalho(){
        System.out.print("Sistema de Vendas\n");
        System.out.print("===================\n");

        System.out.print("1 - Cadastro de cliente:\n");
        System.out.print("0 - Sair\n");
    }
    public static void cadastroDeCliente(){
        Scanner enter = new Scanner(System.in).useLocale(Locale.US);
        String nome;
        int cod, tp;
        double valCompra;

        System.out.print("Nome do cliente:\n");
        nome = enter.nextLine();

        System.out.print("Código do cliente:\n");
        cod = enter.nextInt();

        System.out.print("Valor da compra:\n");
        valCompra = enter.nextDouble();

        System.out.print("Tipo de cliente:\n 1 - Cliente comum\n 2 - Cliente VIP\n 3 - Cliente Premium\n");
        tp = enter.nextInt();

        calssificacao(nome, cod, valCompra, tp);
    }
    public static void calssificacao(String nome, int cod, double valorCompra, int tp){
        double desconto, novoValor;
        switch(tp){
            case 1:
                if(valorCompra > 0){
                    System.out.print("O pacote comum, não obtém desconto!\n");
                    System.out.printf(
                            "Cliente: %s \n Código: %d \n Tipo %d - Comum \n " +
                                    "Valor original: %.2f \n Desconto: Não obteve \n " +
                                    "Valor descontado: 0 \n Valor final: %.2f%n",
                            nome, cod, tp, valorCompra, valorCompra
                    );
                }
                else{
                    System.out.println("Valor de compra inválido!");
                }
                break;
            case 2:
                if(valorCompra >= 500.00){
                    desconto = valorCompra * 0.05;
                    novoValor = valorCompra - desconto;
                    System.out.print("Relatório de venda!\n");
                    System.out.printf(
                            "Cliente: %s \n Código: %d \n Tipo %d - Vip \n " +
                                    "Valor original: %.2f \n Desconto: 5%% \n " +
                                    "Valor descontado: %.2f \n Valor final: %.2f%n",
                            nome, cod, tp, valorCompra, desconto, novoValor
                    );
                }
                else if(valorCompra > 0){
                    System.out.print("Compras a baixo de R$500,00 reais, não recebem desconto!\n");
                    System.out.printf(
                            "Cliente: %s \n Código: %d \n Tipo %d - Vip \n " +
                                    "Valor original: %.2f \n Desconto: Não obteve \n " +
                                    "Valor descontado: 0 \n Valor final: %.2f%n",
                            nome, cod, tp, valorCompra, valorCompra
                    );
                }
                else{
                    System.out.println("Valor de compra inválido!");
                }
                break;
            case 3:
                if(valorCompra >= 1000.00){
                    desconto = valorCompra * 0.1;
                    novoValor = valorCompra - desconto;
                    System.out.print("Relatório de venda!\n");
                    System.out.printf(
                            "Cliente: %s \n Código: %d \n Tipo %d - Premium \n " +
                                    "Valor original: %.2f \n Desconto: 10%% \n " +
                                    "Valor descontado: %.2f \n Valor final: %.2f%n",
                            nome, cod, tp, valorCompra, desconto, novoValor
                    );
                }
                else if(valorCompra > 0){
                    desconto = valorCompra * 0.05;
                    novoValor = valorCompra - desconto;
                    System.out.print("Relatório de venda!\n");
                    System.out.printf(
                            "Cliente: %s \n Código: %d \n Tipo %d - Premium \n " +
                                    "Valor original: %.2f \n Desconto: 5%% \n " +
                                    "Valor descontado: %.2f \n Valor final: %.2f%n",
                            nome, cod, tp, valorCompra, desconto, novoValor
                    );
                }
                else{
                    System.out.println("Valor de compra inválido!");
                }
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
}
