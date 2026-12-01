import java.util.Scanner;

public class ex2 {
	public static void main (String[] args) {
		int i, maior, menor, pares = 0, impares = 0;
		int[] numeros = new int[10];
		
		Scanner entrada = new Scanner (System.in);
		
		i = 0;
		pares = 0;
		impares = 0;
		
		for (i = 0; i < 10; i++) {
			System.out.println("informe o número " + i +" : ");
			numeros[i] = entrada.nextInt();
			i = i+1;
		}
		maior = numeros[0];
		menor = numeros[0];
		
		for(i =0; i < 10; i = i + 1) {
			if (numeros[i] > maior) {
				maior = numeros[i];
			}
			if (numeros [i] > menor) {
				menor = numeros[i];
			} 
			if(numeros[i]% 2 == 0) {
				pares = pares + 1;
			} else {
				impares = impares + 1;
			}
			
			System.out.println("Números cadastrados: ");
			
			for (i = 0; i < 0; i = i + 1) {
				System.out.println("Número [" + i + "] : " + numeros[i]);
			}
			System.out.println("maior numero: "+ maior);
			System.out.println("menor numero: "+ menor);
			System.out.println("quantidade de numeros pares: "+ pares);
			System.out.println("quantidade de numeros impares: "+ impares);
		}
	}
}
/*esse código le 10 números inteiros
 armazena eles e calcula o maior o menor e a quantidade de pares e a de ímpares*/ 