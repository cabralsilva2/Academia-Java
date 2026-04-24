package exerciciosBeecrowd;
import java.util.Scanner;
public class AreadoCirculo_1002 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
				
		Scanner input = new Scanner(System.in);
		
		double raio = input.nextDouble();
				
		double π = 3.14159;
		double  area = (raio*raio)* π;
		
		System.out.printf("A=%.4f\n",area);
		
		
		
		input.close();
		
	}

}
