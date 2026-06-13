package exerciciosBeecrowd;
import java.util.Scanner;

public class testeVetor {

	public static void main(String[] args) { 
		
		Scanner input = new Scanner(System.in);
		
		
		double notas[]; // primeiro faz a declaração do vetor
		notas = new double [5]; // Depois faz a instancia e define o tamanho do vetor. 
		
		double notaAluno[] = new double[100];
		
		
		
		System.out.println("Digite a nota do aluno: ");
		notas[0] = input.nextDouble();
		notas[1] = input.nextDouble();
		notas[2] = input.nextDouble();
		notas[3] = input.nextDouble();
		notas[4] = input.nextDouble(); 
		
		System.out.printf("Array de tamanho: \n",notas.length);
		
		for(double numero: notas) {
			System.out.println(numero);
		}
		
		

		
		
		input.close(); 		
		
		

	}

}
