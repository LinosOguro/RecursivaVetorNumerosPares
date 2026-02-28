package view;

import controller.NumParController;

import java.util.Iterator;
import java.util.Scanner;

public class NumPar {

	public static void main(String[] args) {
		NumParController np = new NumParController();
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Insira o tamanho do vetor");
		int tamanho = ler.nextInt();
		
		int[] vetor = new int[tamanho];
		
		for(int i = 0; i < tamanho; i++) {
			System.out.println("Insira o valor n# " + (i + 1));
			vetor[i] = ler.nextInt();
		}
		
		int pares = np.verificaVetor(vetor, tamanho);
		System.out.println("Quantidade de numeros pares no vetor: " + pares);
		
		ler.close();
	}
}
