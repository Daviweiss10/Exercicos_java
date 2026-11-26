/*
 * esse algoritmo le a quantidade de alunos e, usando um laço de repetição
 * , pede para cada aluno o nome, a disciplina e quatro notas.
 * em seguida, calcula a media aritmetica das quatro notas e fala se o
 * aluno foi aprovado (média maior ou igual a 6.0) ou reprovado.
 *
 */

import java.util.Scanner;
public class ex1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double nota1, nota2, nota3, nota4, media;
        int contador = 0, quantAlunos;
        String nomeAluno, disciplina;

        System.out.print("informe a quantidade de alunos: ");
        quantAlunos = entrada.nextInt();
        entrada.nextLine();

        while (contador < quantAlunos) {
            System.out.print("Digite o nome do aluno: ");
            nomeAluno = entrada.nextLine();
            System.out.print("Informe uma disciplina: ");
            disciplina = entrada.nextLine();
            System.out.println("Digite as 4 notas do aluno: ");
            nota1 = entrada.nextDouble();
            nota2 = entrada.nextDouble();
            nota3 = entrada.nextDouble();
            nota4 = entrada.nextDouble();
            entrada.nextLine();
            media = (nota1 + nota2 + nota3 + nota4) / 4.0;
            System.out.println("Nome do aluno: " + nomeAluno);
            System.out.println("Disciplina: " + disciplina);
            System.out.println("Média: " + media);

            if (media >= 6.0) {
                System.out.println("Aluno aprovado");
            } else {
                System.out.println("Aluno reprovado");
            }

            contador++;
        }

        entrada.close();
    }
}