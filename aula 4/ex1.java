import java.util.Scanner;
public class ex1 {
    public static void main(String[] args) {
        String diciplina;
        int qtd, i, aprovados, reprovados;
        double soma, media = 0;
        Scanner entrada = new Scanner(System.in);
        double[] nota = new double[4];
        soma = 0;
        aprovados = 0;
        reprovados = 0;

        System.out.println("digite uma quantia de alunos: ");
        qtd = entrada.nextInt();

        System.out.println("digite a diciplina: ");
        diciplina = entrada.nextLine();
        diciplina = entrada.nextLine();

        for (i = 0; i < qtd; i = i + 1) {
            System.out.println("digite a media do alunos [" + i + "]: ");
            nota[i] = entrada.nextInt();
            soma = soma + nota[i];

            if (nota[i] >= 6) {
                aprovados = aprovados + 1;
            } else {
                reprovados = reprovados + 1;
            }
            media = soma / qtd;
        }
        for (i = 0; i < qtd; i = i + 1) {
            System.out.println("media do aluno [" + i + "]: " + nota[i]);
        }
        System.out.println("diciplina " + diciplina);
        System.out.println("média geral " + media);
        System.out.println("numero de aprovados " + aprovados);
        System.out.println("numero de reprovados " + reprovados);
    }
}
/*esse código em le os dados de uma turma, calcula a media
 da disciplina e conta quantos alunos foram aprovados ou reprovados*/