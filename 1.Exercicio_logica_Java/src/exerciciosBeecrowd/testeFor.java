package exerciciosBeecrowd;
import java.util.Scanner;

public class testeFor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);
		int resultado, numero;
		System.out.print("Informe um numero: ");		
		numero = input.nextInt();
		
;		
		for(int i = 1; i <= 10; i++) {
			
			resultado = numero * i; 
			
			System.out.printf("%d X %d = %d \n", numero, i, resultado);
			
			
			
		}
		
		
		
		input.close();
		
		

	}

}
