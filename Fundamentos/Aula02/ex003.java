package Fundamentos.Aula02;
import java.util.Scanner;
import java.util.Locale;

public class ex003 {
    public static void main(String[] args){
        cabechalho();
        lancamento();
    }

    public static void cabechalho(){
        System.out.println("Boletim escolar:");
        System.out.println("===================");
    }

    public static void lancamento(){
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        float nota1, nota2, frequencia;

        System.out.println("Nome do aluno:");
        String nome = input.nextLine();
        System.out.println("1° Nota:");
        nota1 = input.nextFloat();
        System.out.println("2° Nota:");
        nota2 = input.nextFloat();
        System.out.println("Informe a frequência em porcentagem:");
        frequencia = input.nextFloat();

        mediaAcademica(nota1, nota2, frequencia, nome);
    }

    public static void mediaAcademica(float n1, float n2, float frequencia, String nome){
        float media;

        if(n1 < 0 || n1 > 10 || n2 < 0 || n2 > 10){
            System.out.println("[ERROR] Notas inválidas");
        }
        else if(frequencia < 0 || frequencia > 100){    
            System.out.println("[ERROR] Frequência não correspondente!");
        }
        else{
            media = (n1 + n2) / 2;
            if(media >= 7.0 && frequencia >= 75){
                System.out.printf("%s foi Aprovado!\n", nome);
            }
            else if(media >= 5.0 && frequencia >= 75){
                System.out.printf("%s está de Recuperação!\n", nome);
            }
            else{
                System.out.printf("%s está Reprovado!\n", nome);
            }
        }
    }
}
