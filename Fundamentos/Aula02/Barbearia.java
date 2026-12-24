package Fundamentos.Aula02;
import java.util.Scanner;

public class Barbearia {
    public static final int TF = 50;
    public static Scanner input = new Scanner(System.in); // Scanner global

    public static void main(String[] args){
        int[] codCliente = new int[TF];
        String[] nome = new String[TF];

        int[] vAgendarH = new int[TF];
        String[] nAgendarH = new String[TF];

        int op, tl = 0, tl2 = 0;

        do{
            cabecalho();
            op = input.nextInt();

            switch(op){
                case 1:
                    tl = cadastro(codCliente,nome, tl);
                    exibirRelatorio(codCliente, nome, tl);
                    break;
                case 2:
                    tl2 = agendarHorario(codCliente, nome, tl, vAgendarH, nAgendarH, tl2);
                    exibirRelatorio(vAgendarH, nAgendarH, tl2);
                    break;
                case 3:
                    tl2 = excluirAgendamento(vAgendarH, nAgendarH, tl2);
                    exibirRelatorio(vAgendarH, nAgendarH, tl2);
                    break;
                case 0:
                    System.out.println("Finalizando!");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        }while(op != 0);
    }
    public static void cabecalho(){
        System.out.print("=============================\n");
        System.out.print("    Sistema de Barbearia:\n");
        System.out.print("=============================\n");
        System.out.println("1 - Cadastro de cliente:");
        System.out.println("2 - Agendar horário:"); // escolher modalidade tbm (cabelo, barba, cabelo e barba)
        System.out.println("3 - Excluir agendamento!");
        System.out.println("0 - Sair");
    } // cabecalho inicial

    public static int cadastro(int[] cod, String[] nome, int tl){
        int codT;
        int pos = 0;

        if (tl >= cod.length) { // length verifica se o vetor está cheio
            System.out.println("Cadastro cheio!");
            return tl;
        }

        System.out.println("Código do cliente:");
        codT = input.nextInt();
        input.nextLine();
        while(pos < tl && cod[pos] != codT){
            pos++;
        }
        if(pos == tl) {
            cod[tl] = codT;
            System.out.println("Nome do cliente:");
            nome[tl] = input.nextLine();
            tl++;
        } else{
            System.out.println("Cliente já cadastrado!");
        }
        return tl;
    } // função de cadastro de cliente

    public static void cabecalhoDeAgendamento(){
        System.out.println("=============================");
        System.out.println("   Escolha uma das opções!");
        System.out.println("=============================");
        System.out.println("1 - Corte de cabelo: 20R$");
        System.out.println("2 - Barba: 15R$");
        System.out.println("3 - Cabelo e Barba: 40R$");
        System.out.println("0 - Sair");
    } // cabecalho de agendamento

    public static int agendarHorario(int[] cod, String[] nome, int tl, int[] vAgendarH, String[] nAgendarH, int tl2){
        int op;
        int codT;
        int pos = 0;
        double pagamento, troco;

        if(tl2 >= vAgendarH.length){
            System.out.println("Agenda cheia!");
            return tl2;
        }

        System.out.println("Código do cliente:");
        codT = input.nextInt();
        input.nextLine();

        while(pos < tl && cod[pos] != codT){
            pos++;
        }
        if(pos == tl){
            System.out.println("Cliente não cadastrado no sistema!");
        }
        else{
            cabecalhoDeAgendamento();
            op = input.nextInt();
            input.nextLine();
            switch(op){
                case 1:
                    System.out.println("Efetuar pagamento no valor de 20R$:");
                    pagamento = input.nextDouble();

                    input.nextLine();

                    if(pagamento == 20.00){
                        System.out.println("Pagamento efetuado com Sucesso!");
                        vAgendarH[tl2] = cod[pos];
                        nAgendarH[tl2] = nome[pos];
                        tl2++;
                    } else if(pagamento > 20.00){
                        troco = pagamento - 20.00;
                        System.out.println("Pagamento efetuado com Sucesso!");
                        System.out.printf("Troco: %.2f\n", troco);
                        vAgendarH[tl2] = cod[pos];
                        nAgendarH[tl2] = nome[pos];
                        tl2++;
                    }
                    else {
                        System.out.println("Pagamento não efetivado!");
                    }
                    break;
                case 2:
                    System.out.println("Efetuar pagamento no valor de 15R$:");
                    pagamento = input.nextDouble();

                    input.nextLine();

                    if(pagamento == 15.00){
                        System.out.println("Pagamento efetuado com Sucesso!");
                        vAgendarH[tl2] = cod[pos];
                        nAgendarH[tl2] = nome[pos];
                        tl2++;
                    } else if(pagamento > 15.00){
                        troco = pagamento - 15.00;
                        System.out.println("Pagamento efetuado com Sucesso!");
                        System.out.printf("Troco: %.2f\n", troco);
                        vAgendarH[tl2] = cod[pos];
                        nAgendarH[tl2] = nome[pos];
                        tl2++;
                    }
                    else {
                        System.out.println("Pagamento não efetivado!");
                    }
                    break;
                case 3:
                    System.out.println("Efetuar pagamento no valor de 40R$:");
                    pagamento = input.nextDouble();

                    input.nextLine();

                    if(pagamento == 40.00){
                        System.out.println("Pagamento efetuado com Sucesso!");
                        vAgendarH[tl2] = cod[pos];
                        nAgendarH[tl2] = nome[pos];
                        tl2++;
                    } else if(pagamento > 40.00){
                        troco = pagamento - 40.00;
                        System.out.println("Pagamento efetuado com Sucesso!");
                        System.out.printf("Troco: %.2f\n", troco);
                        vAgendarH[tl2] = cod[pos];
                        nAgendarH[tl2] = nome[pos];
                        tl2++;
                    }
                    else {
                        System.out.println("Pagamento não efetivado!");
                    }
                    break;
                case 0:
                    System.out.println("Finalizando!");
                    return tl2;
                default:
                    System.out.println("Opção inválida!");
                    return tl2;
            }
        }
        return tl2;
    }

    public static void exibirRelatorio(int[] cod, String[] nome, int tm){
        for(int i = 0; i < tm; i++){
            System.out.printf("Código: %d | Nome: %s\n", cod[i], nome[i]);
        }
    }

    public static int excluirAgendamento(int[] vAgendarH, String[] nAgendarH, int tl2){
        int codT;
        int pos = 0;

        System.out.println("Código do cliente:");
        codT = input.nextInt();
        input.nextLine();
        while(pos < tl2 && vAgendarH[pos] != codT){
            pos++;
        }

        if(pos == tl2){
            System.out.println("Cliente não encontrado!");
        }
        else{
            for(int i = pos; i < tl2 - 1; i++){
                vAgendarH[i] = vAgendarH[i + 1];
                nAgendarH[i] = nAgendarH[i + 1];
            }
            tl2--;
            System.out.println("Exclusão efetuada com sucesso!");
        }
        return tl2;
    }
}
