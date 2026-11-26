/*
 * este algoritmo le o numero de setores e percorre cada um deles com um
 * laço. Para cada setor, le o nome, a quantidade de pessoas e o
 * consumo de água em litros, calcula o consumo médio por pessoa e exibe um
 * alerta caso a média seja menor que 50 litros
 * ou adequado caso seja maior ou igual a 50 litros.
 *
 */

import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double quantPessoas, consumo, media;
        int contador = 0, quantSetores;
        String nomeSetor;
        System.out.print("Informe o número de setores: ");
        quantSetores = entrada.nextInt();
        entrada.nextLine();
        while (contador < quantSetores) {
            System.out.print("Digite o nome do setor: ");
            nomeSetor = entrada.nextLine();
            System.out.print("Informe a quantidade de pessoas: ");
            quantPessoas = entrada.nextDouble();
            System.out.print("Informe o consumo de água em litros: ");
            consumo = entrada.nextDouble();
            entrada.nextLine();
            media = consumo / quantPessoas;
            System.out.println("Nome do setor: " + nomeSetor);
            System.out.println("Quantidade de pessoas: " + quantPessoas);
            System.out.println("Consumo: " + consumo + " Litros");
            System.out.println("Consumo médio por pessoa: " + media + " Litros");
            if (media >= 50.0) {
                System.out.println("Consumo adequado");
            } else {
                System.out.println("Atenção: consumo elevado");
            }
            contador++;
        }
        entrada.close();
    }
}