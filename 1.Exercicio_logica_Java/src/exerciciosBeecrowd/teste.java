
import java.util.Scanner;

public class teste {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner input = new Scanner(System.in);
		
		int[] numeros = new int[100];
		
		for(int i = 0; i < 100; i++) {
			System.out.println("Informe um numero: ");
			numeros[i] = input.nextInt();		
			
		
		}
		
		input.close();
		
		}
	
	

}
