import java.util.Scanner;
public class ex3{
	public static void main(String[] args){
		int qtdalunos,qtdiciplina, aprovados = 0,reprovados = 0,aluno,diciplina;
		double mediageral, somanotas = 0,somamedia = 0;
		String[] nomes;
		double[][] notas;
		double[] medias;

		Scanner entrada = new Scanner(System.in);

		System.out.println("quantidade de alunos: ");
		qtdalunos = entrada.nextInt();
		
		System.out.println("quantidade de diciplinas: ");
		qtdiciplina = entrada.nextInt();

		nomes = new String[qtdalunos];
		notas = new double[qtdalunos][qtdiciplina];
		medias = new double [qtdalunos];

		for(aluno = 0; aluno < qtdalunos; aluno = aluno + 1){
			System.out.println("Nome do aluno: "+(aluno+1) + ": ");
			nomes[aluno] = entrada.nextLine();
			nomes[aluno] = entrada.nextLine();

			for (diciplina = 0; diciplina < qtdiciplina; diciplina = diciplina + 1){
				System.out.println("Nota do "+nomes[aluno]+ " na diciplina "+(diciplina+1));
				notas[aluno][diciplina] = entrada.nextInt();
				somanotas = somanotas + notas[aluno][diciplina];
			}
			medias[aluno] = somanotas / qtdiciplina;
			somamedia = somamedia + medias[aluno];
			if (medias[aluno] >= 6.0){
				aprovados = aprovados+1;
			}else{
				reprovados = reprovados+1;
			}
		}
		mediageral = somamedia / qtdalunos;
		System.out.println("relatorio");
		for(aluno = 0; aluno < qtdalunos; aluno = aluno+1){
			System.out.println("nome do aluno "+nomes[aluno]);
			for (diciplina = 0; diciplina < qtdiciplina; diciplina = diciplina+1){
				System.out.println("diciplina " + (diciplina + 1)+" nota: "+ notas[aluno][diciplina]);
			}
			System.out.println("media = "+medias[aluno]);
		}
			System.out.println("media geral = "+mediageral);
			System.out.println("alunos aprovados = "+aprovados);
			System.out.println("alunos reprovados = "+reprovados);
	}

}
/*esse codigo faz quase a mesma coisa que o primeiro, mas usa vetores e matrizes para armazenar
algumas unformaçoes a mais*/