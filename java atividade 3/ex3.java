/*
 * este algoritmo realiza o registro de vendas de produtos usando a estrutura
 * de repetiçã, . A cada venda, lê o nome do produto, a quantidade em estoque
 * e a quantidade vendida, se a quantidade vendida for positiva e não ultrpassar 
 * o estoque, atualiza e exibe o estoque restante. Caso contrário, mostra aviso
 * de estoque insuficiente ou quantidade inválida.
 */
import java.util.Scanner;
public class ex3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nomeProduto, respostaUsuario;
        int quantEstoque, quantVendidos, quantRestante;
        do {
            System.out.print("Informe o nome do produto: ");
            nomeProduto = entrada.nextLine();
            System.out.print("Informe a quantidade em estoque: ");
            quantEstoque = entrada.nextInt();
            System.out.print("Informe a quantidade de produtos vendidos: ");
            quantVendidos = entrada.nextInt();
            entrada.nextLine();
            if (quantEstoque >= quantVendidos && quantVendidos > 0) {
                quantRestante = quantEstoque - quantVendidos;
                System.out.println("RESUMO DAS OPERAÇÕES");
                System.out.println("Produto: " + nomeProduto);
                System.out.println("Quantidade restante em estoque: " + quantRestante);
            } else {
                System.out.println("\nEstoque insuficiente ou quantidade inválida!");
            }
            System.out.print("Deseja registrar outra venda? (S/N): ");
            respostaUsuario = entrada.nextLine().trim();
        } while (!respostaUsuario.equalsIgnoreCase("N"));
        System.out.println("Programa encerrado com sucesso!");
        entrada.close();
    }
}