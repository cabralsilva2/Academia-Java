package exerciciosBeecrowd;
import java.util.Scanner;

public class Condicional {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		// Exercicio 1038, com swith case
		/*
		 * Só usado para os tipos de dados:Enum ,Inteiro, String ou caracter! 
		 * Serve para tratar um valor (muitas vezes vindo do usuário) comparando com várias opções fixas.
		 * */
		
		System.out.println("Digite um valor: ");
		int valor = input.nextInt();
		
		// Estrutura Apartir do java 14
		
		switch (valor) {
	    case 1 -> System.out.println("Domingo");
	    case 2 -> System.out.println("Segunda");			
	    default -> System.out.println("Outro dia"); 
	    
	    
		} 
		
		// Estrutura funciona com OR
		
		switch(valor) {
			
		case 1:
		case 2: 
		case 3:
		case 4:
		case 5: 
			System.out.println("Dia de semana!");
		
		
		}
		
		// Estrutura tradicional
		
		switch(valor) {
		case 1: 
			System.out.println("Segunda!");
			break;
		case 2: 
			System.out.println("Terça!");
			break;
		case 3: 
			System.out.println("Quarta!");
			break;
		case 4: 
			System.out.println("Quinta!");
			break;
		case 5: 
			System.out.println("Sexta!");
			break;
		case 6: 
			System.out.println("Sabado!");
			break;
		case 7: 
			System.out.println("Domingo!");
			break;
		default: 
			System.out.println("Dia invalido!");
			
		}
		
		
		input.close();
		
		
		
		

	}

}
