/*
 * Este algoritmo cadastra alunos repetidamente utilizando 'do ... while'.
 * Em cada repetição, solicita o nome do aluno, a disciplina e quatro notas,
 * calcula a média aritmética, exibe o resumo e verifica se o aluno foi
 * aprovado ou reprovado. Ao final de cada cadastro, pergunta se deseja
 * cadastrar outro aluno e encerra quando o usuário digita "N" (ou "n").
 */
import java.util.Scanner;
public class Exercicio4CadastroAlunos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nomeAluno, respostaUsuario, disciplina;
        double nota1, nota2, nota3, nota4, media;
        do {
            System.out.print("Informe o nome do aluno: ");
            nomeAluno = entrada.nextLine();
            System.out.print("Informe a disciplina: ");
            disciplina = entrada.nextLine();
            System.out.println("Informe as 4 notas do aluno: ");
            nota1 = entrada.nextDouble();
            nota2 = entrada.nextDouble();
            nota3 = entrada.nextDouble();
            nota4 = entrada.nextDouble();
            entrada.nextLine();

            media = (nota1 + nota2 + nota3 + nota4) / 4.0;

            System.out.println("RESUMO DAS OPERAÇÕES);
            System.out.println("Aluno: " + nomeAluno);
            System.out.println("Disciplina: " + disciplina);
            System.out.println("Media: " + media);
            if (media > 6.0) {
                System.out.println("Aluno aprovado");
            } else {
                System.out.println("\nAluno reprovado!");
            }
            System.out.print("Deseja cadastrar outro aluno? (S/N): ");
            respostaUsuario = entrada.nextLine().trim();
        } while (!respostaUsuario.equalsIgnoreCase("N"));
        System.out.println("Programa encerrado com sucesso!");
        entrada.close();
    }
}