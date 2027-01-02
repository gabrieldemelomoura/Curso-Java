package Fundamentos.Aula03;
import java.util.Scanner;
//atalho sout
public class ex03 {
    public static Scanner sc = new Scanner(System.in);
    public static final int TF = 10;
    public static void main(String[] args) { //atalho psvm
        int[] vProd = new int[TF];
        int[] vQuant = new int[TF];
        int tl = 0;
        int op;

        do{
            cabecalho();
            op = sc.nextInt();

            switch(op){
                case 1:
                    if(tl == TF){
                        System.out.println("[ERRO] Armazenamento esgotádo!");
                    }
                    tl = cadastroProduto(vProd, tl, vQuant);
                    break;
                case 2:
                    consultarProduto(vProd, vQuant, tl);
                    break;
                case 3:
                    consultarEstoqueTotal(vProd, vQuant, tl);
                    break;
                case 0:
                    System.out.println("Finalizando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while(op != 0);
        
    }
    public static void cabecalho(){
        System.out.println("=====================");
        System.out.println("Sistema de estoque:");
        System.out.println("=====================");
        System.out.println("[1] - Cadastrar produto:");
        System.out.println("[2] - Consultar produto:");
        System.out.println("[3] - Consultar estoque total:");
        System.out.println("[0] Finalizar");
    }
    
    public static int busca(int prod[], int codT, int tl){
        int pos = 0;

        while(pos < tl && prod[pos] != codT){
            pos++;
        }
        return pos;
    }

    public static int cadastroProduto(int prod[], int tl, int[] quant){
        int codT;
        int pos;

        if(tl == TF){
            System.out.println("[ERROR] Armazenamento cheio!");
            return tl;
        }

        System.out.println("Código do produto:\n");
        codT = sc.nextInt();
        pos = busca(prod, codT, tl);

        if(pos < tl){
            System.out.println("[ERROR] Produto já cadastrado!");
            return tl;
        }
        else{
            prod[tl] = codT;
            System.out.println("Quantidade:");
            quant[tl] = sc.nextInt();
            
            tl++;
            System.out.println("Produto cadastrado com sucesso!");
            return tl;
        }
    }

    public static void consultarProduto(int prod[], int quant[], int tl){
        int codT, pos;
        
        System.out.println("Digite o código do produto:");
        codT = sc.nextInt();
        pos = busca(prod, codT, tl);

        if(pos == tl){
            System.out.println("Produto não encontrado!");
        } else{
            System.out.printf("Cod: %d | Quantidade: %d\n", prod[pos], quant[pos]);
        }
    }

    public static void consultarEstoqueTotal(int prod[], int quant[], int tl){
        int soma = 0;
        if(tl == 0){
            System.out.println("[ERRO] Ainda não há produtos cadastrados");
        } else{
            for(int i = 0; i < tl; i++){
                System.out.printf("Cod: %d | Quantidade: %d\n", prod[i], quant[i]);
                soma += quant[i];
            }
            System.out.printf("Soma total de estoque: %d\n", soma);
        }
    }
}
