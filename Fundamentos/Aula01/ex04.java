package Fundamentos.Aula01;
import java.util.Scanner;
import java.util.Locale;

public class ex04 {
    public static final int TF = 10; // final é usado para não permitir que o valor da variável seja alteradoo

    public static void main(String[] args){
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        int[] vetCod = new int[TF];
        String[] vNome = new String[TF];
        int codTest, pos, tl = 0;
        int opcao;

        do{
            System.out.println("Escolha uma das opções!");
            System.out.println("============================");
            System.out.println("1 - Cadastro:");
            System.out.println("2 - Busca:");
            System.out.println("3 - Exclusão");
            System.out.println("0 - Finalizando"); 
            System.out.println("============================");
            opcao = input.nextInt();
            input.nextLine();

            switch(opcao){
                case 1:{
                    if(tl == TF){
                        System.out.println("Vetor sem espaço!");
                    }
                    else{
                        System.out.println("Digite o seu código:");
                        codTest = input.nextInt();

                        input.nextLine(); // consumir o \n do enter
                        pos = busca(vetCod, tl, codTest);

                        if(pos < tl){
                            System.out.println("Pessoa já cadastrada!");
                        }
                        else{
                            vetCod[tl] = codTest;
                            
                            System.out.println("Digite seu nome:");
                            vNome[tl] = input.nextLine();

                            System.out.println("Cadastrado com sucesso!");

                            tl++;
                        }
                    }
                    
                    break;
                }
                case 2:{
                    System.out.println("Digite o seu código:");
                    codTest = input.nextInt();

                    input.nextLine();
                    pos = busca(vetCod, tl, codTest);

                    if(pos < tl){
                        System.out.printf("Código: %d | Nome: %s\n", vetCod[pos], vNome[pos]);
                    }
                    else{
                        System.out.println("Pessoa não cadastrada!");
                    }
                    break;
                }
                case 3:{
                    System.out.println("Digite o seu código:");
                    codTest = input.nextInt();

                    input.nextLine();
                    pos = busca(vetCod, tl, codTest);
                    
                    if(pos == tl){
                        System.out.println("Pessoa não cadastrada!");
                    }
                    else{
                        for(int i = pos; i < tl - 1; i++){
                            vetCod[i] = vetCod[i + 1];
                            vNome[i] = vNome[i + 1];
                        }
                        tl--;

                        System.out.println("Nome excluido com sucesso!");
                    }
                    break;
                }
                case 0:{
                    System.out.println("Finalizando...");
                }
                default:{
                    System.out.println("[ERROR]: Opção inválida!");
                    break;
                }
            }
        }while(opcao != 0);

        input.close();
    }

    public static int busca(int[] vetCod, int tl, int cod){
        int pos;
        
        pos = 0;
        while(pos < tl && vetCod[pos] != cod){
            pos++;
        }
        return pos;
    }
}
