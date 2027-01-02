package Fundamentos.Aula03; // Pacote que indica onde a class está localizada
import java.util.Scanner;

public class ex02 {
    public static final int tf = 10;
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        int[] vet = new int[tf];
        int tl = 0, maior, menor, soma = 0;
        int contP = 0;
        int contI = 0;

        tl = lancamento(vet, tl);
        maior = maiorNumero(vet, tl);
        System.out.println("Maior número " + maior);
        menor = menorNumero(vet, tl);
        System.out.println("Menor número " + menor);

        for(int i = 0; i < tf; i++){
            soma += vet[i];
            if(vet[i] % 2 == 0){
                contP++;
            }
            else{
                contI++;
            }
        }
        System.out.printf("Pares: %d | Ímpares: %d\n Soma dos números armazenados: %d\n", contP, contI, soma);
        
        
    }
    public static int lancamento(int vet[], int tl){
        for(int i = 0; i < tf; i ++){
            System.out.printf("%d número:", i + 1);
            vet[i] = sc.nextInt();
        }
        return tl;
    }
    public static int maiorNumero(int vet[], int tl){
        int maior = 0;
        for(int i = 0; i < tf; i++){
            if(vet[i] > maior){
                maior = vet[i];
            }
        }
        return maior;
    }
    public static int menorNumero(int vet[], int tl){
        int cont = 0;
        int menor = 0;
        for(int i = 0; i < tf; i++){
            if(cont == 0){
                menor = vet[i];
                cont++;
            }
            else if(vet[i] < menor){
                menor = vet[i];
            }
        }
        return menor;
    }
}
