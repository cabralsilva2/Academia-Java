package exerciciosBeecrowd;
import java.util.Scanner; 

public class Intervalo_1037 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
	
		double numeroEntrada = input.nextDouble();
		
		if(numeroEntrada >= 00.00 && numeroEntrada <= 25.00) {
			System.out.println("Intervalo [0,25]");
			
		}else if(numeroEntrada > 25.00 && numeroEntrada <= 50.00) {
			System.out.println("Intervalo [25,50]");
		}else if(numeroEntrada > 50.00 && numeroEntrada <= 75.00) {
			System.out.println("Intervalo [50,75]");
			
		}else if(numeroEntrada > 75.00 && numeroEntrada <= 100.00) {
			System.out.println("Intervalo [75,100]");
			
		}else {
			System.out.println("Fora de intervalo");
		}
			
		

		input.close();
	}

}
