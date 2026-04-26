package exerciciosBeecrowd;
import java.util.Scanner;

public class Bhaskara_1036 {

	public static void main(String[] args) {
		
		double a,b,c, R1,R2,delta;
		
		
		Scanner input =  new Scanner(System.in); 
		
		a = input.nextDouble();
		b = input.nextDouble();
		c = input.nextDouble(); 
		
		delta = (b*b)-4*a*c;
		
		R1 = (-b+ Math.sqrt(delta))/(2*a);
		R2 = (-b- Math.sqrt(delta))/(2*a);
			
		
		if(a != 0.0  && delta > 0.0) {
			
			System.out.printf("R1 = %.5f\n",R1);
			System.out.printf("R2 = %.5f\n",R2);
		}else {
			System.out.println("Impossivel calcular");
		}
			input.close();
		

	}

}
