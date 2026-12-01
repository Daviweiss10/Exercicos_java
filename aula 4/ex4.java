import java.util.Scanner;

public class ex4 {
	public static void main (String[] args) {
		Scanner entrada = new Scanner(System.in);
		int funcionarios, quantidadeVendas, acimaMeta = 0, abaixoMeta = 0;
		double[][] vendas;
		double[] totais;
		double totalFuncionario, totalEmpresa = 0;
		
		System.out.println("Informe a quantidade de funcionarios: ");
		funcionarios = entrada.nextInt();
		entrada.nextLine();
		
		vendas = new double[funcionarios][];
		totais = new double[funcionarios];
		
		for(int fila = 0; fila < funcionarios; fila++ ) {
			System.out.println("Informe a quantidade de vendas do funcionario "+ fila+ ": ");
			quantidadeVendas = entrada.nextInt();
			
			vendas[fila] = new double[quantidadeVendas];
			totalFuncionario = 0;
		
			for (int coluna = 0; coluna < quantidadeVendas; coluna++) {
					
					System.out.println("Informe o valor da venda ["+ fila+ "]["+ coluna+ "]: R$ ");
					vendas[fila][coluna] = entrada.nextDouble();

					totalFuncionario = totalFuncionario + vendas[fila][coluna];
			}
			totais[fila] = totalFuncionario;
			totalEmpresa = totalEmpresa + totalFuncionario;
			
			if (totais[fila] >= 1000) {
				acimaMeta = acimaMeta + 1;
			} else {
				abaixoMeta = abaixoMeta + 1;
			}
		}
		System.out.println("=== Vendas cadastradas ===");
		for(int fila = 0; fila < funcionarios; fila++){
			System.out.println("Funcionario "+ fila);
			System.out.println("Vendas realizadas:");
			
			for(int coluna = 0; coluna < fila; coluna = coluna ++){
				System.out.println("Venda ["+ fila+ "]["+coluna+ "]: R$ "+ vendas[fila][coluna]);
			}
			
			System.out.println("Total vendido pelo funcionario: R$ "+ totais[fila]);
		}
		System.out.println("=== Resultado da empresa ===");
		System.out.println("Total vendido pela empresa: R$ "+ totalEmpresa);
		System.out.println("Funcionarios com vendas >= R$ 1.000+00: "+ acimaMeta);
		System.out.println("Funcionarios com vendas < R$ 1.000+00: "+ abaixoMeta);
	}
}
/*esse codigo calcula as vendas de varios funcionarios e verifica quem bateu a meta de 1.000 reais, tudo isso
usandi tambem vetores e matrizes*/