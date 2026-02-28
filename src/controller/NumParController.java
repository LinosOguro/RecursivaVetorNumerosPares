package controller;

public class NumParController {

	public NumParController() {
		super();
	}
	
	public int verificaVetor(int[] vetor, int tamanho) {
		if (tamanho == 0) {
			return 0;
		}
		
		if (vetor[tamanho - 1] % 2 == 0) {
			return 1 + verificaVetor(vetor, tamanho - 1);
		} else {
			return verificaVetor(vetor, tamanho - 1);
		}
	}
}
