package exerciciosBeecrowd;
import java.util.Scanner;

public class PositivosMedia_1064 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		int numeroPositivo = 0; 
		double mediaPositivo = 0;
		double somaNumero = 0;
		
		mediaPositivo = somaNumero/numeroPositivo;
		
		
		for( int i = 0  ; i <= 5; i++) { 
			
			double numero = input.nextDouble();
			if(numero > 0) {
				
				somaNumero = somaNumero + numero;
				numeroPositivo++;
							
			}			
		}
		
		mediaPositivo = somaNumero/numeroPositivo;
		
		System.out.printf("%d valores positivos \n",numeroPositivo);
		
		System.out.printf("%.1f \n",mediaPositivo);
		input.close();
		
	}

}
