package exerciciosBeecrowd;
import java.util.Scanner;
public class Media_1005 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);
		
		
		double numeroA = input.nextDouble();
		double numeroB = input.nextDouble();
		
		double pesoA = 3.5;
		double pesoB = 7.5;
		
		double media = (numeroA*pesoA+numeroB*pesoB)/(pesoA + pesoB);
		
		
		System.out.printf("MEDIA = %.5f\n", media);
		input.close();
		

	}

}
