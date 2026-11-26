/*
 * Este algoritmo lê o nome de um produto, a quantidade inicial em estoque e
 * quantas vendas devem ser registradas. Em seguida, utiliza um laço 'for'
 * para processar exatamente 'quantVendas' tentativas de
 * venda: se a quantidade desejada for maior que zero e houver estoque
 * suficiente, desconta do estoque e mostra o saldo, caso contrário, informa
 * que não é possível realizar a venda por falta de estoque ou quantidade inválida.
 */
import java.util.Scanner;
public class ex5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nomeProduto;
        int quantEstoque, quantVendas, quantVendida;
        System.out.print("Digite o nome do produto: ");
        nomeProduto = entrada.nextLine();
        System.out.print("Digite a quantidade em estoque: ");
        quantEstoque = entrada.nextInt();
        System.out.print("Quantas vendas quer registrar?: ");
        quantVendas = entrada.nextInt();
        for (int varCon = 1; varCon <= quantVendas; varCon++) {
            System.out.println("VENDA " + varCon + );
            System.out.print("Digite a quantidade que deseja vender: ");
            quantVendida = entrada.nextInt();
            if (quantVendida > 0 && quantEstoque >= quantVendida) {
                quantEstoque = quantEstoque - quantVendida;
                System.out.println("Produto vendido: " + nomeProduto);
                System.out.println("Estoque restante: " + quantEstoque);
            } else {
                System.out.println("Não é possível realizar a venda!");
                System.out.println("Falta de estoque!");
                System.out.println("Estoque disponível: " + quantEstoque);
            }
        }
        System.out.println("Registro de vendas finalizado com sucesso!");
        entrada.close();
    }
}