package Fundamentos.Aula01;
public class exercicioTeste {
    public static void main(String[] args){
        String nome = "Gabriel"; // String é uma classe
        int idade = 18; // Variável uma vez declarada, não precisa ser declarada novamente, ex: idade = 18;
        double peso = 100.0;
        boolean estudante = true;

        System.out.println("Olá, essas são algumas informações:");
        System.out.println("Nome: " + nome); // O operador + está concatenando (juntando) um texto com o conteúdo de uma variável.
        System.out.println("Idade: " + idade);
        System.out.println("Peso: " + peso);
        System.out.println("Estudante: " + estudante);
    }
}

// Constante: final, utilizada para que o valor de uma váriavel não possa ser redefinido
// ex:
    // final double pi = 3.14159;