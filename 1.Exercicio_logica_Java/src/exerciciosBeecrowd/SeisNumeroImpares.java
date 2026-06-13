package exerciciosBeecrowd;
import java.util.Scanner;

public class SeisNumeroImpares {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner input = new Scanner(System.in);
		
		int numero = input.nextInt();
		
		if(numero % 2 == 0) { // Se o numero for par, converter-lo em impar
			
			if(numero % 2 ==0 ) {
				
				numero++; 
				
				for(int i =0; i<=6; i++) { // incrementar ate 6!!
					
					System.out.println(numero); // ler o numero.
					numero+=2; // depois de ler, some dois no numero anterior. 
					
				}
				
			}
			
		}
				
		input.close();
		
	}

}
