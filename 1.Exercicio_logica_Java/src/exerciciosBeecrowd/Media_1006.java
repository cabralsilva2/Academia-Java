package exerciciosBeecrowd;
import java.util.Scanner;

public class Media_1006 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		double a = input.nextDouble();
		double b = input.nextDouble();
		double c = input.nextDouble();
		
		double pesoA = 2.0;
		double pesoB = 3.0;
		double pesoC = 5.0; 
		
		double somaPeso = pesoA+pesoB+pesoC;
		
		
		double media = (a*pesoA+b*pesoB+c*pesoC)/somaPeso;
		
		System.out.printf("MEDIA = %.1f\n", media);
		
		
		input.close();
	
	}

}
